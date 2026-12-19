package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.i18n.UiStrings
import com.example.model.AnatomyStructure
import com.example.model.AppLanguage
import com.example.model.ModelFidelityTier

@Composable
fun StructureInspectorCard(
    structure: AnatomyStructure,
    strings: UiStrings,
    resolvedLanguage: AppLanguage,
    isIsolated: Boolean,
    isBookmarked: Boolean,
    savedNote: String = "",
    onToggleIsolate: () -> Unit,
    onToggleBookmark: () -> Unit,
    onSpeak: () -> Unit = {},
    onHide: () -> Unit = {},
    onCompare: () -> Unit = {},
    onSaveNote: (String) -> Unit = {},
    onAskAi: () -> Unit,
    onFocusCamera: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember(structure.id) { mutableStateOf(false) }
    var showNoteEditor by remember(structure.id) { mutableStateOf(false) }
    var noteDraft by remember(structure.id, savedNote) { mutableStateOf(savedNote) }

    ElevatedCard(
        modifier = modifier
            .widthIn(max = 620.dp)
            .heightIn(max = 360.dp)
            .fillMaxWidth()
            .testTag("structure_inspector_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(14.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Top bar: category pill + fidelity badge + actions
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(structure.accentHex))
                )
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${strings.systemName(structure.system)} • ${strings.categoryName(structure.category)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                FidelityBadge(structure.fidelityTier)
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = onSpeak,
                    modifier = Modifier.testTag("inspector_speak_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.VolumeUp,
                        contentDescription = "Pronounce name",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("inspector_bookmark_button")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) strings.bookmarkedLabel else strings.bookmarkLabel,
                        tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = { expanded = !expanded },
                    modifier = Modifier.testTag("inspector_expand_button")
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandMore else Icons.Default.ExpandLess,
                        contentDescription = "Toggle details"
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("inspector_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close inspector"
                    )
                }
            }

            // Primary Nomenclature: English + Latin (always LTR)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = structure.name.english,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = structure.name.latin,
                        style = MaterialTheme.typography.titleSmall.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            if (resolvedLanguage != AppLanguage.ENGLISH) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "${strings.localizedNameLabel}: ",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = structure.name.localName(resolvedLanguage),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = structure.summary.get(resolvedLanguage),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier.padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    DetailBlock(strings.functionLabel, structure.functionNote.get(resolvedLanguage))

                    if (structure.location.isNotBlank()) {
                        DetailBlock("Anatomical Location", structure.location)
                    }
                    if (structure.relationships.isNotBlank()) {
                        DetailBlock("Anatomical Relationships", structure.relationships)
                    }
                    if (structure.internalStructures.isNotBlank()) {
                        DetailBlock("Internal Structures", structure.internalStructures)
                    }
                    if (structure.bloodSupply.isNotBlank()) {
                        DetailBlock("Blood Supply", structure.bloodSupply)
                    }
                    if (structure.nerveSupply.isNotBlank()) {
                        DetailBlock("Innervation / Nerve Supply", structure.nerveSupply)
                    }
                    if (structure.variations.isNotBlank()) {
                        DetailBlock("Anatomical Variations", structure.variations)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = structure.clinicalFact,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text("AR: ${structure.name.arabic}", style = MaterialTheme.typography.bodySmall)
                                Text(
                                    "JA: ${structure.name.japanese}  •  ZH: ${structure.name.chinese}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    "ES: ${structure.name.spanish}  •  FR: ${structure.name.french}  •  DE: ${structure.name.german}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = showNoteEditor) {
                Column(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    OutlinedTextField(
                        value = noteDraft,
                        onValueChange = { noteDraft = it },
                        label = { Text("Personal study note (offline)") },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("inspector_note_input")
                    )
                    FilledTonalButton(
                        onClick = {
                            onSaveNote(noteDraft)
                            showNoteEditor = false
                        },
                        modifier = Modifier.align(Alignment.End).testTag("inspector_note_save_button")
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Save Note")
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FilledTonalButton(
                    onClick = onToggleIsolate,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("isolate_button")
                ) {
                    Icon(
                        imageVector = if (isIsolated) Icons.Default.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isIsolated) strings.showAll else strings.isolateStructure, maxLines = 1)
                }

                AssistChip(
                    onClick = onAskAi,
                    label = { Text(strings.askAiLabel, maxLines = 1) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.testTag("inspector_ask_ai_button")
                )

                AssistChip(
                    onClick = onFocusCamera,
                    label = { Text("3D", maxLines = 1) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.CenterFocusStrong,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.testTag("focus_camera_button")
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp)
            ) {
                AssistChip(
                    onClick = onCompare,
                    label = { Text("Compare", maxLines = 1) },
                    leadingIcon = { Icon(Icons.Default.CompareArrows, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("inspector_compare_button")
                )
                AssistChip(
                    onClick = { showNoteEditor = !showNoteEditor },
                    label = { Text(if (savedNote.isNotBlank()) "Note ✓" else "Note", maxLines = 1) },
                    leadingIcon = { Icon(Icons.Default.NoteAlt, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("inspector_note_toggle_button")
                )
                AssistChip(
                    onClick = onHide,
                    label = { Text("Hide", maxLines = 1) },
                    leadingIcon = { Icon(Icons.Outlined.VisibilityOff, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("inspector_hide_button")
                )
            }
        }
    }
}

@Composable
private fun FidelityBadge(tier: ModelFidelityTier) {
    val (label, tint) = when (tier) {
        ModelFidelityTier.REAL_GLB_ASSET -> "GLB" to Color(0xFF10B981)
        ModelFidelityTier.CARDIAC_DYNAMIC_3D -> "Dynamic" to Color(0xFFF43F5E)
        ModelFidelityTier.EDUCATIONAL_PROCEDURAL -> "Guide" to Color(0xFFF59E0B)
    }
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = tint.copy(alpha = 0.16f)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = tint,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun DetailBlock(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
