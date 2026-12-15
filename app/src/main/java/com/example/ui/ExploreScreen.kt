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
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FilterCenterFocus
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.OpenInFull
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.WaterDrop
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
import com.example.render3d.AnatomyViewport
import com.example.ui.theme.SystemCardioColor
import com.example.ui.theme.SystemDigestiveColor
import com.example.ui.theme.SystemMuscularColor
import com.example.ui.theme.SystemNervousColor
import com.example.ui.theme.SystemRespiratoryColor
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
    var showBpmSlider by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        // 1. Real-time 3D OpenGL ES Viewport
        AnatomyViewport(
            config = state.toRenderSnapshot(),
            resolvedLanguage = state.resolvedLanguage,
            cameraResetNonce = state.cameraResetNonce,
            focusTarget = state.focusTarget,
            onSelectStructure = { pickedId -> viewModel.selectStructure(pickedId) },
            modifier = Modifier.fillMaxSize()
        )

        // 2. Top Floating HUD
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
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
                // Mode Switcher: Heart 3D vs Body 3D
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                    tonalElevation = 6.dp
                ) {
                    Row(modifier = Modifier.padding(4.dp)) {
                        ModeChip(
                            label = strings.modeHeart3d,
                            icon = Icons.Default.Favorite,
                            selected = state.sceneMode == AnatomySceneMode.HEART_3D,
                            onClick = {
                                showExplodeSlider = false
                                viewModel.setSceneMode(AnatomySceneMode.HEART_3D)
                            },
                            testTag = "mode_heart_chip"
                        )
                        Spacer(modifier = Modifier.width(4.dp))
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
                    }
                }

                // Language / Settings Quick Button
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                    tonalElevation = 6.dp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { viewModel.openSettings(true) }
                        .testTag("settings_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = strings.settingsTitle,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = state.resolvedLanguage.code.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Secondary HUD bar: Systems filter in Body 3D OR Live Pulse BPM pill in Heart 3D
            if (state.sceneMode == AnatomySceneMode.BODY_3D) {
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
                                    fontSize = 12.sp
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
                // Heart 3D physiological telemetry + BPM pill
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showBpmSlider = !showBpmSlider }
                            .testTag("bpm_pill")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            IconButton(
                                onClick = { viewModel.toggleHeartbeat() },
                                modifier = Modifier
                                    .size(32.dp)
                                    .testTag("heartbeat_toggle_button")
                            ) {
                                Icon(
                                    imageVector = if (state.heartbeatPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (state.heartbeatPlaying) strings.pauseHeartbeat else strings.playHeartbeat,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${state.bpm} ${strings.bpmUnit}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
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
                            .background(
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                                RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }

                AnimatedVisibility(visible = showBpmSlider) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                        modifier = Modifier.widthIn(max = 320.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "40",
                                style = MaterialTheme.typography.labelSmall
                            )
                            Slider(
                                value = state.bpm.toFloat(),
                                onValueChange = { viewModel.setBpm(it.toInt()) },
                                valueRange = 40f..180f,
                                colors = SliderDefaults.colors(
                                    thumbColor = MaterialTheme.colorScheme.secondary,
                                    activeTrackColor = MaterialTheme.colorScheme.secondary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = 8.dp)
                                    .testTag("bpm_slider")
                            )
                            Text(
                                text = "180",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }

        // 3. Bottom Controls & Selected Structure Inspector
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Optional Explode Slider
            AnimatedVisibility(visible = showExplodeSlider) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                    modifier = Modifier.widthIn(max = 420.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = strings.explodeView,
                            style = MaterialTheme.typography.labelMedium
                        )
                        Slider(
                            value = state.explodeAmount,
                            onValueChange = { viewModel.setExplodeAmount(it) },
                            valueRange = 0f..1f,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 10.dp)
                                .testTag("explode_slider")
                        )
                        Text(
                            text = "${(state.explodeAmount * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }

            // Structure Inspector Card (when tapped or selected)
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
                        onToggleIsolate = { viewModel.toggleIsolate() },
                        onFocusCamera = { viewModel.inspectStructureIn3d(structure) },
                        onDismiss = { viewModel.selectStructure(null) }
                    )
                }
            }

            // Compact 3D Tool Dock
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
                tonalElevation = 8.dp,
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                        RoundedCornerShape(18.dp)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ToolDockButton(
                        icon = Icons.Default.Grain,
                        label = strings.xrayMode,
                        active = state.xrayMode,
                        onClick = { viewModel.toggleXray() },
                        testTag = "tool_xray"
                    )
                    if (state.sceneMode == AnatomySceneMode.HEART_3D) {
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
                    } else {
                        ToolDockButton(
                            icon = Icons.Default.Visibility,
                            label = strings.showAll,
                            active = state.visibleSystems.size == BodySystem.entries.size,
                            onClick = { viewModel.showAllSystems() },
                            testTag = "tool_show_all"
                        )
                    }
                    ToolDockButton(
                        icon = Icons.Default.OpenInFull,
                        label = strings.explodeView,
                        active = showExplodeSlider || state.explodeAmount > 0.02f,
                        onClick = { showExplodeSlider = !showExplodeSlider },
                        testTag = "tool_explode"
                    )
                    ToolDockButton(
                        icon = Icons.Default.Label,
                        label = strings.labelsToggle,
                        active = state.showLabels,
                        onClick = { viewModel.toggleLabels() },
                        testTag = "tool_labels"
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
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .testTag(testTag)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = fg,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            color = fg,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold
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
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = fg,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            color = fg,
            fontSize = 10.5.sp,
            maxLines = 1
        )
    }
}

private fun systemColor(system: BodySystem): Color = when (system) {
    BodySystem.CARDIOVASCULAR -> SystemCardioColor
    BodySystem.SKELETAL -> SystemSkeletalColor
    BodySystem.MUSCULAR -> SystemMuscularColor
    BodySystem.RESPIRATORY -> SystemRespiratoryColor
    BodySystem.NERVOUS -> SystemNervousColor
    BodySystem.DIGESTIVE -> SystemDigestiveColor
    BodySystem.URINARY -> SystemUrinaryColor
}
