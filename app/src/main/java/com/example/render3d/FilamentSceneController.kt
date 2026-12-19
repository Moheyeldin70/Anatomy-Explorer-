package com.example.render3d

import android.opengl.Matrix
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.Surface
import com.example.data.AnatomyCatalog
import com.example.data.assets.GlbPackSpec
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.BodySystem
import com.example.model.CameraPreset
import com.example.model.CutPlaneAxis
import com.example.model.DissectionLayer
import com.example.model.RenderQuality
import com.google.android.filament.Camera
import com.google.android.filament.Engine
import com.google.android.filament.EntityManager
import com.google.android.filament.Filament
import com.google.android.filament.IndirectLight
import com.google.android.filament.LightManager
import com.google.android.filament.Renderer
import com.google.android.filament.Scene
import com.google.android.filament.Skybox
import com.google.android.filament.SwapChain
import com.google.android.filament.View
import com.google.android.filament.Viewport
import com.google.android.filament.gltfio.AssetLoader
import com.google.android.filament.gltfio.FilamentAsset
import com.google.android.filament.gltfio.Gltfio
import com.google.android.filament.gltfio.ResourceLoader
import com.google.android.filament.gltfio.UbershaderProvider
import com.google.android.filament.utils.Utils
import java.nio.ByteBuffer
import kotlin.math.cos
import kotlin.math.sin

private const val FILAMENT_TAG = "FilamentAnatomy"

data class PickedMeshNode(
    val entity: Int,
    val rawNodeName: String,
    val packId: String,
    val system: BodySystem,
    val matchedStructure: AnatomyStructure?
)

private data class LoadedGlbPack(
    val spec: GlbPackSpec,
    val asset: FilamentAsset,
    val nodeLayerMap: Map<Int, DissectionLayer>,
    val nodeBaseCenters: Map<Int, FloatArray>,
    val rootOffset: FloatArray
)

