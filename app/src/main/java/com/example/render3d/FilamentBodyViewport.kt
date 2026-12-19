package com.example.render3d

import android.annotation.SuppressLint
import android.view.Choreographer
import android.view.MotionEvent
import android.view.Surface
import android.view.SurfaceView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface as ComposeSurface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.assets.GlbPackSpec
import com.example.data.assets.ModelPackManager
import com.example.data.assets.ModelPackRegistry
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.CameraPreset
import com.google.android.filament.android.UiHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.hypot

@SuppressLint("ClickableViewAccessibility")
@Composable
fun FilamentBodyViewport(
    config: RenderConfigSnapshot,
    packManager: ModelPackManager,
    downloadedPackIds: Set<String>,
    cameraPresetTrigger: Pair<CameraPreset, Int>,
    focusTarget: AnatomyStructure?,
    onNodePicked: (PickedMeshNode?) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var isLoadingAssets by remember { mutableStateOf(true) }

    val controllerResult = remember {
        runCatching { FilamentSceneController(onNodePicked = onNodePicked) }
    }
    val controller = controllerResult.getOrNull()
    if (controller == null) {
        val errorMsg = controllerResult.exceptionOrNull()?.message ?: "OpenGL ES 3.0 / Filament unavailable on this device."
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            ComposeSurface(
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                tonalElevation = 6.dp,
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "3D Body PBR Viewer could not start here.\n$errorMsg",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(20.dp)
                )
            }
        }
        return
    }

    LaunchedEffect(config.darkTheme) {
        controller.setThemeBackground(config.darkTheme)
    }

    LaunchedEffect(config.quality) {
        controller.applyQuality(config.quality)
    }

    LaunchedEffect(config) {
        controller.applyRenderState(config)
    }

    LaunchedEffect(cameraPresetTrigger, config.sceneMode) {
        controller.applyCameraPreset(cameraPresetTrigger.first, config.sceneMode)
    }

    LaunchedEffect(focusTarget?.id) {
        if (focusTarget != null) {
            controller.focusOnStructure(focusTarget)
        }
    }

    // Load matching real GLB packs for the current scene mode & downloaded cache
    LaunchedEffect(config.sceneMode, downloadedPackIds) {
        isLoadingAssets = true
        val desiredPacks: List<GlbPackSpec> = ModelPackRegistry.allPacks.filter { spec ->
            spec.sceneMode == config.sceneMode &&
                (spec.isBundled || spec.id in downloadedPackIds || packManager.isPackAvailableLocally(spec))
        }
        val desiredIds = desiredPacks.map { it.id }.toSet()

        // Remove packs from other scene modes
        ModelPackRegistry.allPacks.filter { it.id !in desiredIds }.forEach { other ->
            if (controller.hasPack(other.id)) {
                controller.unloadPack(other.id)
            }
        }

        // Load each missing pack's ByteBuffer off-main, then upload to Filament on Main
        for (pack in desiredPacks) {
            if (!controller.hasPack(pack.id)) {
                val buf = withContext(Dispatchers.IO) { packManager.loadPackBytes(pack) }
                if (buf != null) {
                    controller.addGlbPack(pack, buf)
                }
            }
        }
        controller.applyRenderState(config)
        isLoadingAssets = false
    }

    DisposableEffect(controller) {
        val choreographer = Choreographer.getInstance()
        val frameCallback = object : Choreographer.FrameCallback {
            override fun doFrame(frameTimeNanos: Long) {
                choreographer.postFrameCallback(this)
                controller.renderFrame(frameTimeNanos)
            }
        }
        choreographer.postFrameCallback(frameCallback)
        onDispose {
            choreographer.removeFrameCallback(frameCallback)
            controller.destroy()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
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

                SurfaceView(ctx).apply {
                    val uiHelper = UiHelper(UiHelper.ContextErrorPolicy.DONT_CHECK)
                    uiHelper.renderCallback = object : UiHelper.RendererCallback {
                        override fun onNativeWindowChanged(surface: Surface) {
                            controller.attachSurface(surface)
                        }

                        override fun onDetachedFromSurface() {
                            controller.detachSurface()
                        }

                        override fun onResized(width: Int, height: Int) {
                            controller.resize(width, height)
                        }
                    }
                    uiHelper.attachTo(this)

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
                                        controller.targetZoom = (controller.targetZoom * scale).coerceIn(0.45f, 5.8f)
                                        val panScale = controller.targetZoom * 0.0010f
                                        controller.targetPanX = (controller.targetPanX - (midX - prevMidX) * panScale).coerceIn(-0.9f, 0.9f)
                                        controller.targetPanY = (controller.targetPanY + (midY - prevMidY) * panScale).coerceIn(-1.1f, 1.1f)
                                    }
                                    prevSpan = span
                                    prevMidX = midX
                                    prevMidY = midY
                                } else if (!multiTouchActive) {
                                    val dx = event.x - lastX
                                    val dy = event.y - lastY
                                    controller.targetYaw -= dx * 0.35f
                                    controller.targetPitch = (controller.targetPitch + dy * 0.30f).coerceIn(-80f, 80f)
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
                                    controller.pickAt(event.x, event.y, focusOnPick = isDoubleTap)
                                }
                                true
                            }
                            else -> true
                        }
                    }
                }
            }
        )

        if (isLoadingAssets) {
            ComposeSurface(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                tonalElevation = 6.dp
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterStart))
                    Text(
                        text = if (config.sceneMode == AnatomySceneMode.FEMALE_PELVIS_3D) {
                            "Loading NIH HRA 3D Atlas..."
                        } else {
                            "Loading Z-Anatomy PBR Atlas..."
                        },
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(start = 48.dp)
                    )
                }
            }
        }
    }
}
