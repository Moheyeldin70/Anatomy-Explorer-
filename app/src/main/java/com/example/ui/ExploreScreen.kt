package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.OpenInFull
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Woman
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.i18n.UiStrings
import com.example.model.AnatomySceneMode
import com.example.model.BodySystem
import com.example.model.CameraPreset
import com.example.model.CutPlaneAxis
import com.example.model.DissectionLayer
import com.example.model.PhysiologySimType
import com.example.render3d.AnatomyViewport
import com.example.ui.theme.SystemCardioColor
import com.example.ui.theme.SystemDigestiveColor
import com.example.ui.theme.SystemEndocrineColor
import com.example.ui.theme.SystemIntegumentaryColor
import com.example.ui.theme.SystemLymphaticColor
import com.example.ui.theme.SystemMuscularColor
import com.example.ui.theme.SystemNervousColor
import com.example.ui.theme.SystemReproductiveColor
import com.example.ui.theme.SystemRespiratoryColor
import com.example.ui.theme.SystemSensoryColor
import com.example.ui.theme.SystemSkeletalColor
import com.example.ui.theme.SystemUrinaryColor
import com.example.viewmodel.AnatomyUiState
import com.example.viewmodel.AnatomyViewModel

@Composable
fun ExploreScreen(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel,
    modifier: Modifier = Modifier
) {
    var showExplodeSlider by remember { mutableStateOf(false) }
    var showDissectSlider by remember { mutableStateOf(false) }
    var showSlicePanel by remember { mutableStateOf(false) }
    var showBpmSlider by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        // 1. Real-time 3D Viewport (Filament GLB PBR for Body/Female Pelvis, Dynamic Cardiac GL for Heart)
        AnatomyViewport(
            config = state.toRenderSnapshot(),
            resolvedLanguage = state.resolvedLanguage,
            cameraPresetTrigger = state.cameraPreset to state.cameraPresetNonce,
            focusTarget = state.focusTarget,
            packManager = viewModel.packManager,
            downloadedPackIds = state.downloadedPackIds,
            onSelectStructure = { pickedId -> viewModel.selectStructure(pickedId) },
            onPickedRawNode = { picked -> viewModel.onPickedRawNode(picked) },
            modifier = Modifier.fillMaxSize()
        )

        // Fullscreen exit floating button (always accessible in immersive mode)
        if (state.fullscreen3d) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                tonalElevation = 6.dp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(14.dp)
            ) {
                IconButton(
                    onClick = { viewModel.toggleFullscreen3d() },
                    modifier = Modifier.testTag("exit_fullscreen_button")
                ) {
                    Icon(Icons.Default.FullscreenExit, contentDescription = "Exit full screen")
                }
            }
        }

        // 2. Top Floating HUD
        AnimatedVisibility(
            visible = !state.fullscreen3d,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
        ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                    tonalElevation = 6.dp
                ) {
                    Row(
                        modifier = Modifier
                            .horizontalScroll(rememberScrollState())
                            .padding(4.dp)
                    ) {
                        ModeChip(
                            label = strings.modeHeart3d,
                            icon = Icons.Default.Favorite,
                            selected = state.sceneMode == AnatomySceneMode.HEART_3D,
                            onClick = {
                                showDissectSlider = false
                                viewModel.setSceneMode(AnatomySceneMode.HEART_3D)
                            },
                            testTag = "mode_heart_chip"
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        ModeChip(
                            label = strings.modeBody3d,
                            icon = Icons.Default.AccessibilityNew,
                            selected = state.sceneMode == AnatomySceneMode.BODY_3D,
                            onClick = {
                                showBpmSlider = false
                                viewModel.setSceneMode(AnatomySceneMode.BODY_3D)
                            },
                            testTag = "mode_body_chip"
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        ModeChip(
                            label = strings.modeFemale3d,
                            icon = Icons.Default.Woman,
                            selected = state.sceneMode == AnatomySceneMode.FEMALE_PELVIS_3D,
                            onClick = {
                                showBpmSlider = false
                                viewModel.setSceneMode(AnatomySceneMode.FEMALE_PELVIS_3D)
                            },
                            testTag = "mode_female_chip"
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                        tonalElevation = 6.dp
                    ) {
                        IconButton(
                            onClick = { viewModel.toggleFullscreen3d() },
                            modifier = Modifier.testTag("fullscreen_toggle_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Fullscreen,
                                contentDescription = "Full screen 3D",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                        tonalElevation = 6.dp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { viewModel.openSettings(true) }
                            .testTag("settings_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = strings.settingsTitle,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = state.resolvedLanguage.code.uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Camera Angle Preset Strip (Front, Back, Left, Right, Top, Bottom)
            Row(
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
            ) {
                listOf(
                    CameraPreset.FRONT to "Front",
                    CameraPreset.BACK to "Back",
                    CameraPreset.LEFT to "Left",
                    CameraPreset.RIGHT to "Right",
                    CameraPreset.TOP to "Top",
                    CameraPreset.BOTTOM to "Bottom"
                ).forEach { (preset, label) ->
                    val active = state.cameraPreset == preset
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (active) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f)
                        else MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { viewModel.applyCameraPreset(preset) }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .testTag("cam_${preset.name.lowercase()}")
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                            color = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Secondary HUD bar: 12 Body Systems filter OR Heart BPM pill
            if (state.sceneMode != AnatomySceneMode.HEART_3D) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    BodySystem.entries.forEach { system ->
                        val active = system in state.visibleSystems
                        val dotColor = systemColor(system)
                        FilterChip(
                            selected = active,
                            onClick = { viewModel.toggleSystem(system) },
                            label = {
                                Text(
                                    text = strings.systemName(system),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    fontSize = 11.5.sp
                                )
                            },
                            leadingIcon = {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(if (active) dotColor else Color.Gray)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                selectedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.94f)
                            ),
                            modifier = Modifier.testTag("system_chip_${system.id}")
                        )
                    }
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showBpmSlider = !showBpmSlider }
                            .testTag("bpm_pill")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            IconButton(
                                onClick = { viewModel.toggleHeartbeat() },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("heartbeat_toggle_button")
                            ) {
                                Icon(
                                    imageVector = if (state.heartbeatPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (state.heartbeatPlaying) strings.pauseHeartbeat else strings.playHeartbeat,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "${state.bpm} ${strings.bpmUnit}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(end = 6.dp)
                            )
                        }
                    }

                    Text(
                        text = strings.tapHint,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.7f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }

                AnimatedVisibility(visible = showBpmSlider) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                        modifier = Modifier.widthIn(max = 320.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text("40", style = MaterialTheme.typography.labelSmall)
                            Slider(
                                value = state.bpm.toFloat(),
                                onValueChange = { viewModel.setBpm(it.toInt()) },
                                valueRange = 40f..180f,
                                colors = SliderDefaults.colors(
                                    thumbColor = MaterialTheme.colorScheme.secondary,
                                    activeTrackColor = MaterialTheme.colorScheme.secondary
                                ),
                                modifier = Modifier.weight(1f).padding(horizontal = 8.dp).testTag("bpm_slider")
                            )
                            Text("180", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
        }

        // 3. Bottom Controls & Inspector Card
        AnimatedVisibility(
            visible = !state.fullscreen3d,
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut() + slideOutVertically { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Active Guided Anatomical Tour Banner
            state.activeTour?.let { tour ->
                val stop = tour.stops.getOrNull(state.activeTourStopIndex)
                if (stop != null) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.95f),
                        modifier = Modifier.widthIn(max = 560.dp).fillMaxWidth().testTag("active_tour_banner")
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "${tour.title} • ${state.activeTourStopIndex + 1}/${tour.stops.size}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Row {
                                    IconButton(
                                        onClick = {
                                            com.example.data.AnatomyCatalog.findById(stop.structureId)?.let {
                                                viewModel.speakStructure(it)
                                            }
                                        },
                                        modifier = Modifier.testTag("tour_speak_button")
                                    ) {
                                        Icon(Icons.Default.VolumeUp, contentDescription = "Narrate stop", tint = MaterialTheme.colorScheme.primary)
                                    }
                                    IconButton(onClick = { viewModel.prevTourStop() }, enabled = state.activeTourStopIndex > 0) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous stop")
                                    }
                                    IconButton(onClick = { viewModel.nextTourStop() }, enabled = state.activeTourStopIndex < tour.stops.lastIndex) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next stop")
                                    }
                                    IconButton(onClick = { viewModel.endTour() }) {
                                        Icon(Icons.Default.Close, contentDescription = "End tour")
                                    }
                                }
                            }
                            Text(stop.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(stop.narration, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            // Hidden structures quick-restore chip
            if (state.hiddenStructureIds.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.92f),
                    modifier = Modifier.clip(RoundedCornerShape(12.dp)).clickable { viewModel.unhideAllStructures() }
                ) {
                    Text(
                        text = "${state.hiddenStructureIds.size} hidden • Tap to restore all",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
            // Optional Dissection Layer Slider (Skin -> Deep Viscera)
            AnimatedVisibility(visible = showDissectSlider) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    modifier = Modifier.widthIn(max = 460.dp)
                ) {
                    val activeLayer = DissectionLayer.entries.getOrNull(state.dissectionDepth) ?: DissectionLayer.SKIN
                    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(strings.dissectionLabel, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                            Text(
                                text = "Layer ${state.dissectionDepth + 1}/8: ${strings.dissectionLayerName(activeLayer)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Slider(
                            value = state.dissectionDepth.toFloat(),
                            onValueChange = { viewModel.setDissectionDepth(it.toInt()) },
                            valueRange = 0f..7f,
                            steps = 6,
                            modifier = Modifier.testTag("dissection_slider")
                        )
                    }
                }
            }

            // Optional Cross-Section Slice Panel
            AnimatedVisibility(visible = showSlicePanel) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    modifier = Modifier.widthIn(max = 460.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                            CutPlaneAxis.entries.forEach { axis ->
                                FilterChip(
                                    selected = state.cutPlaneAxis == axis,
                                    onClick = { viewModel.setCutPlane(axis) },
                                    label = { Text(axis.name.lowercase().replaceFirstChar { it.uppercase() }, fontSize = 11.sp) },
                                    modifier = Modifier.testTag("slice_${axis.name.lowercase()}")
                                )
                            }
                        }
                        if (state.cutPlaneAxis != CutPlaneAxis.NONE) {
                            Slider(
                                value = state.cutPlaneOffset,
                                onValueChange = { viewModel.setCutPlane(state.cutPlaneAxis, it) },
                                valueRange = -1f..1f,
                                modifier = Modifier.testTag("slice_offset_slider")
                            )
                        }
                    }
                }
            }

            // Optional Explode Slider
            AnimatedVisibility(visible = showExplodeSlider) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    modifier = Modifier.widthIn(max = 420.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 4.dp)
                    ) {
                        Text(strings.explodeView, style = MaterialTheme.typography.labelMedium)
                        Slider(
                            value = state.explodeAmount,
                            onValueChange = { viewModel.setExplodeAmount(it) },
                            valueRange = 0f..1f,
                            modifier = Modifier.weight(1f).padding(horizontal = 10.dp).testTag("explode_slider")
                        )
                        Text("${(state.explodeAmount * 100).toInt()}%", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }

            // Selected Structure Inspector Card
            AnimatedVisibility(
                visible = state.selectedStructure != null,
                enter = fadeIn() + slideInVertically { it / 2 },
                exit = fadeOut() + slideOutVertically { it / 2 }
            ) {
                state.selectedStructure?.let { structure ->
                    StructureInspectorCard(
                        structure = structure,
                        strings = strings,
                        resolvedLanguage = state.resolvedLanguage,
                        isIsolated = state.isolateSelected,
                        isBookmarked = structure.id in state.bookmarkedIds,
                        savedNote = state.noteFor(structure.id),
                        onToggleIsolate = { viewModel.toggleIsolate() },
                        onToggleBookmark = { viewModel.toggleBookmark(structure.id) },
                        onSpeak = { viewModel.speakStructure(structure) },
                        onHide = { viewModel.toggleHideStructure(structure.id) },
                        onCompare = { viewModel.openCompare(true) },
                        onSaveNote = { text -> viewModel.saveStudyNote(structure.id, text) },
                        onAskAi = {
                            viewModel.askAi(
                                "Explain ${structure.name.english} (${structure.name.latin}) including function and clinical relevance."
                            )
                        },
                        onFocusCamera = { viewModel.inspectStructureIn3d(structure) },
                        onDismiss = { viewModel.selectStructure(null) }
                    )
                }
            }

            // Compact Professional 3D Tool Dock
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                tonalElevation = 8.dp,
                modifier = Modifier
                    .widthIn(max = 620.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
            ) {
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 6.dp, vertical = 5.dp),
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (state.sceneMode != AnatomySceneMode.HEART_3D) {
                        ToolDockButton(
                            icon = Icons.Default.Layers,
                            label = strings.dissectionLabel,
                            active = showDissectSlider || state.dissectionDepth > 0,
                            onClick = {
                                showDissectSlider = !showDissectSlider
                                showSlicePanel = false
                                showExplodeSlider = false
                            },
                            testTag = "tool_dissect"
                        )
                    } else {
                        ToolDockButton(
                            icon = Icons.Default.Layers,
                            label = strings.cutawayMode,
                            active = state.cutawayValves,
                            onClick = { viewModel.toggleCutawayValves() },
                            testTag = "tool_valves"
                        )
                        ToolDockButton(
                            icon = Icons.Default.WaterDrop,
                            label = strings.bloodFlow,
                            active = state.showBloodFlow,
                            onClick = { viewModel.toggleBloodFlow() },
                            testTag = "tool_flow"
                        )
                    }
                    ToolDockButton(
                        icon = Icons.Default.ContentCut,
                        label = strings.cutPlaneLabel,
                        active = showSlicePanel || state.cutPlaneAxis != CutPlaneAxis.NONE,
                        onClick = {
                            showSlicePanel = !showSlicePanel
                            showDissectSlider = false
                            showExplodeSlider = false
                        },
                        testTag = "tool_slice"
                    )
                    ToolDockButton(
                        icon = Icons.Default.Grain,
                        label = strings.xrayMode,
                        active = state.xrayMode,
                        onClick = { viewModel.toggleXray() },
                        testTag = "tool_xray"
                    )
                    ToolDockButton(
                        icon = Icons.Default.OpenInFull,
                        label = strings.explodeView,
                        active = showExplodeSlider || state.explodeAmount > 0.02f,
                        onClick = {
                            showExplodeSlider = !showExplodeSlider
                            showDissectSlider = false
                            showSlicePanel = false
                        },
                        testTag = "tool_explode"
                    )
                    ToolDockButton(
                        icon = Icons.Default.MonitorHeart,
                        label = strings.simulationsLabel,
                        active = state.showSimulationsSheet,
                        onClick = {
                            val defaultSim = when (state.selectedStructure?.system) {
                                BodySystem.RESPIRATORY -> PhysiologySimType.LUNG_VENTILATION
                                BodySystem.DIGESTIVE -> PhysiologySimType.DIGESTIVE_PERISTALSIS
                                BodySystem.URINARY -> PhysiologySimType.RENAL_FILTRATION
                                BodySystem.NERVOUS -> PhysiologySimType.NEURAL_CONDUCTION
                                BodySystem.MUSCULAR -> PhysiologySimType.MUSCLE_CONTRACTION
                                else -> PhysiologySimType.CARDIAC_CYCLE
                            }
                            viewModel.openSimulations(true, defaultSim)
                        },
                        testTag = "tool_physio"
                    )
                    if (state.sceneMode != AnatomySceneMode.HEART_3D) {
                        ToolDockButton(
                            icon = Icons.Default.Visibility,
                            label = strings.showAll,
                            active = state.visibleSystems.size == BodySystem.entries.size && state.dissectionDepth == 0,
                            onClick = { viewModel.showAllSystems() },
                            testTag = "tool_show_all"
                        )
                    } else {
                        ToolDockButton(
                            icon = Icons.Default.Label,
                            label = strings.labelsToggle,
                            active = state.showLabels,
                            onClick = { viewModel.toggleLabels() },
                            testTag = "tool_labels"
                        )
                    }
                    ToolDockButton(
                        icon = Icons.Default.CompareArrows,
                        label = "Compare",
                        active = state.showCompareSheet,
                        onClick = { viewModel.openCompare(true) },
                        testTag = "tool_compare"
                    )
                    ToolDockButton(
                        icon = Icons.Default.Refresh,
                        label = strings.resetCamera,
                        active = false,
                        onClick = { viewModel.resetCamera() },
                        testTag = "tool_reset"
                    )
                }
            }
        }
        }
    }

    if (state.showSimulationsSheet) {
        PhysiologySimSheet(
            activeSim = state.activeSimulation,
            bpm = state.bpm,
            onSelectSim = { viewModel.setActiveSimulation(it) },
            onBpmChanged = { viewModel.setBpm(it) },
            onDismiss = { viewModel.openSimulations(false) }
        )
    }

    if (state.showCompareSheet) {
        CompareSheet(
            state = state,
            viewModel = viewModel,
            onDismiss = { viewModel.openCompare(false) }
        )
    }
}

