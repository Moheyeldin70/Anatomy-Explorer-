package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firebase.configureAppCheck
import com.example.i18n.AppLocalization
import com.example.ui.AiTutorScreen
import com.example.ui.AtlasScreen
import com.example.ui.ExploreScreen
import com.example.ui.LabScreen
import com.example.ui.QuizScreen
import com.example.ui.SettingsSheet
import com.example.ui.theme.CorAtlasTheme
import com.example.viewmodel.AnatomyViewModel
import com.example.viewmodel.MainTab

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            val vm: AnatomyViewModel = viewModel()
            LaunchedEffect(Unit) {
                vm.trySilentSignIn(this@MainActivity)
            }
            CorAtlasApp(vm)
        }
    }
}

@Composable
fun CorAtlasApp(viewModel: AnatomyViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val resolvedLang = state.resolvedLanguage
    val strings = AppLocalization.forLanguage(resolvedLang)
    val layoutDir = if (resolvedLang.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    BackHandler(enabled = state.activeTab != MainTab.EXPLORE || state.selectedStructureId != null) {
        if (state.activeTab != MainTab.EXPLORE) {
            viewModel.selectTab(MainTab.EXPLORE)
        } else {
            viewModel.selectStructure(null)
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides layoutDir) {
        CorAtlasTheme(darkTheme = state.darkTheme) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 680.dp

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    bottomBar = {
                        if (!useRail) {
                            NavigationBar(
                                windowInsets = WindowInsets.navigationBars,
                                containerColor = MaterialTheme.colorScheme.surface
                            ) {
                                MainTab.entries.forEach { tab ->
                                    val selected = state.activeTab == tab
                                    val (label, filledIcon, outlinedIcon) = tabMeta(tab, strings)
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) filledIcon else outlinedIcon,
                                                contentDescription = label
                                            )
                                        },
                                        label = { Text(label) },
                                        modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useRail) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surface
                            ) {
                                MainTab.entries.forEach { tab ->
                                    val selected = state.activeTab == tab
                                    val (label, filledIcon, outlinedIcon) = tabMeta(tab, strings)
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) filledIcon else outlinedIcon,
                                                contentDescription = label
                                            )
                                        },
                                        label = { Text(label) },
                                        modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                                    )
                                }
                            }
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                        ) {
                            when (state.activeTab) {
                                MainTab.EXPLORE -> ExploreScreen(
                                    state = state,
                                    strings = strings,
                                    viewModel = viewModel
                                )
                                MainTab.ATLAS -> AtlasScreen(
                                    state = state,
                                    strings = strings,
                                    viewModel = viewModel
                                )
                                MainTab.LAB -> LabScreen(
                                    state = state,
                                    strings = strings,
                                    viewModel = viewModel
                                )
                                MainTab.LEARN -> QuizScreen(
                                    state = state,
                                    strings = strings,
                                    viewModel = viewModel
                                )
                                MainTab.AI_TUTOR -> AiTutorScreen(
                                    state = state,
                                    strings = strings,
                                    viewModel = viewModel
                                )
                            }
                        }
                    }
                }

                if (state.showSettingsSheet) {
                    SettingsSheet(
                        state = state,
                        strings = strings,
                        viewModel = viewModel,
                        onDismiss = { viewModel.openSettings(false) }
                    )
                }
            }
        }
    }
}

private fun tabMeta(tab: MainTab, strings: com.example.i18n.UiStrings) = when (tab) {
    MainTab.EXPLORE -> Triple(strings.tabExplore, Icons.Filled.ViewInAr, Icons.Outlined.ViewInAr)
    MainTab.ATLAS -> Triple(strings.tabAtlas, Icons.Filled.MenuBook, Icons.Outlined.MenuBook)
    MainTab.LAB -> Triple(strings.tabLab, Icons.Filled.Biotech, Icons.Outlined.Biotech)
    MainTab.LEARN -> Triple(strings.tabQuiz, Icons.Filled.School, Icons.Outlined.School)
    MainTab.AI_TUTOR -> Triple(strings.tabAiTutor, Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome)
}
