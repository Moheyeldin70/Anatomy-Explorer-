package com.example.render3d

import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.example.data.AnatomyCatalog
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.BodySystem
import com.example.model.CameraPreset
import com.example.model.CutPlaneAxis
import com.example.model.RenderQuality
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

data class ProjectedPin(
    val structure: AnatomyStructure,
    val screenX: Float,
    val screenY: Float,
    val depth: Float
)

data class RenderConfigSnapshot(
    val sceneMode: AnatomySceneMode = AnatomySceneMode.HEART_3D,
    val visibleSystems: Set<BodySystem> = BodySystem.entries.toSet(),
    val systemOpacity: Map<BodySystem, Float> = emptyMap(),
    val dissectionDepth: Int = 0, // 0 = show all, up to 7 = deepest internal organs
    val selectedId: String? = null,
    val isolateSelected: Boolean = false,
    val xrayMode: Boolean = false,
    val cutawayValves: Boolean = false,
    val explodeAmount: Float = 0f,
    val cutPlaneAxis: CutPlaneAxis = CutPlaneAxis.NONE,
    val cutPlaneOffset: Float = 0f, // -1f..1f
    val showBloodFlow: Boolean = true,
    val heartbeatPlaying: Boolean = true,
    val bpm: Int = 72,
    val darkTheme: Boolean = true,
    val showPins: Boolean = true,
    val quality: RenderQuality = RenderQuality.BALANCED,
    val hiddenStructureIds: Set<String> = emptySet()
)