@Composable
private fun ModeChip(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bg = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
    val fg = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp)
            .testTag(testTag)
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = fg, modifier = Modifier.size(15.dp))
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = label,
            color = fg,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
private fun ToolDockButton(
    icon: ImageVector,
    label: String,
    active: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bg = if (active) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
    val fg = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .testTag(testTag)
    ) {
        Icon(imageVector = icon, contentDescription = label, tint = fg, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = label, color = fg, fontSize = 10.sp, maxLines = 1)
    }
}

fun systemColor(system: BodySystem): Color = when (system) {
    BodySystem.INTEGUMENTARY -> SystemIntegumentaryColor
    BodySystem.CARDIOVASCULAR -> SystemCardioColor
    BodySystem.SKELETAL -> SystemSkeletalColor
    BodySystem.MUSCULAR -> SystemMuscularColor
    BodySystem.RESPIRATORY -> SystemRespiratoryColor
    BodySystem.NERVOUS -> SystemNervousColor
    BodySystem.DIGESTIVE -> SystemDigestiveColor
    BodySystem.URINARY -> SystemUrinaryColor
    BodySystem.ENDOCRINE -> SystemEndocrineColor
    BodySystem.LYMPHATIC -> SystemLymphaticColor
    BodySystem.REPRODUCTIVE -> SystemReproductiveColor
    BodySystem.SENSORY -> SystemSensoryColor
}
