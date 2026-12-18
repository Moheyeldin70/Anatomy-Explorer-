package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AnatomyCatalog
import com.example.data.GlbManifestNodeEntry
import com.example.i18n.UiStrings
import com.example.model.AnatomyRegion
import com.example.model.AnatomyStructure
import com.example.model.AppLanguage
import com.example.model.BodySystem
import com.example.model.ModelFidelityTier
import com.example.viewmodel.AnatomyUiState
import com.example.viewmodel.AnatomyViewModel

private enum class AtlasQuickTab { ALL, SAVED, RECENT }

@Composable
fun AtlasScreen(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel
) {
    val resolvedLang = state.resolvedLanguage
    var quickTab by remember { mutableStateOf(AtlasQuickTab.ALL) }

    val filteredStructures = remember(
        state.searchQuery,
        state.atlasSystemFilter,
        state.atlasRegionFilter,
        quickTab,
        state.bookmarks,
        state.recentlyViewed
    ) {
        val baseList = when (quickTab) {
            AtlasQuickTab.ALL -> AnatomyCatalog.allStructures
            AtlasQuickTab.SAVED -> {
                val ids = state.bookmarkedIds
                AnatomyCatalog.allStructures.filter { it.id in ids }
            }
            AtlasQuickTab.RECENT -> {
                val ordered = state.recentlyViewed.mapNotNull { rv ->
                    AnatomyCatalog.findById(rv.structureId)
                }
                ordered
            }
        }
        baseList.filter { item ->
            (state.atlasSystemFilter == null || item.system == state.atlasSystemFilter) &&
                (state.atlasRegionFilter == null || item.region == state.atlasRegionFilter) &&
                item.matchesFullSearch(state.searchQuery)
        }
    }

    val manifestResults = if (quickTab == AtlasQuickTab.ALL) state.manifestSearchResults else emptyList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.tabAtlas,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "${filteredStructures.size} ${strings.structuresCountSuffix} • ${AnatomyCatalog.glbManifestIndex.size} GLB nodes indexed",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = { viewModel.openSettings(true) },
                modifier = Modifier.testTag("atlas_settings_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Settings,
                    contentDescription = strings.settingsTitle,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Search input
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = { viewModel.setSearchQuery(it) },
            placeholder = {
                Text(
                    text = strings.searchHint,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            leadingIcon = {
                Icon(Icons.Filled.Search, contentDescription = null)
            },
            trailingIcon = {
                if (state.searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = { viewModel.setSearchQuery("") },
                        modifier = Modifier.testTag("atlas_clear_search_button")
                    ) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("atlas_search_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Quick Tabs: All / Saved / Recent
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = quickTab == AtlasQuickTab.ALL,
                    onClick = { quickTab = AtlasQuickTab.ALL },
                    label = { Text("${strings.allCategories} (${AnatomyCatalog.allStructures.size})") },
                    modifier = Modifier.testTag("atlas_tab_all")
                )
            }
            item {
                FilterChip(
                    selected = quickTab == AtlasQuickTab.SAVED,
                    onClick = { quickTab = AtlasQuickTab.SAVED },
                    leadingIcon = {
                        Icon(Icons.Filled.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    label = { Text("${strings.bookmarkedLabel} (${state.bookmarks.size})") },
                    modifier = Modifier.testTag("atlas_tab_saved")
                )
            }
            item {
                FilterChip(
                    selected = quickTab == AtlasQuickTab.RECENT,
                    onClick = { quickTab = AtlasQuickTab.RECENT },
                    leadingIcon = {
                        Icon(Icons.Filled.History, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    label = { Text("Recent (${state.recentlyViewed.size})") },
                    modifier = Modifier.testTag("atlas_tab_recent")
                )
            }
        }

        // 12-System Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = state.atlasSystemFilter == null,
                    onClick = { viewModel.setAtlasSystemFilter(null) },
                    label = { Text(strings.allCategories) },
                    modifier = Modifier.testTag("atlas_sys_all")
                )
            }
            items(BodySystem.entries) { sys ->
                val selected = state.atlasSystemFilter == sys
                FilterChip(
                    selected = selected,
                    onClick = { viewModel.setAtlasSystemFilter(if (selected) null else sys) },
                    label = { Text(strings.systemName(sys)) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    modifier = Modifier.testTag("atlas_sys_${sys.id}")
                )
            }
        }

        // Region Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = state.atlasRegionFilter == null,
                    onClick = { viewModel.setAtlasRegionFilter(null) },
                    label = { Text("All Regions") },
                    modifier = Modifier.testTag("atlas_region_all")
                )
            }
            items(AnatomyRegion.entries) { reg ->
                val selected = state.atlasRegionFilter == reg
                FilterChip(
                    selected = selected,
                    onClick = { viewModel.setAtlasRegionFilter(if (selected) null else reg) },
                    label = { Text(formatRegionLabel(reg)) },
                    modifier = Modifier.testTag("atlas_region_${reg.id}")
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        if (filteredStructures.isEmpty() && manifestResults.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = strings.noResultsTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.noResultsSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredStructures, key = { it.id }) { item ->
                    AtlasStructureCard(
                        structure = item,
                        resolvedLang = resolvedLang,
                        strings = strings,
                        isBookmarked = item.id in state.bookmarkedIds,
                        onToggleBookmark = { viewModel.toggleBookmark(item.id) },
                        onInspect = { viewModel.inspectStructureIn3d(item) }
                    )
                }

                if (manifestResults.isNotEmpty()) {
                    item(key = "glb_manifest_header") {
                        Text(
                            text = "Extended 3D GLB Mesh Index (${manifestResults.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                        )
                    }
                    items(
                        items = manifestResults,
                        key = { "glb_${it.packFile}_${it.nodeName}" }
                    ) { entry ->
                        GlbManifestCard(
                            entry = entry,
                            strings = strings,
                            onInspect = { viewModel.inspectManifestEntryIn3d(entry) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AtlasStructureCard(
    structure: AnatomyStructure,
    resolvedLang: AppLanguage,
    strings: UiStrings,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onInspect: () -> Unit
) {
    val accent = Color(structure.accentHex)
    val badgeLabel = when (structure.fidelityTier) {
        ModelFidelityTier.REAL_GLB_ASSET -> "GLB"
        ModelFidelityTier.CARDIAC_DYNAMIC_3D -> "Dynamic"
        ModelFidelityTier.EDUCATIONAL_PROCEDURAL -> "Guide"
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onInspect)
            .testTag("atlas_item_${structure.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(accent)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = structure.name.english,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = badgeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Text(
                    text = structure.name.latin,
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (resolvedLang != AppLanguage.ENGLISH) {
                    Text(
                        text = structure.name.localName(resolvedLang),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${strings.systemName(structure.system)} • ${formatRegionLabel(structure.region)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("atlas_bookmark_${structure.id}")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                    contentDescription = if (isBookmarked) strings.bookmarkedLabel else strings.bookmarkLabel,
                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = strings.focusIn3d,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun GlbManifestCard(
    entry: GlbManifestNodeEntry,
    strings: UiStrings,
    onInspect: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onInspect)
            .testTag("atlas_glb_${entry.organId}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ViewInAr,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = entry.englishName,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${entry.latinName} • ${strings.systemName(entry.system)}",
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Pack: ${entry.packFile}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = strings.focusIn3d,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

private fun formatRegionLabel(region: AnatomyRegion): String = when (region) {
    AnatomyRegion.HEAD_NECK -> "Head & Neck"
    AnatomyRegion.THORAX -> "Thorax"
    AnatomyRegion.ABDOMEN -> "Abdomen"
    AnatomyRegion.PELVIS_PERINEUM -> "Pelvis"
    AnatomyRegion.UPPER_LIMB -> "Upper Limb"
    AnatomyRegion.LOWER_LIMB -> "Lower Limb"
    AnatomyRegion.SYSTEMIC -> "Systemic"
}