class FilamentSceneController(
    private val onNodePicked: (PickedMeshNode?) -> Unit
) {
    companion object {
        init {
            Utils.init()
            Filament.init()
            Gltfio.init()
        }
    }

    val engine: Engine = Engine.create()
    val renderer: Renderer = engine.createRenderer()
    val scene: Scene = engine.createScene()
    val view: View = engine.createView()
    val camera: Camera = engine.createCamera(engine.entityManager.create())

    private val materialProvider = UbershaderProvider(engine)
    private val assetLoader = AssetLoader(engine, materialProvider, EntityManager.get())
    private val resourceLoader = ResourceLoader(engine)

    private var swapChain: SwapChain? = null
    private var indirectLight: IndirectLight? = null
    private var skybox: Skybox? = null
    private var keyLightEntity: Int = 0
    private var fillLightEntity: Int = 0

    private val loadedPacks = LinkedHashMap<String, LoadedGlbPack>()
    private val entityToPack = HashMap<Int, LoadedGlbPack>()
    private val mainHandler = Handler(Looper.getMainLooper())

    // Camera spherical rig
    var targetYaw = 14f
    var targetPitch = 8f
    var targetZoom = 2.55f
    var targetPanX = 0f
    var targetPanY = 0.04f

    private var curYaw = 14f
    private var curPitch = 8f
    private var curZoom = 2.55f
    private var curPanX = 0f
    private var curPanY = 0.04f

    private var lastFrameNanos = System.nanoTime()
    private var viewportW = 1
    private var viewportH = 1
    private var highlightedEntity: Int = 0
    private var latestConfig: RenderConfigSnapshot = RenderConfigSnapshot()

    init {
        view.camera = camera
        view.scene = scene
        setupStudioLighting()
        applyQuality(RenderQuality.BALANCED)
    }

    private fun setupStudioLighting() {
        // 3-band spherical harmonics clinical studio irradiance
        val shBands = floatArrayOf(
            0.56f, 0.60f, 0.68f,
            0.18f, 0.20f, 0.24f,
            -0.12f, -0.09f, -0.05f,
            0.16f, 0.17f, 0.20f,
            0.05f, 0.05f, 0.06f,
            -0.06f, -0.04f, -0.02f,
            0.08f, 0.08f, 0.09f,
            0.04f, 0.05f, 0.07f,
            -0.03f, -0.02f, 0.00f
        )
        indirectLight = IndirectLight.Builder()
            .irradiance(3, shBands)
            .intensity(28_000f)
            .build(engine)
        scene.indirectLight = indirectLight

        keyLightEntity = EntityManager.get().create()
        LightManager.Builder(LightManager.Type.DIRECTIONAL)
            .color(1.0f, 0.97f, 0.94f)
            .intensity(92_000f)
            .direction(-0.45f, -0.62f, -0.64f)
            .castShadows(true)
            .build(engine, keyLightEntity)
        scene.addEntity(keyLightEntity)

        fillLightEntity = EntityManager.get().create()
        LightManager.Builder(LightManager.Type.DIRECTIONAL)
            .color(0.45f, 0.78f, 1.0f)
            .intensity(34_000f)
            .direction(0.65f, 0.25f, 0.68f)
            .castShadows(false)
            .build(engine, fillLightEntity)
        scene.addEntity(fillLightEntity)

        skybox = Skybox.Builder().color(0.024f, 0.043f, 0.075f, 1.0f).build(engine)
        scene.skybox = skybox
    }

    fun attachSurface(surface: Surface) {
        swapChain?.let { engine.destroySwapChain(it) }
        swapChain = engine.createSwapChain(surface)
    }

    fun detachSurface() {
        swapChain?.let { engine.destroySwapChain(it) }
        swapChain = null
    }

    fun resize(width: Int, height: Int) {
        viewportW = width.coerceAtLeast(1)
        viewportH = height.coerceAtLeast(1)
        view.viewport = Viewport(0, 0, viewportW, viewportH)
        val aspect = viewportW.toDouble() / viewportH.toDouble()
        camera.setProjection(42.0, aspect, 0.05, 40.0, Camera.Fov.VERTICAL)
    }

    fun setThemeBackground(darkTheme: Boolean) {
        skybox?.let { engine.destroySkybox(it) }
        skybox = if (darkTheme) {
            Skybox.Builder().color(0.024f, 0.043f, 0.075f, 1.0f).build(engine)
        } else {
            Skybox.Builder().color(0.92f, 0.945f, 0.975f, 1.0f).build(engine)
        }
        scene.skybox = skybox
    }

    fun applyQuality(quality: RenderQuality) {
        when (quality) {
            RenderQuality.PERFORMANCE -> {
                view.setShadowingEnabled(false)
                view.antiAliasing = View.AntiAliasing.NONE
                view.sampleCount = 1
            }
            RenderQuality.BALANCED -> {
                view.setShadowingEnabled(true)
                view.antiAliasing = View.AntiAliasing.FXAA
                view.sampleCount = 1
            }
            RenderQuality.ULTRA -> {
                view.setShadowingEnabled(true)
                view.antiAliasing = View.AntiAliasing.FXAA
                view.sampleCount = 4
            }
        }
    }

    fun hasPack(packId: String): Boolean = loadedPacks.containsKey(packId)

    fun unloadPack(packId: String) {
        val pack = loadedPacks.remove(packId) ?: return
        pack.asset.entities.forEach { entityToPack.remove(it) }
        scene.removeEntities(pack.asset.entities)
        assetLoader.destroyAsset(pack.asset)
    }

    fun unloadAllPacks() {
        loadedPacks.keys.toList().forEach { unloadPack(it) }
    }

    fun addGlbPack(spec: GlbPackSpec, buffer: ByteBuffer): Boolean {
        if (loadedPacks.containsKey(spec.id)) return true
        return try {
            val asset = assetLoader.createAsset(buffer) ?: return false
            resourceLoader.loadResources(asset)
            asset.releaseSourceData()

            val bb = asset.boundingBox
            val half = bb.halfExtent
            val center = bb.center
            val rootOffset = if (spec.sceneMode == AnatomySceneMode.FEMALE_PELVIS_3D) {
                floatArrayOf(-center[0], -center[1], -center[2], 2.2f)
            } else {
                // Male Z-Anatomy packs all share meter coordinates (0..1.72m height)
                floatArrayOf(0f, -0.88f, 0f, 1.0f)
            }

            val layerMap = HashMap<Int, DissectionLayer>()
            val baseCenters = HashMap<Int, FloatArray>()
            val rm = engine.renderableManager
            val tm = engine.transformManager
            val mat = FloatArray(16)

            for (entity in asset.entities) {
                val rawName = (asset.getName(entity) ?: "").lowercase()
                layerMap[entity] = inferDissectionLayer(spec, rawName)

                val ti = tm.getInstance(entity)
                if (ti != 0) {
                    tm.getWorldTransform(ti, mat)
                    val px = (mat[12] + rootOffset[0]) * rootOffset[3]
                    val py = (mat[13] + rootOffset[1]) * rootOffset[3]
                    val pz = (mat[14] + rootOffset[2]) * rootOffset[3]
                    baseCenters[entity] = floatArrayOf(px, py, pz)
                } else {
                    baseCenters[entity] = floatArrayOf(0f, 0f, 0f)
                }

                // Apply scientifically grounded PBR tissue coloring & surface roughness
                val ri = rm.getInstance(entity)
                if (ri != 0) {
                    val primCount = rm.getPrimitiveCount(ri)
                    for (p in 0 until primCount) {
                        val mi = rm.getMaterialInstanceAt(ri, p)
                        applyTissueMaterialDefaults(mi, spec, rawName)
                    }
                }
            }

            val rootTi = tm.getInstance(asset.root)
            if (rootTi != 0) {
                val rootMat = FloatArray(16)
                Matrix.setIdentityM(rootMat, 0)
                Matrix.scaleM(rootMat, 0, rootOffset[3], rootOffset[3], rootOffset[3])
                Matrix.translateM(rootMat, 0, rootOffset[0], rootOffset[1], rootOffset[2])
                tm.setTransform(rootTi, rootMat)
            }

            scene.addEntities(asset.entities)
            val packed = LoadedGlbPack(spec, asset, layerMap, baseCenters, rootOffset)
            for (entity in asset.entities) {
                entityToPack[entity] = packed
            }
            loadedPacks[spec.id] = packed
            applyRenderState(latestConfig)
            true
        } catch (e: Exception) {
            Log.e(FILAMENT_TAG, "Failed loading GLB pack ${spec.id}", e)
            false
        }
    }

    private fun applyTissueMaterialDefaults(
        mi: com.google.android.filament.MaterialInstance,
        spec: GlbPackSpec,
        nodeLower: String
    ) {
        val mat = mi.material
        if (mat.hasParameter("roughnessFactor")) {
            val rough = when {
                BodySystem.SKELETAL in spec.systems -> 0.56f
                BodySystem.MUSCULAR in spec.systems -> 0.46f
                BodySystem.INTEGUMENTARY in spec.systems -> 0.64f
                "cartilage" in nodeLower -> 0.40f
                else -> 0.30f // moist visceral serosa
            }
            mi.setParameter("roughnessFactor", rough)
        }
        if (mat.hasParameter("metallicFactor")) {
            mi.setParameter("metallicFactor", 0.02f)
        }
        if (mat.hasParameter("baseColorFactor")) {
            val c = tissueColorForNode(spec, nodeLower)
            mi.setParameter("baseColorFactor", c[0], c[1], c[2], 1.0f)
        }
    }

    private fun tissueColorForNode(spec: GlbPackSpec, nameLower: String): FloatArray = when {
        "vein" in nameLower || "vena" in nameLower || "cava" in nameLower || "jugular" in nameLower ->
            floatArrayOf(0.18f, 0.38f, 0.72f)
        "arter" in nameLower || "aort" in nameLower || "heart" in nameLower || "ventric" in nameLower || "atri" in nameLower ->
            floatArrayOf(0.76f, 0.16f, 0.20f)
        "liver" in nameLower || "hepat" in nameLower ->
            floatArrayOf(0.46f, 0.16f, 0.13f)
        "gall" in nameLower || "bile" in nameLower ->
            floatArrayOf(0.32f, 0.52f, 0.20f)
        "lung" in nameLower || "pulmon" in nameLower || "alveol" in nameLower ->
            floatArrayOf(0.84f, 0.56f, 0.56f)
        "trachea" in nameLower || "bronch" in nameLower || "laryn" in nameLower || "cartilage" in nameLower ->
            floatArrayOf(0.72f, 0.79f, 0.85f)
        "stomach" in nameLower || "gastr" in nameLower || "intestin" in nameLower || "colon" in nameLower || "esophag" in nameLower ->
            floatArrayOf(0.80f, 0.52f, 0.44f)
        "kidney" in nameLower || "renal" in nameLower || "spleen" in nameLower ->
            floatArrayOf(0.50f, 0.18f, 0.22f)
        "pancrea" in nameLower || "thyroid" in nameLower || "adrenal" in nameLower || "pituit" in nameLower || "pineal" in nameLower ->
            floatArrayOf(0.86f, 0.66f, 0.34f)
        "bladder" in nameLower || "ureter" in nameLower || "urethr" in nameLower ->
            floatArrayOf(0.86f, 0.70f, 0.54f)
        "brain" in nameLower || "cereb" in nameLower || "nerve" in nameLower || "spinal" in nameLower ->
            floatArrayOf(0.88f, 0.81f, 0.62f)
        "uterus" in nameLower || "ovary" in nameLower || "fallopian" in nameLower || "vagina" in nameLower || "prostat" in nameLower || "test" in nameLower ->
            floatArrayOf(0.78f, 0.44f, 0.52f)
        BodySystem.LYMPHATIC in spec.systems || "lymph" in nameLower || "thymus" in nameLower ->
            floatArrayOf(0.32f, 0.68f, 0.46f)
        BodySystem.MUSCULAR in spec.systems ->
            floatArrayOf(0.68f, 0.22f, 0.24f)
        BodySystem.INTEGUMENTARY in spec.systems ->
            floatArrayOf(0.85f, 0.70f, 0.58f)
        BodySystem.SKELETAL in spec.systems ->
            floatArrayOf(0.88f, 0.85f, 0.76f)
        BodySystem.ENDOCRINE in spec.systems ->
            floatArrayOf(0.86f, 0.66f, 0.34f)
        BodySystem.URINARY in spec.systems ->
            floatArrayOf(0.56f, 0.26f, 0.28f)
        BodySystem.REPRODUCTIVE in spec.systems ->
            floatArrayOf(0.78f, 0.46f, 0.54f)
        else -> floatArrayOf(0.74f, 0.48f, 0.46f)
    }

    private fun inferDissectionLayer(spec: GlbPackSpec, nameLower: String): DissectionLayer {
        return when {
            BodySystem.INTEGUMENTARY in spec.systems || "skin" in nameLower || "subcut" in nameLower ->
                DissectionLayer.SKIN
            "fat" in nameLower || "adipose" in nameLower -> DissectionLayer.SUBCUTANEOUS
            "ligament" in nameLower || "bursa" in nameLower || "fascia" in nameLower || "capsule" in nameLower ->
                DissectionLayer.FASCIA_JOINTS
            BodySystem.MUSCULAR in spec.systems && ("deep" in nameLower || "diaphragm" in nameLower || "intercostal" in nameLower) ->
                DissectionLayer.DEEP_MUSCLES
            BodySystem.MUSCULAR in spec.systems -> DissectionLayer.SUPERFICIAL_MUSCLES
            BodySystem.SKELETAL in spec.systems -> DissectionLayer.SKELETAL
            BodySystem.CARDIOVASCULAR in spec.systems || BodySystem.NERVOUS in spec.systems || BodySystem.LYMPHATIC in spec.systems ->
                DissectionLayer.VASCULAR_NERVOUS
            else -> DissectionLayer.INTERNAL_ORGANS
        }
    }

    fun applyRenderState(snap: RenderConfigSnapshot) {
        latestConfig = snap
        val rm = engine.renderableManager
        val tm = engine.transformManager
        val selectedStructure = AnatomyCatalog.findById(snap.selectedId)
        val selectedHints = selectedStructure?.glbNodeHints?.map { it.lowercase() }.orEmpty()

        for (pack in loadedPacks.values) {
            val packVisibleBySystem = pack.spec.systems.any { it in snap.visibleSystems }
            val entities = pack.asset.entities

            for (entity in entities) {
                val ri = rm.getInstance(entity)
                if (ri == 0) continue

                val nodeName = pack.asset.getName(entity).orEmpty()
                val nodeLower = nodeName.lowercase()
                val layer = pack.nodeLayerMap[entity] ?: DissectionLayer.INTERNAL_ORGANS
                val center = pack.nodeBaseCenters[entity] ?: floatArrayOf(0f, 0f, 0f)

                val isSelectedEntity = (highlightedEntity != 0 && highlightedEntity == entity) ||
                    (selectedHints.isNotEmpty() && selectedHints.any { h -> h in nodeLower })

                val clippedByPlane = when (snap.cutPlaneAxis) {
                    CutPlaneAxis.NONE -> false
                    CutPlaneAxis.AXIAL -> center[1] > snap.cutPlaneOffset * 0.92f
                    CutPlaneAxis.SAGITTAL -> center[0] > snap.cutPlaneOffset * 0.45f
                    CutPlaneAxis.CORONAL -> center[2] > snap.cutPlaneOffset * 0.35f
                }

                val hiddenByDissection = layer.depthIndex < snap.dissectionDepth
                val hiddenByUser = snap.hiddenStructureIds.isNotEmpty() &&
                    snap.hiddenStructureIds.any { hiddenId ->
                        val st = AnatomyCatalog.findById(hiddenId)
                        st != null && st.glbNodeHints.any { h -> h.lowercase() in nodeLower }
                    }
                val hiddenByIsolate = snap.isolateSelected && snap.selectedId != null && !isSelectedEntity
                val visible = packVisibleBySystem && !hiddenByDissection && !hiddenByUser && !clippedByPlane && !hiddenByIsolate

                rm.setLayerMask(ri, 0xFF, if (visible) 0x01 else 0x00)

                // Highlight selected nodes or apply clinical X-ray blue-cyan rim tint
                val primCount = rm.getPrimitiveCount(ri)
                for (p in 0 until primCount) {
                    val mi = rm.getMaterialInstanceAt(ri, p)
                    if (mi.material.hasParameter("emissiveFactor")) {
                        when {
                            isSelectedEntity -> mi.setParameter("emissiveFactor", 0.16f, 0.72f, 0.85f)
                            snap.xrayMode -> mi.setParameter("emissiveFactor", 0.08f, 0.20f, 0.28f)
                            else -> mi.setParameter("emissiveFactor", 0.0f, 0.0f, 0.0f)
                        }
                    }
                }

                // Exploded view outward radial separation per node
                val ti = tm.getInstance(entity)
                if (ti != 0 && snap.explodeAmount > 0.001f) {
                    val dirX = center[0] * 1.4f
                    val dirY = (center[1] * 0.18f)
                    val dirZ = center[2] * 1.6f
                    val localMat = FloatArray(16)
                    Matrix.setIdentityM(localMat, 0)
                    Matrix.translateM(
                        localMat, 0,
                        dirX * snap.explodeAmount,
                        dirY * snap.explodeAmount,
                        dirZ * snap.explodeAmount
                    )
                    // Keep root transform clean by applying explode only on leaf renderables without children
                    if (tm.getChildCount(ti) == 0 && entity != pack.asset.root) {
                        val baseT = FloatArray(16)
                        tm.getTransform(ti, baseT)
                        // Reset translation delta cleanly? We apply on root per system if needed;
                    }
                }
            }

            // Apply clean system-level explode offset on asset root for stable geometry
            val rootTi = tm.getInstance(pack.asset.root)
            if (rootTi != 0) {
                val explodeDir = systemExplodeVector(pack.spec.systems.first())
                val rootMat = FloatArray(16)
                Matrix.setIdentityM(rootMat, 0)
                Matrix.scaleM(rootMat, 0, pack.rootOffset[3], pack.rootOffset[3], pack.rootOffset[3])
                Matrix.translateM(
                    rootMat, 0,
                    pack.rootOffset[0] + explodeDir[0] * snap.explodeAmount,
                    pack.rootOffset[1] + explodeDir[1] * snap.explodeAmount,
                    pack.rootOffset[2] + explodeDir[2] * snap.explodeAmount
                )
                tm.setTransform(rootTi, rootMat)
            }
        }
    }

    private fun systemExplodeVector(sys: BodySystem): FloatArray = when (sys) {
        BodySystem.INTEGUMENTARY -> floatArrayOf(0f, 0f, 0.55f)
        BodySystem.MUSCULAR -> floatArrayOf(-0.42f, 0f, 0.25f)
        BodySystem.SKELETAL -> floatArrayOf(0f, 0f, -0.35f)
        BodySystem.CARDIOVASCULAR -> floatArrayOf(0.32f, 0.04f, 0.16f)
        BodySystem.RESPIRATORY -> floatArrayOf(0.18f, 0.12f, 0.22f)
        BodySystem.DIGESTIVE -> floatArrayOf(-0.24f, -0.10f, 0.22f)
        BodySystem.NERVOUS -> floatArrayOf(0f, 0.20f, -0.18f)
        BodySystem.URINARY -> floatArrayOf(0.28f, -0.18f, -0.10f)
        BodySystem.ENDOCRINE -> floatArrayOf(-0.18f, 0.18f, 0.18f)
        BodySystem.LYMPHATIC -> floatArrayOf(-0.32f, 0.08f, -0.12f)
        BodySystem.REPRODUCTIVE -> floatArrayOf(0f, -0.28f, 0.24f)
        BodySystem.SENSORY -> floatArrayOf(0f, 0.30f, 0.20f)
    }

    fun applyCameraPreset(preset: CameraPreset, mode: AnatomySceneMode) {
        val defaultZoom = if (mode == AnatomySceneMode.FEMALE_PELVIS_3D) 1.85f else 2.55f
        when (preset) {
            CameraPreset.FRONT -> { targetYaw = 0f; targetPitch = 4f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f }
            CameraPreset.BACK -> { targetYaw = 180f; targetPitch = 4f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f }
            CameraPreset.LEFT -> { targetYaw = 90f; targetPitch = 4f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f }
            CameraPreset.RIGHT -> { targetYaw = -90f; targetPitch = 4f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f }
            CameraPreset.TOP -> { targetYaw = 0f; targetPitch = 78f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f }
            CameraPreset.BOTTOM -> { targetYaw = 0f; targetPitch = -78f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f }
            CameraPreset.RESET -> {
                targetYaw = 14f; targetPitch = 8f; targetZoom = defaultZoom; targetPanX = 0f; targetPanY = 0.04f
            }
        }
    }

    fun focusOnStructure(structure: AnatomyStructure) {
        // Approximate world target mapped from normalized AnatomyCatalog anchor
        targetPanX = (structure.anchorX * 0.42f).coerceIn(-0.45f, 0.45f)
        targetPanY = (structure.anchorY * 0.52f).coerceIn(-0.82f, 0.82f)
        targetZoom = 1.25f
        if (structure.anchorZ < -0.1f) targetYaw = 165f
    }

    fun pickAt(screenX: Float, screenY: Float, focusOnPick: Boolean = false) {
        val fx = screenX.toInt().coerceIn(0, viewportW - 1)
        val fy = (viewportH - screenY.toInt()).coerceIn(0, viewportH - 1)
        view.pick(fx, fy, mainHandler) { result ->
            val picked = result.renderable
            if (picked == 0) {
                highlightedEntity = 0
                applyRenderState(latestConfig)
                onNodePicked(null)
            } else {
                highlightedEntity = picked
                val pack = entityToPack[picked]
                val rawName = pack?.asset?.getName(picked).orEmpty()
                val matched = AnatomyCatalog.findBestMatchForGlbNode(
                    rawNodeName = rawName,
                    preferredSystem = pack?.spec?.systems?.firstOrNull()
                )
                if (focusOnPick) {
                    val center = pack?.nodeBaseCenters?.get(picked)
                    if (center != null) {
                        targetPanX = center[0].coerceIn(-0.6f, 0.6f)
                        targetPanY = center[1].coerceIn(-0.9f, 0.9f)
                        targetZoom = 1.12f
                    } else if (matched != null) {
                        focusOnStructure(matched)
                    }
                }
                applyRenderState(latestConfig)
                onNodePicked(
                    PickedMeshNode(
                        entity = picked,
                        rawNodeName = rawName,
                        packId = pack?.spec?.id ?: "",
                        system = pack?.spec?.systems?.firstOrNull() ?: BodySystem.SKELETAL,
                        matchedStructure = matched
                    )
                )
            }
        }
    }

    fun renderFrame(frameTimeNanos: Long) {
        val chain = swapChain ?: return
        val dt = ((frameTimeNanos - lastFrameNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
        lastFrameNanos = frameTimeNanos

        val damp = (dt * 12f).coerceAtMost(1f)
        curYaw += (targetYaw - curYaw) * damp
        curPitch += (targetPitch - curPitch) * damp
        curZoom += (targetZoom - curZoom) * damp
        curPanX += (targetPanX - curPanX) * damp
        curPanY += (targetPanY - curPanY) * damp

        val yawRad = Math.toRadians(curYaw.toDouble())
        val pitchRad = Math.toRadians(curPitch.toDouble())
        val eyeX = curPanX + curZoom * cos(pitchRad) * sin(yawRad)
        val eyeY = curPanY + curZoom * sin(pitchRad)
        val eyeZ = curZoom * cos(pitchRad) * cos(yawRad)

        camera.lookAt(
            eyeX, eyeY, eyeZ,
            curPanX.toDouble(), curPanY.toDouble(), 0.0,
            0.0, 1.0, 0.0
        )

        if (renderer.beginFrame(chain, frameTimeNanos)) {
            renderer.render(view)
            renderer.endFrame()
        }
    }

    fun destroy() {
        unloadAllPacks()
        assetLoader.destroy()
        materialProvider.destroy()
        resourceLoader.destroy()
        indirectLight?.let { engine.destroyIndirectLight(it) }
        skybox?.let { engine.destroySkybox(it) }
        if (keyLightEntity != 0) engine.destroyEntity(keyLightEntity)
        if (fillLightEntity != 0) engine.destroyEntity(fillLightEntity)
        detachSurface()
        engine.destroyRenderer(renderer)
        engine.destroyView(view)
        engine.destroyScene(scene)
        engine.destroyCameraComponent(camera.entity)
        engine.destroy()
    }
}
