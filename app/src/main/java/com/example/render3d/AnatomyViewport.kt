package com.example.render3d

import android.opengl.GLSurfaceView
import android.util.Log
import android.view.MotionEvent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.data.assets.ModelPackManager
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.AppLanguage
import com.example.model.CameraPreset
import javax.microedition.khronos.egl.EGL10
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.egl.EGLDisplay
import kotlin.math.hypot
import kotlin.math.roundToInt

private const val VIEWPORT_TAG = "CorAtlasViewport"

private class SafeEglConfigChooser : GLSurfaceView.EGLConfigChooser {
    override fun chooseConfig(egl: EGL10, display: EGLDisplay): EGLConfig {
        val candidates = listOf(
            intArrayOf(
                EGL10.EGL_RENDERABLE_TYPE, 4,
                EGL10.EGL_RED_SIZE, 8,
                EGL10.EGL_GREEN_SIZE, 8,
                EGL10.EGL_BLUE_SIZE, 8,
                EGL10.EGL_ALPHA_SIZE, 8,
                EGL10.EGL_DEPTH_SIZE, 16,
                EGL10.EGL_NONE
            ),
            intArrayOf(
                EGL10.EGL_RENDERABLE_TYPE, 4,
                EGL10.EGL_RED_SIZE, 8,
                EGL10.EGL_GREEN_SIZE, 8,
                EGL10.EGL_BLUE_SIZE, 8,
                EGL10.EGL_DEPTH_SIZE, 16,
                EGL10.EGL_NONE
            ),
            intArrayOf(
                EGL10.EGL_RENDERABLE_TYPE, 4,
                EGL10.EGL_RED_SIZE, 5,
                EGL10.EGL_GREEN_SIZE, 6,
                EGL10.EGL_BLUE_SIZE, 5,
                EGL10.EGL_DEPTH_SIZE, 16,
                EGL10.EGL_NONE
            ),
            intArrayOf(
                EGL10.EGL_RENDERABLE_TYPE, 4,
                EGL10.EGL_NONE
            )
        )
        val numConfig = IntArray(1)
        val configs = arrayOfNulls<EGLConfig>(1)
        for (spec in candidates) {
            if (egl.eglChooseConfig(display, spec, configs, 1, numConfig) &&
                numConfig[0] > 0 && configs[0] != null
            ) {
                return configs[0]!!
            }
        }
        Log.e(VIEWPORT_TAG, "No matching EGLConfig found for OpenGL ES 2.0")
        throw IllegalArgumentException("No EGLConfig matched for OpenGL ES 2.0")
    }
}

