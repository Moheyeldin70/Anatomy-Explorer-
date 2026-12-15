package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AnatomyCatalog
import com.example.data.PreferencesRepository
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.AppLanguage
import com.example.model.BodySystem
import com.example.model.StructureCategory
import com.example.render3d.RenderConfigSnapshot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab {
    EXPLORE,
    ATLAS,
    QUIZ
}

data class QuizQuestionState(
    val target: AnatomyStructure,
    val options: List<AnatomyStructure>,
    val selectedOptionId: String? = null
)

data class AnatomyUiState(
    val activeTab: MainTab = MainTab.EXPLORE,
    val language: AppLanguage = AppLanguage.DEVICE,
    val darkTheme: Boolean = true,
    val sceneMode: AnatomySceneMode = AnatomySceneMode.HEART_3D,
    val visibleSystems: Set<BodySystem> = BodySystem.entries.toSet(),
    val selectedStructureId: String? = "heart_lv",
    val isolateSelected: Boolean = false,
    val xrayMode: Boolean = false,
    val cutawayValves: Boolean = false,
    val explodeAmount: Float = 0f,
    val showBloodFlow: Boolean = true,
    val heartbeatPlaying: Boolean = true,
    val bpm: Int = 72,
    val showLabels: Boolean = true,
    val cameraResetNonce: Int = 0,
    val focusTarget: AnatomyStructure? = null,
    val showSettingsSheet: Boolean = false,
    // Atlas search & filters
    val searchQuery: String = "",
    val atlasCategoryFilter: StructureCategory? = null,
    val atlasSystemFilter: BodySystem? = null,
    // Quiz state
    val quizQuestion: QuizQuestionState? = null,
    val quizScore: Int = 0,
    val quizTotal: Int = 0,
    val quizStreak: Int = 0
) {
    val resolvedLanguage: AppLanguage
        get() = language.resolve()

    val selectedStructure: AnatomyStructure?
        get() = AnatomyCatalog.findById(selectedStructureId)

    fun toRenderSnapshot(): RenderConfigSnapshot = RenderConfigSnapshot(
        sceneMode = sceneMode,
        visibleSystems = visibleSystems,
        selectedId = selectedStructureId,
        isolateSelected = isolateSelected,
        xrayMode = xrayMode,
        cutawayValves = cutawayValves,
        explodeAmount = explodeAmount,
        showBloodFlow = showBloodFlow,
        heartbeatPlaying = heartbeatPlaying,
        bpm = bpm,
        darkTheme = darkTheme,
        showPins = showLabels
    )
}

class AnatomyViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsRepo = PreferencesRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(
        AnatomyUiState(quizQuestion = createQuizQuestion(excludeId = null))
    )
    val uiState: StateFlow<AnatomyUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepo.preferencesFlow.collect { prefs ->
                _uiState.update {
                    it.copy(
                        language = prefs.language,
                        darkTheme = prefs.darkTheme,
                        showLabels = prefs.showLabels
                    )
                }
            }
        }
    }

    fun selectTab(tab: MainTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun setSceneMode(mode: AnatomySceneMode) {
        _uiState.update { state ->
            val defaultSelection = when (mode) {
                AnatomySceneMode.HEART_3D -> "heart_lv"
                AnatomySceneMode.BODY_3D -> "org_heart"
            }
            state.copy(
                sceneMode = mode,
                selectedStructureId = defaultSelection,
                isolateSelected = false,
                explodeAmount = 0f,
                focusTarget = null,
                cameraResetNonce = state.cameraResetNonce + 1
            )
        }
    }

    fun selectStructure(id: String?) {
        _uiState.update { state ->
            if (id == null) {
                state.copy(selectedStructureId = null, isolateSelected = false)
            } else {
                state.copy(selectedStructureId = id)
            }
        }
    }

    fun inspectStructureIn3d(structure: AnatomyStructure) {
        _uiState.update { state ->
            val updatedSystems = if (structure.sceneMode == AnatomySceneMode.BODY_3D) {
                state.visibleSystems + structure.system
            } else {
                state.visibleSystems
            }
            val needsValves = structure.id in setOf("heart_mitral", "heart_tricuspid", "heart_semilunar")
            state.copy(
                activeTab = MainTab.EXPLORE,
                sceneMode = structure.sceneMode,
                visibleSystems = updatedSystems,
                selectedStructureId = structure.id,
                cutawayValves = if (needsValves) true else state.cutawayValves,
                focusTarget = structure
            )
        }
    }

    fun toggleSystem(system: BodySystem) {
        _uiState.update { state ->
            val next = if (system in state.visibleSystems) {
                if (state.visibleSystems.size > 1) state.visibleSystems - system else state.visibleSystems
            } else {
                state.visibleSystems + system
            }
            state.copy(visibleSystems = next)
        }
    }

    fun showAllSystems() {
        _uiState.update { it.copy(visibleSystems = BodySystem.entries.toSet()) }
    }

    fun toggleIsolate() {
        _uiState.update { it.copy(isolateSelected = !it.isolateSelected) }
    }

    fun toggleXray() {
        _uiState.update { it.copy(xrayMode = !it.xrayMode) }
    }

    fun toggleCutawayValves() {
        _uiState.update { it.copy(cutawayValves = !it.cutawayValves) }
    }

    fun toggleBloodFlow() {
        _uiState.update { it.copy(showBloodFlow = !it.showBloodFlow) }
    }

    fun toggleHeartbeat() {
        _uiState.update { it.copy(heartbeatPlaying = !it.heartbeatPlaying) }
    }

    fun setBpm(bpm: Int) {
        _uiState.update { it.copy(bpm = bpm.coerceIn(40, 180)) }
    }

    fun setExplodeAmount(amount: Float) {
        _uiState.update { it.copy(explodeAmount = amount.coerceIn(0f, 1f)) }
    }

    fun toggleLabels() {
        val next = !_uiState.value.showLabels
        _uiState.update { it.copy(showLabels = next) }
        viewModelScope.launch { prefsRepo.setShowLabels(next) }
    }

    fun resetCamera() {
        _uiState.update {
            it.copy(
                cameraResetNonce = it.cameraResetNonce + 1,
                focusTarget = null,
                isolateSelected = false
            )
        }
    }

    fun openSettings(open: Boolean) {
        _uiState.update { it.copy(showSettingsSheet = open) }
    }

    fun setLanguage(language: AppLanguage) {
        _uiState.update { it.copy(language = language) }
        viewModelScope.launch { prefsRepo.setLanguage(language) }
    }

    fun setDarkTheme(isDark: Boolean) {
        _uiState.update { it.copy(darkTheme = isDark) }
        viewModelScope.launch { prefsRepo.setDarkTheme(isDark) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setAtlasCategoryFilter(category: StructureCategory?) {
        _uiState.update { it.copy(atlasCategoryFilter = category) }
    }

    fun setAtlasSystemFilter(system: BodySystem?) {
        _uiState.update { it.copy(atlasSystemFilter = system) }
    }

    fun answerQuiz(optionId: String) {
        _uiState.update { state ->
            val current = state.quizQuestion ?: return@update state
            if (current.selectedOptionId != null) return@update state
            val isCorrect = optionId == current.target.id
            state.copy(
                quizQuestion = current.copy(selectedOptionId = optionId),
                quizScore = if (isCorrect) state.quizScore + 1 else state.quizScore,
                quizTotal = state.quizTotal + 1,
                quizStreak = if (isCorrect) state.quizStreak + 1 else 0
            )
        }
    }

    fun nextQuizQuestion() {
        _uiState.update { state ->
            state.copy(
                quizQuestion = createQuizQuestion(excludeId = state.quizQuestion?.target?.id)
            )
        }
    }

    private fun createQuizQuestion(excludeId: String?): QuizQuestionState {
        val pool = AnatomyCatalog.allStructures
        val candidates = pool.filter { it.id != excludeId }
        val target = candidates.random()
        val sameCategory = pool.filter { it.id != target.id && it.category == target.category }
        val distractors = (sameCategory.shuffled() + pool.filter { it.id != target.id }.shuffled())
            .distinctBy { it.id }
            .take(3)
        val options = (distractors + target).shuffled()
        return QuizQuestionState(target = target, options = options)
    }
}