class AnatomyGlRenderer(
    private val onPinsProjected: (List<ProjectedPin>) -> Unit
) : GLSurfaceView.Renderer {

    @Volatile
    var config: RenderConfigSnapshot = RenderConfigSnapshot()

    @Volatile var targetYaw = 18f
    @Volatile var targetPitch = 8f
    @Volatile var targetZoom = 3.2f
    @Volatile var targetPanX = 0f
    @Volatile var targetPanY = 0f

    private var curYaw = 18f
    private var curPitch = 8f
    private var curZoom = 3.2f
    private var curPanX = 0f
    private var curPanY = 0f

    private var viewportWidth = 1
    private var viewportHeight = 1

    private val projMatrix = FloatArray(16)
    private val viewMatrix = FloatArray(16)
    private val modelMatrix = FloatArray(16)
    private val mvpMatrix = FloatArray(16)
    private val invViewProj = FloatArray(16)

    private var programId = 0
    private var uMvpHandle = 0
    private var uModelHandle = 0
    private var uViewPosHandle = 0
    private var uBaseColorHandle = 0
    private var uAlphaHandle = 0
    private var uShininessHandle = 0
    private var uSpecStrengthHandle = 0
    private var uSelectedHandle = 0
    private var uTimeHandle = 0
    private var uClipNormalHandle = 0
    private var uClipOffsetHandle = 0
    private var uClipActiveHandle = 0
    private var aPosHandle = 0
    private var aNormalHandle = 0

    @Volatile private var heartMeshes: List<MeshPart> = emptyList()
    @Volatile private var bodyMeshes: List<MeshPart> = emptyList()
    @Volatile private var flowPaths: List<FlowPath> = emptyList()
    @Volatile private var particleMesh: MeshPart? = null
    @Volatile private var surfacesReady = false

    private val mainHandler = Handler(Looper.getMainLooper())
    private var lastFrameNanos = System.nanoTime()
    private var heartPhase = 0f
    private var elapsedSec = 0f
    private var pinFrameCounter = 0

    fun resetCameraForMode(mode: AnatomySceneMode) {
        if (mode == AnatomySceneMode.HEART_3D) {
            targetYaw = 16f
            targetPitch = 6f
            targetZoom = 3.2f
            targetPanX = 0f
            targetPanY = 0f
        } else {
            targetYaw = 14f
            targetPitch = 5f
            targetZoom = 5.4f
            targetPanX = 0f
            targetPanY = 0f
        }
    }

    fun applyCameraPreset(preset: CameraPreset, mode: AnatomySceneMode) {
        val baseZoom = if (mode == AnatomySceneMode.HEART_3D) 3.1f else 5.0f
        when (preset) {
            CameraPreset.FRONT -> { targetYaw = 0f; targetPitch = 4f; targetZoom = baseZoom; targetPanX = 0f; targetPanY = 0f }
            CameraPreset.BACK -> { targetYaw = 180f; targetPitch = 4f; targetZoom = baseZoom; targetPanX = 0f; targetPanY = 0f }
            CameraPreset.LEFT -> { targetYaw = 90f; targetPitch = 4f; targetZoom = baseZoom; targetPanX = 0f; targetPanY = 0f }
            CameraPreset.RIGHT -> { targetYaw = -90f; targetPitch = 4f; targetZoom = baseZoom; targetPanX = 0f; targetPanY = 0f }
            CameraPreset.TOP -> { targetYaw = 0f; targetPitch = 78f; targetZoom = baseZoom; targetPanX = 0f; targetPanY = 0f }
            CameraPreset.BOTTOM -> { targetYaw = 0f; targetPitch = -78f; targetZoom = baseZoom; targetPanX = 0f; targetPanY = 0f }
            CameraPreset.RESET -> resetCameraForMode(mode)
        }
    }

    fun focusOnStructure(structure: AnatomyStructure) {
        targetPanX = structure.anchorX
        targetPanY = structure.anchorY
        if (structure.sceneMode == AnatomySceneMode.HEART_3D) {
            targetZoom = 2.55f
            if (structure.anchorZ < -0.1f) targetYaw = 155f
        } else {
            targetZoom = if (structure.id == "org_brain" || structure.id.startsWith("bone_cranium")) 2.4f else 3.2f
            if (structure.anchorZ < -0.1f) targetYaw = 165f
        }
    }

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glEnable(GLES20.GL_DEPTH_TEST)
        GLES20.glDisable(GLES20.GL_CULL_FACE) // Allow viewing cross-section interiors cleanly

        programId = compileProgram(VERTEX_SHADER, FRAGMENT_SHADER)
        if (programId != 0) {
            uMvpHandle = GLES20.glGetUniformLocation(programId, "uMvpMatrix")
            uModelHandle = GLES20.glGetUniformLocation(programId, "uModelMatrix")
            uViewPosHandle = GLES20.glGetUniformLocation(programId, "uViewPos")
            uBaseColorHandle = GLES20.glGetUniformLocation(programId, "uBaseColor")
            uAlphaHandle = GLES20.glGetUniformLocation(programId, "uAlpha")
            uShininessHandle = GLES20.glGetUniformLocation(programId, "uShininess")
            uSpecStrengthHandle = GLES20.glGetUniformLocation(programId, "uSpecStrength")
            uSelectedHandle = GLES20.glGetUniformLocation(programId, "uSelected")
            uTimeHandle = GLES20.glGetUniformLocation(programId, "uTime")
            uClipNormalHandle = GLES20.glGetUniformLocation(programId, "uClipNormal")
            uClipOffsetHandle = GLES20.glGetUniformLocation(programId, "uClipOffset")
            uClipActiveHandle = GLES20.glGetUniformLocation(programId, "uClipActive")
            aPosHandle = GLES20.glGetAttribLocation(programId, "aPosition")
            aNormalHandle = GLES20.glGetAttribLocation(programId, "aNormal")
        }

        heartMeshes = HeartGeometryBuilder.buildHeartMeshes()
        bodyMeshes = BodyGeometryBuilder.buildBodyMeshes()
        flowPaths = HeartGeometryBuilder.buildBloodFlowPaths()
        particleMesh = MeshAccumulator().apply {
            addEllipsoid(Vec3(0f, 0f, 0f), 0.032f, 0.032f, 0.032f, stacks = 8, slices = 10)
        }.build(
            structureId = "particle",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(1f, 0.3f, 0.3f),
            shininess = 64f,
            specularStrength = 0.8f
        )
        surfacesReady = programId != 0
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        viewportWidth = width.coerceAtLeast(1)
        viewportHeight = height.coerceAtLeast(1)
        GLES20.glViewport(0, 0, viewportWidth, viewportHeight)
        val aspect = viewportWidth.toFloat() / viewportHeight.toFloat()
        Matrix.perspectiveM(projMatrix, 0, 42f, aspect, 0.1f, 40f)
    }

    override fun onDrawFrame(gl: GL10?) {
        val now = System.nanoTime()
        val dt = ((now - lastFrameNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
        lastFrameNanos = now
        elapsedSec += dt

        val snap = config
        if (snap.darkTheme) {
            GLES20.glClearColor(0.024f, 0.043f, 0.075f, 1f)
        } else {
            GLES20.glClearColor(0.92f, 0.945f, 0.975f, 1f)
        }
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)
        if (!surfacesReady || programId == 0) return

        val damp = (dt * 12f).coerceAtMost(1f)
        curYaw += (targetYaw - curYaw) * damp
        curPitch += (targetPitch - curPitch) * damp
        curZoom += (targetZoom - curZoom) * damp
        curPanX += (targetPanX - curPanX) * damp
        curPanY += (targetPanY - curPanY) * damp

        if (snap.heartbeatPlaying) {
            heartPhase = (heartPhase + dt * (snap.bpm / 60f)) % 1f
        }

        val yawRad = Math.toRadians(curYaw.toDouble()).toFloat()
        val pitchRad = Math.toRadians(curPitch.toDouble()).toFloat()
        val eyeX = curPanX + curZoom * cos(pitchRad) * sin(yawRad)
        val eyeY = curPanY + curZoom * sin(pitchRad)
        val eyeZ = curZoom * cos(pitchRad) * cos(yawRad)

        Matrix.setLookAtM(
            viewMatrix, 0,
            eyeX, eyeY, eyeZ,
            curPanX, curPanY, 0f,
            0f, 1f, 0f
        )

        val vpMatrix = FloatArray(16)
        Matrix.multiplyMM(vpMatrix, 0, projMatrix, 0, viewMatrix, 0)
        Matrix.invertM(invViewProj, 0, vpMatrix, 0)

        GLES20.glUseProgram(programId)
        GLES20.glUniform3f(uViewPosHandle, eyeX, eyeY, eyeZ)
        GLES20.glUniform1f(uTimeHandle, elapsedSec)

        // Cross-section clip plane
        val (nx, ny, nz, clipOn) = when (snap.cutPlaneAxis) {
            CutPlaneAxis.NONE -> floatArrayOf(0f, 1f, 0f, 0f)
            CutPlaneAxis.AXIAL -> floatArrayOf(0f, 1f, 0f, 1f)
            CutPlaneAxis.SAGITTAL -> floatArrayOf(1f, 0f, 0f, 1f)
            CutPlaneAxis.CORONAL -> floatArrayOf(0f, 0f, 1f, 1f)
        }
        GLES20.glUniform3f(uClipNormalHandle, nx, ny, nz)
        GLES20.glUniform1f(uClipOffsetHandle, snap.cutPlaneOffset * 1.15f)
        GLES20.glUniform1f(uClipActiveHandle, clipOn)

        val parts = if (snap.sceneMode == AnatomySceneMode.HEART_3D) heartMeshes else bodyMeshes
        val opaquePass = ArrayList<Pair<MeshPart, Float>>()
        val alphaPass = ArrayList<Pair<MeshPart, Float>>()

        for (part in parts) {
            if (snap.sceneMode != AnatomySceneMode.HEART_3D && part.system !in snap.visibleSystems) {
                continue
            }
            if (snap.sceneMode == AnatomySceneMode.HEART_3D && part.isInternalValve && !snap.cutawayValves && !snap.xrayMode) {
                if (snap.selectedId != part.structureId) continue
            }

            val alpha = computePartAlpha(part, snap)
            if (alpha >= 0.99f) {
                opaquePass.add(part to 1f)
            } else if (alpha > 0.03f) {
                alphaPass.add(part to alpha)
            }
        }

        GLES20.glDisable(GLES20.GL_BLEND)
        GLES20.glDepthMask(true)
        for ((part, _) in opaquePass) {
            drawMeshPart(part, 1f, snap, vpMatrix)
        }

        if (snap.sceneMode == AnatomySceneMode.HEART_3D && snap.showBloodFlow) {
            drawBloodFlowParticles(snap, vpMatrix)
        }

        if (alphaPass.isNotEmpty()) {
            GLES20.glEnable(GLES20.GL_BLEND)
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA)
            GLES20.glDepthMask(false)
            for ((part, alpha) in alphaPass) {
                drawMeshPart(part, alpha, snap, vpMatrix)
            }
            GLES20.glDepthMask(true)
            GLES20.glDisable(GLES20.GL_BLEND)
        }

        pinFrameCounter++
        if (snap.showPins && pinFrameCounter % 2 == 0) {
            projectPins(snap, vpMatrix)
        }
    }

    private fun computePartAlpha(part: MeshPart, snap: RenderConfigSnapshot): Float {
        if (part.structureId in snap.hiddenStructureIds) return 0f
        val isSelected = snap.selectedId == part.structureId
        if (isSelected) return 1f
        if (snap.isolateSelected && snap.selectedId != null) return 0.09f

        val systemAlpha = snap.systemOpacity[part.system] ?: 1f
        if (snap.sceneMode == AnatomySceneMode.HEART_3D && snap.cutawayValves && !part.isInternalValve) {
            return (if (part.structureId == "heart_lv" || part.structureId == "heart_rv") 0.22f else 0.42f) * systemAlpha
        }
        if (snap.xrayMode) {
            return (when {
                part.isInternalValve -> 1f
                part.structureId == "org_heart" -> 0.95f
                part.system == BodySystem.MUSCULAR -> 0.20f
                part.system == BodySystem.SKELETAL -> 0.34f
                else -> 0.32f
            }) * systemAlpha
        }
        return systemAlpha
    }

    private fun drawMeshPart(
        part: MeshPart,
        alpha: Float,
        snap: RenderConfigSnapshot,
        vpMatrix: FloatArray
    ) {
        buildModelMatrix(part, snap, modelMatrix)
        Matrix.multiplyMM(mvpMatrix, 0, vpMatrix, 0, modelMatrix, 0)

        GLES20.glUniformMatrix4fv(uMvpHandle, 1, false, mvpMatrix, 0)
        GLES20.glUniformMatrix4fv(uModelHandle, 1, false, modelMatrix, 0)
        GLES20.glUniform3f(uBaseColorHandle, part.colorRgb.first, part.colorRgb.second, part.colorRgb.third)
        GLES20.glUniform1f(uAlphaHandle, alpha)
        GLES20.glUniform1f(uShininessHandle, part.shininess)
        GLES20.glUniform1f(uSpecStrengthHandle, part.specularStrength)
        GLES20.glUniform1f(uSelectedHandle, if (snap.selectedId == part.structureId) 1f else 0f)

        part.vertexBuffer.position(0)
        GLES20.glEnableVertexAttribArray(aPosHandle)
        GLES20.glVertexAttribPointer(aPosHandle, 3, GLES20.GL_FLOAT, false, 24, part.vertexBuffer)

        part.vertexBuffer.position(3)
        GLES20.glEnableVertexAttribArray(aNormalHandle)
        GLES20.glVertexAttribPointer(aNormalHandle, 3, GLES20.GL_FLOAT, false, 24, part.vertexBuffer)

        part.indexBuffer.position(0)
        GLES20.glDrawElements(GLES20.GL_TRIANGLES, part.indexCount, GLES20.GL_UNSIGNED_SHORT, part.indexBuffer)
    }

    private fun buildModelMatrix(part: MeshPart, snap: RenderConfigSnapshot, outMatrix: FloatArray) {
        Matrix.setIdentityM(outMatrix, 0)
        val ex = part.explodeOffset.x * snap.explodeAmount
        val ey = part.explodeOffset.y * snap.explodeAmount
        val ez = part.explodeOffset.z * snap.explodeAmount
        Matrix.translateM(outMatrix, 0, ex, ey, ez)

        if (part.isHeartbeatChamber && snap.heartbeatPlaying) {
            val pulse = lubDubPulse((heartPhase - part.beatPhaseOffset + 1f) % 1f)
            val scale = 1f - part.beatAmplitude * pulse
            Matrix.scaleM(outMatrix, 0, scale, 1f - part.beatAmplitude * 0.4f * pulse, scale)
        }
    }

    private fun lubDubPulse(p: Float): Float {
        val systole = exp(-((p - 0.18f) / 0.085f).pow(2))
        val dicrotic = 0.45f * exp(-((p - 0.42f) / 0.10f).pow(2))
        return (systole + dicrotic).coerceIn(0f, 1.2f)
    }

    private fun drawBloodFlowParticles(snap: RenderConfigSnapshot, vpMatrix: FloatArray) {
        val pMesh = particleMesh ?: return
        val speed = snap.bpm / 75f
        for (path in flowPaths) {
            val pts = path.points
            if (pts.size < 2) continue
            val color = if (path.isOxygenated) Triple(1.0f, 0.36f, 0.40f) else Triple(0.28f, 0.78f, 1.0f)
            val count = 8
            for (i in 0 until count) {
                val t = ((elapsedSec * 0.35f * speed) + i.toFloat() / count) % 1f
                val scaled = t * (pts.size - 1)
                val idx = scaled.toInt().coerceIn(0, pts.size - 2)
                val frac = scaled - idx
                val p = pts[idx] + (pts[idx + 1] - pts[idx]) * frac

                Matrix.setIdentityM(modelMatrix, 0)
                Matrix.translateM(modelMatrix, 0, p.x, p.y, p.z)
                Matrix.multiplyMM(mvpMatrix, 0, vpMatrix, 0, modelMatrix, 0)

                GLES20.glUniformMatrix4fv(uMvpHandle, 1, false, mvpMatrix, 0)
                GLES20.glUniformMatrix4fv(uModelHandle, 1, false, modelMatrix, 0)
                GLES20.glUniform3f(uBaseColorHandle, color.first, color.second, color.third)
                GLES20.glUniform1f(uAlphaHandle, 1f)
                GLES20.glUniform1f(uShininessHandle, 64f)
                GLES20.glUniform1f(uSpecStrengthHandle, 0.9f)
                GLES20.glUniform1f(uSelectedHandle, 0f)

                pMesh.vertexBuffer.position(0)
                GLES20.glEnableVertexAttribArray(aPosHandle)
                GLES20.glVertexAttribPointer(aPosHandle, 3, GLES20.GL_FLOAT, false, 24, pMesh.vertexBuffer)

                pMesh.vertexBuffer.position(3)
                GLES20.glEnableVertexAttribArray(aNormalHandle)
                GLES20.glVertexAttribPointer(aNormalHandle, 3, GLES20.GL_FLOAT, false, 24, pMesh.vertexBuffer)

                pMesh.indexBuffer.position(0)
                GLES20.glDrawElements(GLES20.GL_TRIANGLES, pMesh.indexCount, GLES20.GL_UNSIGNED_SHORT, pMesh.indexBuffer)
            }
        }
    }

    private fun projectPins(snap: RenderConfigSnapshot, vpMatrix: FloatArray) {
        val list = AnatomyCatalog.forScene(snap.sceneMode)
        val pins = ArrayList<ProjectedPin>(list.size)
        val inVec = FloatArray(4)
        val outVec = FloatArray(4)

        for (s in list) {
            if (snap.sceneMode != AnatomySceneMode.HEART_3D && s.system !in snap.visibleSystems) continue
            if (snap.isolateSelected && snap.selectedId != null && snap.selectedId != s.id) continue
            if (snap.sceneMode == AnatomySceneMode.HEART_3D &&
                (s.id == "heart_mitral" || s.id == "heart_tricuspid" || s.id == "heart_semilunar") &&
                !snap.cutawayValves && !snap.xrayMode && snap.selectedId != s.id
            ) continue

            inVec[0] = s.anchorX + s.explodeX * snap.explodeAmount
            inVec[1] = s.anchorY + s.explodeY * snap.explodeAmount
            inVec[2] = s.anchorZ + s.explodeZ * snap.explodeAmount
            inVec[3] = 1f
            Matrix.multiplyMV(outVec, 0, vpMatrix, 0, inVec, 0)
            if (outVec[3] <= 0.01f) continue

            val ndcX = outVec[0] / outVec[3]
            val ndcY = outVec[1] / outVec[3]
            val ndcZ = outVec[2] / outVec[3]
            if (ndcX !in -1.05f..1.05f || ndcY !in -1.05f..1.05f) continue

            val sx = (ndcX + 1f) * 0.5f * viewportWidth
            val sy = (1f - ndcY) * 0.5f * viewportHeight
            if (!sx.isFinite() || !sy.isFinite() || !ndcZ.isFinite()) continue
            pins.add(ProjectedPin(s, sx, sy, ndcZ))
        }
        mainHandler.post {
            onPinsProjected(pins)
        }
    }

    fun pickStructureAt(screenX: Float, screenY: Float): String? {
        if (!surfacesReady || viewportWidth <= 0 || viewportHeight <= 0) return null
        val snap = config
        val parts = if (snap.sceneMode == AnatomySceneMode.HEART_3D) heartMeshes else bodyMeshes
        if (parts.isEmpty()) return null
        val ndcX = (2f * screenX) / viewportWidth - 1f
        val ndcY = 1f - (2f * screenY) / viewportHeight

        val nearWorld = FloatArray(4)
        val farWorld = FloatArray(4)
        Matrix.multiplyMV(nearWorld, 0, invViewProj, 0, floatArrayOf(ndcX, ndcY, -1f, 1f), 0)
        Matrix.multiplyMV(farWorld, 0, invViewProj, 0, floatArrayOf(ndcX, ndcY, 1f, 1f), 0)

        if (nearWorld[3] == 0f || farWorld[3] == 0f) return null
        val rayOrigin = Vec3(nearWorld[0] / nearWorld[3], nearWorld[1] / nearWorld[3], nearWorld[2] / nearWorld[3])
        val rayEnd = Vec3(farWorld[0] / farWorld[3], farWorld[1] / farWorld[3], farWorld[2] / farWorld[3])
        val rayDir = (rayEnd - rayOrigin).normalized()

        var bestId: String? = null
        var bestT = Float.MAX_VALUE

        for (part in parts) {
            if (snap.sceneMode != AnatomySceneMode.HEART_3D && part.system !in snap.visibleSystems) continue
            if (snap.sceneMode == AnatomySceneMode.HEART_3D && part.isInternalValve && !snap.cutawayValves && !snap.xrayMode) continue

            val explode = part.explodeOffset * snap.explodeAmount
            for ((localCenter, radius) in part.hitCenters) {
                val center = localCenter + explode
                val oc = rayOrigin - center
                val b = oc.dot(rayDir)
                val hitR = radius * 1.18f
                val c = oc.dot(oc) - hitR * hitR
                val disc = b * b - c
                if (disc >= 0f) {
                    val t = -b - sqrt(disc)
                    if (t > 0f && t < bestT) {
                        bestT = t
                        bestId = part.structureId
                    }
                }
            }
        }
        return bestId
    }

    private fun compileProgram(vSrc: String, fSrc: String): Int {
        val vs = compileShader(GLES20.GL_VERTEX_SHADER, vSrc)
        val fs = compileShader(GLES20.GL_FRAGMENT_SHADER, fSrc)
        if (vs == 0 || fs == 0) {
            if (vs != 0) GLES20.glDeleteShader(vs)
            if (fs != 0) GLES20.glDeleteShader(fs)
            return 0
        }
        val prog = GLES20.glCreateProgram()
        if (prog == 0) return 0
        GLES20.glAttachShader(prog, vs)
        GLES20.glAttachShader(prog, fs)
        GLES20.glLinkProgram(prog)
        val linkStatus = IntArray(1)
        GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, linkStatus, 0)
        if (linkStatus[0] == 0) {
            Log.e(GL_TAG, "Program link failed: ${GLES20.glGetProgramInfoLog(prog)}")
            GLES20.glDeleteProgram(prog)
            GLES20.glDeleteShader(vs)
            GLES20.glDeleteShader(fs)
            return 0
        }
        GLES20.glDeleteShader(vs)
        GLES20.glDeleteShader(fs)
        return prog
    }

    private fun compileShader(type: Int, src: String): Int {
        val shader = GLES20.glCreateShader(type)
        if (shader == 0) return 0
        GLES20.glShaderSource(shader, src)
        GLES20.glCompileShader(shader)
        val compileStatus = IntArray(1)
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, compileStatus, 0)
        if (compileStatus[0] == 0) {
            Log.e(GL_TAG, "Shader compile failed (type=$type): ${GLES20.glGetShaderInfoLog(shader)}")
            GLES20.glDeleteShader(shader)
            return 0
        }
        return shader
    }

    companion object {
        private const val GL_TAG = "CorAtlasGL"

        private const val VERTEX_SHADER = """
            uniform mat4 uMvpMatrix;
            uniform mat4 uModelMatrix;
            attribute vec3 aPosition;
            attribute vec3 aNormal;
            varying vec3 vWorldPos;
            varying vec3 vNormal;
            void main() {
                vec4 worldPos = uModelMatrix * vec4(aPosition, 1.0);
                vWorldPos = worldPos.xyz;
                mat3 normalMat = mat3(
                    uModelMatrix[0].xyz,
                    uModelMatrix[1].xyz,
                    uModelMatrix[2].xyz
                );
                vNormal = normalize(normalMat * aNormal);
                gl_Position = uMvpMatrix * vec4(aPosition, 1.0);
            }
        """

        private const val FRAGMENT_SHADER = """
            precision mediump float;
            uniform vec3 uViewPos;
            uniform vec3 uBaseColor;
            uniform float uAlpha;
            uniform float uShininess;
            uniform float uSpecStrength;
            uniform float uSelected;
            uniform float uTime;
            uniform vec3 uClipNormal;
            uniform float uClipOffset;
            uniform float uClipActive;
            varying vec3 vWorldPos;
            varying vec3 vNormal;

            void main() {
                if (uClipActive > 0.5 && dot(vWorldPos, uClipNormal) > uClipOffset) {
                    discard;
                }

                vec3 N = normalize(vNormal);
                if (!gl_FrontFacing) N = -N;
                vec3 V = normalize(uViewPos - vWorldPos);

                // Studio key light + cool clinical rim fill
                vec3 L1 = normalize(vec3(2.5, 3.2, 3.8));
                float diff1 = max(dot(N, L1), 0.0);

                vec3 L2 = normalize(vec3(-2.6, -1.2, -1.5));
                float diff2 = max(dot(N, L2), 0.0);

                // Wet serosal specular highlight
                vec3 H = normalize(L1 + V);
                float spec = pow(max(dot(N, H), 0.0), uShininess) * uSpecStrength;

                // Subsurface scatter wrap + Fresnel rim
                float wrap = max(0.0, (dot(N, L1) + 0.45) / 1.45);
                float fresnel = pow(1.0 - max(dot(N, V), 0.0), 2.6);

                vec3 ambient = uBaseColor * 0.28;
                vec3 keyContrib = uBaseColor * (diff1 * 0.62 + wrap * 0.22);
                vec3 fillContrib = mix(uBaseColor, vec3(0.25, 0.70, 0.90), 0.35) * diff2 * 0.28;
                vec3 rimColor = mix(vec3(0.18, 0.80, 0.95), vec3(1.0, 0.92, 0.45), uSelected);
                float rimIntensity = mix(0.24, 0.85 + 0.15 * sin(uTime * 5.0), uSelected);

                vec3 color = ambient + keyContrib + fillContrib + vec3(spec) + rimColor * fresnel * rimIntensity;
                if (!gl_FrontFacing && uClipActive > 0.5) {
                    // Internal cross-section tint
                    color = mix(color, vec3(0.75, 0.18, 0.24), 0.35);
                }
                if (uSelected > 0.5) {
                    color = mix(color, vec3(0.20, 0.92, 1.0), 0.16 + 0.08 * sin(uTime * 5.0));
                }

                float finalAlpha = uAlpha;
                if (uAlpha < 0.95) {
                    finalAlpha = clamp(uAlpha + fresnel * 0.42, 0.08, 0.92);
                }
                gl_FragColor = vec4(color, finalAlpha);
            }
        """
    }
}