@Composable
fun AnatomyViewport(
    config: RenderConfigSnapshot,
    resolvedLanguage: AppLanguage,
    cameraPresetTrigger: Pair<CameraPreset, Int>,
    focusTarget: AnatomyStructure?,
    packManager: ModelPackManager,
    downloadedPackIds: Set<String>,
    onSelectStructure: (String?) -> Unit,
    onPickedRawNode: (PickedMeshNode?) -> Unit,
    modifier: Modifier = Modifier
) {
    if (config.sceneMode == AnatomySceneMode.BODY_3D ||
        config.sceneMode == AnatomySceneMode.FEMALE_PELVIS_3D
    ) {
        FilamentBodyViewport(
            config = config,
            packManager = packManager,
            downloadedPackIds = downloadedPackIds,
            cameraPresetTrigger = cameraPresetTrigger,
            focusTarget = focusTarget,
            onNodePicked = { picked ->
                onPickedRawNode(picked)
                if (picked?.matchedStructure != null) {
                    onSelectStructure(picked.matchedStructure.id)
                }
            },
            modifier = modifier
        )
        return
    }

    // HEART_3D Dynamic Physiological Cardiac Studio (OpenGL ES 2.0 real-time chambers + blood flow + cutaway)
    var projectedPins by remember { mutableStateOf<List<ProjectedPin>>(emptyList()) }
    val renderer = remember {
        AnatomyGlRenderer { pins ->
            projectedPins = pins
        }
    }

    LaunchedEffect(config) {
        renderer.config = config
    }

    LaunchedEffect(cameraPresetTrigger, config.sceneMode) {
        renderer.applyCameraPreset(cameraPresetTrigger.first, config.sceneMode)
    }

    LaunchedEffect(focusTarget?.id) {
        if (focusTarget != null) {
            renderer.focusOnStructure(focusTarget)
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    var glSurfaceRef by remember { mutableStateOf<GLSurfaceView?>(null) }
    DisposableEffect(lifecycleOwner, glSurfaceRef) {
        val surface = glSurfaceRef
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> runCatching { surface?.onResume() }
                Lifecycle.Event.ON_PAUSE -> runCatching { surface?.onPause() }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            runCatching { surface?.onPause() }
        }
    }

    Box(modifier = modifier) {
        AndroidView(
            modifier = Modifier.matchParentSize(),
            factory = { ctx ->
                var lastX = 0f
                var lastY = 0f
                var downX = 0f
                var downY = 0f
                var downTime = 0L
                var lastTapTime = 0L
                var prevSpan = 0f
                var prevMidX = 0f
                var prevMidY = 0f
                var multiTouchActive = false

                GLSurfaceView(ctx).apply {
                    setEGLContextClientVersion(2)
                    setEGLConfigChooser(SafeEglConfigChooser())
                    setRenderer(renderer)
                    renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY

                    setOnTouchListener { _, event ->
                        when (event.actionMasked) {
                            MotionEvent.ACTION_DOWN -> {
                                lastX = event.x
                                lastY = event.y
                                downX = event.x
                                downY = event.y
                                downTime = System.currentTimeMillis()
                                multiTouchActive = false
                                true
                            }
                            MotionEvent.ACTION_POINTER_DOWN -> {
                                if (event.pointerCount >= 2) {
                                    multiTouchActive = true
                                    val dx = event.getX(1) - event.getX(0)
                                    val dy = event.getY(1) - event.getY(0)
                                    prevSpan = hypot(dx, dy).coerceAtLeast(1f)
                                    prevMidX = (event.getX(0) + event.getX(1)) * 0.5f
                                    prevMidY = (event.getY(0) + event.getY(1)) * 0.5f
                                }
                                true
                            }
                            MotionEvent.ACTION_MOVE -> {
                                if (event.pointerCount >= 2) {
                                    multiTouchActive = true
                                    val dx = event.getX(1) - event.getX(0)
                                    val dy = event.getY(1) - event.getY(0)
                                    val span = hypot(dx, dy).coerceAtLeast(1f)
                                    val midX = (event.getX(0) + event.getX(1)) * 0.5f
                                    val midY = (event.getY(0) + event.getY(1)) * 0.5f

                                    if (prevSpan > 1f) {
                                        val scale = prevSpan / span
                                        renderer.targetZoom = (renderer.targetZoom * scale).coerceIn(1.35f, 9.0f)
                                        val panScale = renderer.targetZoom * 0.0012f
                                        renderer.targetPanX = (renderer.targetPanX - (midX - prevMidX) * panScale).coerceIn(-1.4f, 1.4f)
                                        renderer.targetPanY = (renderer.targetPanY + (midY - prevMidY) * panScale).coerceIn(-1.7f, 1.7f)
                                    }
                                    prevSpan = span
                                    prevMidX = midX
                                    prevMidY = midY
                                } else if (!multiTouchActive) {
                                    val dx = event.x - lastX
                                    val dy = event.y - lastY
                                    renderer.targetYaw -= dx * 0.35f
                                    renderer.targetPitch = (renderer.targetPitch + dy * 0.30f).coerceIn(-75f, 75f)
                                    lastX = event.x
                                    lastY = event.y
                                }
                                true
                            }
                            MotionEvent.ACTION_UP -> {
                                val now = System.currentTimeMillis()
                                val dist = hypot(event.x - downX, event.y - downY)
                                val elapsed = now - downTime
                                if (!multiTouchActive && dist < 20f && elapsed < 300L) {
                                    val isDoubleTap = (now - lastTapTime) < 320L
                                    lastTapTime = if (isDoubleTap) 0L else now
                                    val picked = renderer.pickStructureAt(event.x, event.y)
                                    onPickedRawNode(null)
                                    onSelectStructure(picked)
                                    if (isDoubleTap && picked != null) {
                                        com.example.data.AnatomyCatalog.findById(picked)?.let {
                                            renderer.focusOnStructure(it)
                                        }
                                    }
                                }
                                true
                            }
                            else -> true
                        }
                    }
                    glSurfaceRef = this
                }
            }
        )

        AnimatedVisibility(
            visible = config.showPins,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.matchParentSize()
        ) {
            PinOverlayLayer(
                pins = projectedPins,
                selectedId = config.selectedId,
                sceneMode = config.sceneMode,
                resolvedLanguage = resolvedLanguage,
                darkTheme = config.darkTheme,
                onPinClick = {
                    onPickedRawNode(null)
                    onSelectStructure(it.id)
                }
            )
        }
    }
}

@Composable
private fun PinOverlayLayer(
    pins: List<ProjectedPin>,
    selectedId: String?,
    sceneMode: AnatomySceneMode,
    resolvedLanguage: AppLanguage,
    darkTheme: Boolean,
    onPinClick: (AnatomyStructure) -> Unit
) {
    val density = LocalDensity.current
    val visiblePins = remember(pins, selectedId, sceneMode, density) {
        val sorted = pins.sortedWith(
            compareByDescending<ProjectedPin> { it.structure.id == selectedId }
                .thenBy { it.depth }
        )
        val accepted = ArrayList<ProjectedPin>()
        val minDistPx = with(density) { 64.dp.toPx() }
        val maxPins = if (sceneMode == AnatomySceneMode.HEART_3D) 8 else 9
        for (pin in sorted) {
            if (accepted.size >= maxPins && pin.structure.id != selectedId) continue
            val collides = accepted.any {
                hypot(it.screenX - pin.screenX, it.screenY - pin.screenY) < minDistPx
            }
            if (!collides || pin.structure.id == selectedId) {
                accepted.add(pin)
            }
        }
        accepted
    }

    Box(modifier = Modifier) {
        for (pin in visiblePins) {
            val isSelected = pin.structure.id == selectedId
            val bgColor = when {
                isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.94f)
                darkTheme -> Color(0xCC0D1626)
                else -> Color(0xE6FFFFFF)
            }
            val borderColor = when {
                isSelected -> MaterialTheme.colorScheme.onPrimary
                else -> Color(pin.structure.accentHex).copy(alpha = 0.72f)
            }
            val textColor = when {
                isSelected -> MaterialTheme.colorScheme.onPrimary
                darkTheme -> Color(0xFFF1F5F9)
                else -> Color(0xFF0F172A)
            }
            val subTextColor = when {
                isSelected -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                darkTheme -> Color(0xFF94A3B8)
                else -> Color(0xFF475569)
            }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Column(
                    modifier = Modifier
                        .offset {
                            val sx = pin.screenX.takeIf { it.isFinite() } ?: 0f
                            val sy = pin.screenY.takeIf { it.isFinite() } ?: 0f
                            IntOffset(
                                x = (sx - 48f).roundToInt(),
                                y = (sy - 22f).roundToInt()
                            )
                        }
                        .clip(RoundedCornerShape(10.dp))
                        .background(bgColor)
                        .border(1.dp, borderColor, RoundedCornerShape(10.dp))
                        .clickable { onPinClick(pin.structure) }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = pin.structure.name.english,
                        color = textColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val secondary = if (resolvedLanguage == AppLanguage.ENGLISH) {
                        pin.structure.name.latin
                    } else {
                        "${pin.structure.name.latin} • ${pin.structure.name.localName(resolvedLanguage)}"
                    }
                    Text(
                        text = secondary,
                        color = subTextColor,
                        fontSize = 9.5.sp,
                        fontStyle = FontStyle.Italic,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
