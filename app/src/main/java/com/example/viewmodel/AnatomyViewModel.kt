package com.example.viewmodel

import android.app.Activity
import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiAnatomyAssistant
import com.example.ai.AiComplexityLevel
import com.example.ai.AiQuickAction
import com.example.audio.AnatomySpeechHelper
import com.example.data.AnatomyCatalog
import com.example.data.AnatomicalTour
import com.example.data.GlbManifestNodeEntry
import com.example.data.PreferencesRepository
import com.example.data.assets.GlbPackSpec
import com.example.data.assets.ModelPackManager
import com.example.data.assets.ModelPackRegistry
import com.example.data.cloud.AuthRepository
import com.example.data.cloud.FirestoreRepository
import com.example.data.cloud.SignInResult
import com.example.data.local.BookmarkEntity
import com.example.data.local.CachedPackEntity
import com.example.data.local.CorAtlasDatabase
import com.example.data.local.CustomCollectionEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.QuizStatEntity
import com.example.data.local.RecentlyViewedEntity
import com.example.data.local.StudyNoteEntity
import com.example.model.AnatomyRegion
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.AppLanguage
import com.example.model.BodySystem
import com.example.model.CameraPreset
import com.example.model.CutPlaneAxis
import com.example.model.PhysiologySimType
import com.example.model.RenderQuality
import com.example.model.StructureCategory
import com.example.render3d.PickedMeshNode
import com.example.render3d.RenderConfigSnapshot
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

enum class MainTab {
    EXPLORE,
    ATLAS,
    LAB,
    LEARN,
    AI_TUTOR
}

enum class QuizMode(val id: String, val label: String) {
    MCQ("mcq", "Multiple Choice"),
    ADAPTIVE("adaptive", "Adaptive"),
    IDENTIFICATION_3D("identification_3d", "3D Identification"),
    TIMED("timed", "Timed Challenge"),
    REVISION("revision", "Revision Mode")
}

sealed interface AiChatUiState {
    data object Idle : AiChatUiState
    data object Loading : AiChatUiState
    data class Streaming(val partialText: String) : AiChatUiState
    data class Success(val answer: String) : AiChatUiState
    data class Error(val message: String) : AiChatUiState
}

data class AiChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val isUser: Boolean,
    val text: String,
    val structureTag: String? = null
)

data class QuizQuestionState(
    val target: AnatomyStructure,
    val options: List<AnatomyStructure>,
    val selectedOptionId: String? = null,
    val mode: QuizMode = QuizMode.MCQ
)

data class AnatomyUiState(
    val activeTab: MainTab = MainTab.EXPLORE,
    val language: AppLanguage = AppLanguage.DEVICE,
    val darkTheme: Boolean = true,
    val renderQuality: RenderQuality = RenderQuality.BALANCED,
    val sceneMode: AnatomySceneMode = AnatomySceneMode.HEART_3D,
    val visibleSystems: Set<BodySystem> = BodySystem.entries.toSet(),
    val systemOpacity: Map<BodySystem, Float> = emptyMap(),
    val dissectionDepth: Int = 0, // 0 = all layers visible, 7 = deepest viscera only
    val cutPlaneAxis: CutPlaneAxis = CutPlaneAxis.NONE,
    val cutPlaneOffset: Float = 0.0f,
    val selectedStructureId: String? = "heart_lv",
    val temporaryStructure: AnatomyStructure? = null,
    val pickedRawNode: PickedMeshNode? = null,
    val isolateSelected: Boolean = false,
    val xrayMode: Boolean = false,
    val cutawayValves: Boolean = false,
    val explodeAmount: Float = 0f,
    val showBloodFlow: Boolean = true,
    val heartbeatPlaying: Boolean = true,
    val bpm: Int = 72,
    val showLabels: Boolean = true,
    val cameraPreset: CameraPreset = CameraPreset.RESET,
    val cameraPresetNonce: Int = 0,
    val focusTarget: AnatomyStructure? = null,
    val showSettingsSheet: Boolean = false,
    val showSimulationsSheet: Boolean = false,
    val showCompareSheet: Boolean = false,
    val compareStructureBId: String? = "heart_rv",
    val activeSimulation: PhysiologySimType = PhysiologySimType.CARDIAC_CYCLE,
    val fullscreen3d: Boolean = false,
    val hiddenStructureIds: Set<String> = emptySet(),
    // Guided Anatomical Tour
    val activeTour: AnatomicalTour? = null,
    val activeTourStopIndex: Int = 0,
    // Atlas search & filters
    val searchQuery: String = "",
    val atlasCategoryFilter: StructureCategory? = null,
    val atlasSystemFilter: BodySystem? = null,
    val atlasRegionFilter: AnatomyRegion? = null,
    val manifestSearchResults: List<GlbManifestNodeEntry> = emptyList(),
    // Learning & Offline Persistence (Room)
    val bookmarks: List<BookmarkEntity> = emptyList(),
    val recentlyViewed: List<RecentlyViewedEntity> = emptyList(),
    val learningProgress: List<LearningProgressEntity> = emptyList(),
    val quizStats: List<QuizStatEntity> = emptyList(),
    val studyNotes: List<StudyNoteEntity> = emptyList(),
    val customCollections: List<CustomCollectionEntity> = emptyList(),
    val cachedPacks: List<CachedPackEntity> = emptyList(),
    val downloadingPackIds: Set<String> = emptySet(),
    val packError: String? = null,
    // Quiz state
    val quizMode: QuizMode = QuizMode.MCQ,
    val quizQuestion: QuizQuestionState? = null,
    val quizScore: Int = 0,
    val quizTotal: Int = 0,
    val quizStreak: Int = 0,
    val quizBestStreak: Int = 0,
    val timedSecondsLeft: Int = 60,
    val timedActive: Boolean = false,
    // Cloud Auth & Sync
    val currentUser: FirebaseUser? = null,
    val authStatusMessage: String? = null,
    val isSigningIn: Boolean = false,
    // AI Tutor 2.0
    val aiComplexity: AiComplexityLevel = AiComplexityLevel.INTERMEDIATE,
    val aiMessages: List<AiChatMessage> = emptyList(),
    val aiState: AiChatUiState = AiChatUiState.Idle
) {
    val resolvedLanguage: AppLanguage
        get() = language.resolve()

    val selectedStructure: AnatomyStructure?
        get() = AnatomyCatalog.findById(selectedStructureId)
            ?: temporaryStructure?.takeIf { it.id == selectedStructureId }

    val compareStructureB: AnatomyStructure?
        get() = AnatomyCatalog.findById(compareStructureBId)

    val bookmarkedIds: Set<String>
        get() = bookmarks.map { it.structureId }.toSet()

    val downloadedPackIds: Set<String>
        get() = cachedPacks.map { it.packId }.toSet()

    val dueForReviewCount: Int
        get() {
            val now = System.currentTimeMillis()
            return learningProgress.count { it.nextReviewAt in 1..now || it.masteryLevel < 50 }
        }

    fun noteFor(structureId: String): String =
        studyNotes.firstOrNull { it.structureId == structureId }?.content.orEmpty()

    fun toRenderSnapshot(): RenderConfigSnapshot = RenderConfigSnapshot(
        sceneMode = sceneMode,
        visibleSystems = visibleSystems,
        systemOpacity = systemOpacity,
        dissectionDepth = dissectionDepth,
        selectedId = selectedStructureId,
        isolateSelected = isolateSelected,
        xrayMode = xrayMode,
        cutawayValves = cutawayValves,
        explodeAmount = explodeAmount,
        cutPlaneAxis = cutPlaneAxis,
        cutPlaneOffset = cutPlaneOffset,
        showBloodFlow = showBloodFlow,
        heartbeatPlaying = heartbeatPlaying,
        bpm = bpm,
        darkTheme = darkTheme,
        showPins = showLabels,
        quality = renderQuality,
        hiddenStructureIds = hiddenStructureIds
    )
}

class AnatomyViewModel(application: Application) : AndroidViewModel(application) {
    private val appContext = application.applicationContext
    private val prefsRepo = PreferencesRepository(appContext)
    private val database = CorAtlasDatabase.getInstance(appContext)
    private val dao = database.anatomyDao()
    val packManager = ModelPackManager(appContext, dao)
    private val authRepo = AuthRepository(appContext)
    private val firestoreRepo = FirestoreRepository(appContext)
    private val aiAssistant = AiAnatomyAssistant()
    private val speechHelper = AnatomySpeechHelper(appContext)

    private val _uiState = MutableStateFlow(
        AnatomyUiState(quizQuestion = createQuizQuestion(excludeId = null, mode = QuizMode.MCQ))
    )
    val uiState: StateFlow<AnatomyUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var aiStreamJob: Job? = null
    private var cloudBookmarksJob: Job? = null

    init {
        viewModelScope.launch {
            runCatching {
                AnatomyCatalog.loadManifestIndex(appContext)
                updateManifestSearch(_uiState.value.searchQuery, _uiState.value.atlasSystemFilter)
            }.onFailure { Log.w("CorAtlasVM", "Manifest load failed", it) }
        }
        viewModelScope.launch {
            prefsRepo.preferencesFlow
                .catch { Log.w("CorAtlasVM", "Preferences flow error", it) }
                .collect { prefs ->
                    _uiState.update {
                        it.copy(
                            language = prefs.language,
                            darkTheme = prefs.darkTheme,
                            showLabels = prefs.showLabels,
                            renderQuality = prefs.renderQuality
                        )
                    }
                }
        }
        viewModelScope.launch {
            dao.observeBookmarks()
                .catch { Log.w("CorAtlasVM", "Bookmarks flow error", it) }
                .collect { list -> _uiState.update { it.copy(bookmarks = list) } }
        }
        viewModelScope.launch {
            dao.observeRecentlyViewed()
                .catch { Log.w("CorAtlasVM", "RecentlyViewed flow error", it) }
                .collect { list -> _uiState.update { it.copy(recentlyViewed = list) } }
        }
        viewModelScope.launch {
            dao.observeLearningProgress()
                .catch { Log.w("CorAtlasVM", "LearningProgress flow error", it) }
                .collect { list -> _uiState.update { it.copy(learningProgress = list) } }
        }
        viewModelScope.launch {
            dao.observeQuizStats()
                .catch { Log.w("CorAtlasVM", "QuizStats flow error", it) }
                .collect { list -> _uiState.update { it.copy(quizStats = list) } }
        }
        viewModelScope.launch {
            dao.observeCachedPacks()
                .catch { Log.w("CorAtlasVM", "CachedPacks flow error", it) }
                .collect { list -> _uiState.update { it.copy(cachedPacks = list) } }
        }
        viewModelScope.launch {
            dao.observeStudyNotes()
                .catch { Log.w("CorAtlasVM", "StudyNotes flow error", it) }
                .collect { list -> _uiState.update { it.copy(studyNotes = list) } }
        }
        viewModelScope.launch {
            dao.observeCustomCollections()
                .catch { Log.w("CorAtlasVM", "CustomCollections flow error", it) }
                .collect { list -> _uiState.update { it.copy(customCollections = list) } }
        }
        viewModelScope.launch {
            authRepo.authStateFlow
                .catch { Log.w("CorAtlasVM", "Auth flow error", it) }
                .collect { user ->
                    _uiState.update { it.copy(currentUser = user) }
                    cloudBookmarksJob?.cancel()
                    if (user != null) {
                        syncProfileAndListen(user)
                    }
                }
        }
    }

    private fun syncProfileAndListen(user: FirebaseUser) {
        val uid = user.uid
        viewModelScope.launch {
            runCatching {
                firestoreRepo.syncUserProfile(
                    uid = uid,
                    displayName = user.displayName,
                    email = user.email,
                    preferredLanguage = _uiState.value.resolvedLanguage.code
                )
            }
        }
        cloudBookmarksJob = viewModelScope.launch {
            runCatching {
                firestoreRepo.observeCloudBookmarks(uid).collect { remote ->
                    remote.forEach { dao.upsertBookmark(it) }
                }
            }
        }
    }

    fun trySilentSignIn(activity: Activity) {
        if (_uiState.value.currentUser != null) return
        viewModelScope.launch {
            authRepo.trySilentSignIn(activity)
        }
    }

    fun signInWithGoogle(activity: Activity) {
        if (_uiState.value.isSigningIn) return
        _uiState.update { it.copy(isSigningIn = true, authStatusMessage = null) }
        viewModelScope.launch {
            when (val res = authRepo.signInWithGoogle(activity)) {
                is SignInResult.Success -> _uiState.update {
                    it.copy(isSigningIn = false, authStatusMessage = "Synced as ${res.user.displayName ?: res.user.email}")
                }
                SignInResult.Cancelled -> _uiState.update {
                    it.copy(isSigningIn = false, authStatusMessage = null)
                }
                SignInResult.NoSavedCredentials -> _uiState.update {
                    it.copy(isSigningIn = false, authStatusMessage = "No Google account found on device")
                }
                is SignInResult.Error -> _uiState.update {
                    it.copy(isSigningIn = false, authStatusMessage = res.message)
                }
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            cloudBookmarksJob?.cancel()
            authRepo.signOut()
            _uiState.update { it.copy(currentUser = null, authStatusMessage = "Signed out — offline mode active") }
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
                AnatomySceneMode.FEMALE_PELVIS_3D -> "repro_female_tract"
            }
            state.copy(
                sceneMode = mode,
                selectedStructureId = defaultSelection,
                temporaryStructure = null,
                pickedRawNode = null,
                isolateSelected = false,
                explodeAmount = 0f,
                cutPlaneAxis = CutPlaneAxis.NONE,
                focusTarget = null,
                cameraPreset = CameraPreset.RESET,
                cameraPresetNonce = state.cameraPresetNonce + 1
            )
        }
    }

    fun selectStructure(id: String?) {
        _uiState.update { state ->
            if (id == null) {
                state.copy(selectedStructureId = null, temporaryStructure = null, pickedRawNode = null, isolateSelected = false)
            } else {
                state.copy(selectedStructureId = id)
            }
        }
        if (id != null) {
            recordRecentlyViewed(id)
        }
    }

    fun onPickedRawNode(picked: PickedMeshNode?) {
        if (picked == null) {
            _uiState.update { it.copy(pickedRawNode = null) }
            return
        }
        if (picked.matchedStructure != null) {
            _uiState.update {
                it.copy(
                    pickedRawNode = picked,
                    selectedStructureId = picked.matchedStructure.id,
                    temporaryStructure = null
                )
            }
            recordRecentlyViewed(picked.matchedStructure.id)
        } else {
            val tempEntry = GlbManifestNodeEntry(
                organId = picked.rawNodeName.replace(" ", "_").lowercase(),
                englishName = picked.rawNodeName.removePrefix("VH_F_").replace("_", " "),
                latinName = picked.rawNodeName.removePrefix("VH_F_").replace("_", " "),
                system = picked.system,
                packFile = "${picked.packId}.glb",
                nodeName = picked.rawNodeName,
                hierarchyPath = picked.system.id
            )
            val temp = AnatomyCatalog.toTemporaryStructure(tempEntry)
            _uiState.update {
                it.copy(
                    pickedRawNode = picked,
                    temporaryStructure = temp,
                    selectedStructureId = temp.id
                )
            }
        }
    }

    fun inspectStructureIn3d(structure: AnatomyStructure) {
        _uiState.update { state ->
            val updatedSystems = if (structure.sceneMode != AnatomySceneMode.HEART_3D) {
                state.visibleSystems + structure.system
            } else {
                state.visibleSystems
            }
            val needsValves = structure.id in setOf("heart_mitral", "heart_tricuspid", "heart_semilunar")
            val isTemp = AnatomyCatalog.findById(structure.id) == null
            state.copy(
                activeTab = MainTab.EXPLORE,
                sceneMode = structure.sceneMode,
                visibleSystems = updatedSystems,
                selectedStructureId = structure.id,
                temporaryStructure = if (isTemp) structure else null,
                cutawayValves = if (needsValves) true else state.cutawayValves,
                focusTarget = structure
            )
        }
        recordRecentlyViewed(structure.id)
    }

    fun inspectManifestEntryIn3d(entry: GlbManifestNodeEntry) {
        val matched = AnatomyCatalog.findBestMatchForGlbNode(entry.nodeName, entry.system)
        if (matched != null) {
            inspectStructureIn3d(matched)
        } else {
            inspectStructureIn3d(AnatomyCatalog.toTemporaryStructure(entry))
        }
    }

    private fun recordRecentlyViewed(structureId: String) {
        if (structureId.startsWith("glb_")) return
        viewModelScope.launch {
            dao.upsertRecentlyViewed(RecentlyViewedEntity(structureId, System.currentTimeMillis()))
        }
    }

    fun toggleBookmark(structureId: String) {
        val existing = _uiState.value.bookmarks.firstOrNull { it.structureId == structureId }
        val user = _uiState.value.currentUser
        viewModelScope.launch {
            if (existing != null) {
                dao.deleteBookmark(structureId)
                if (user != null) runCatching { firestoreRepo.deleteBookmark(user.uid, structureId) }
            } else {
                val item = BookmarkEntity(structureId = structureId, note = "", createdAt = System.currentTimeMillis())
                dao.upsertBookmark(item)
                if (user != null) runCatching { firestoreRepo.upsertBookmark(user.uid, item) }
            }
        }
    }

    fun recordLessonMastery(itemId: String, itemType: String, deltaMastery: Int) {
        val current = _uiState.value.learningProgress.firstOrNull { it.itemId == itemId }
        val nextMastery = ((current?.masteryLevel ?: 0) + deltaMastery).coerceIn(0, 100)
        val prevInterval = current?.intervalDays ?: 1
        val nextInterval = when {
            deltaMastery <= 0 -> 1
            nextMastery >= 85 -> (prevInterval * 2).coerceAtMost(30)
            nextMastery >= 60 -> (prevInterval + 2).coerceAtMost(14)
            else -> 1
        }
        val now = System.currentTimeMillis()
        val entry = LearningProgressEntity(
            itemId = itemId,
            itemType = itemType,
            masteryLevel = nextMastery,
            reviewCount = (current?.reviewCount ?: 0) + 1,
            lastReviewedAt = now,
            intervalDays = nextInterval,
            nextReviewAt = now + nextInterval * 86_400_000L
        )
        val user = _uiState.value.currentUser
        viewModelScope.launch {
            dao.upsertLearningProgress(entry)
            if (user != null) runCatching { firestoreRepo.upsertLearningProgress(user.uid, entry) }
        }
    }

    // ================= HIDDEN STRUCTURES, FULLSCREEN, COMPARE, TOURS, NOTES, TTS =================
    fun toggleHideStructure(structureId: String) {
        _uiState.update { state ->
            val next = if (structureId in state.hiddenStructureIds) {
                state.hiddenStructureIds - structureId
            } else {
                state.hiddenStructureIds + structureId
            }
            state.copy(hiddenStructureIds = next)
        }
    }

    fun unhideAllStructures() {
        _uiState.update { it.copy(hiddenStructureIds = emptySet()) }
    }

    fun toggleFullscreen3d() {
        _uiState.update { it.copy(fullscreen3d = !it.fullscreen3d) }
    }

    fun openCompare(open: Boolean) {
        _uiState.update { it.copy(showCompareSheet = open) }
    }

    fun setCompareStructureB(id: String?) {
        _uiState.update { it.copy(compareStructureBId = id) }
    }

    fun startTour(tour: AnatomicalTour) {
        val stop = tour.stops.firstOrNull() ?: return
        _uiState.update { it.copy(activeTour = tour, activeTourStopIndex = 0, dissectionDepth = stop.recommendedDissectionDepth) }
        AnatomyCatalog.findById(stop.structureId)?.let { inspectStructureIn3d(it) }
    }

    fun nextTourStop() {
        val tour = _uiState.value.activeTour ?: return
        val next = (_uiState.value.activeTourStopIndex + 1).coerceAtMost(tour.stops.lastIndex)
        val stop = tour.stops[next]
        _uiState.update { it.copy(activeTourStopIndex = next, dissectionDepth = stop.recommendedDissectionDepth) }
        AnatomyCatalog.findById(stop.structureId)?.let { inspectStructureIn3d(it) }
    }

    fun prevTourStop() {
        val tour = _uiState.value.activeTour ?: return
        val prev = (_uiState.value.activeTourStopIndex - 1).coerceAtLeast(0)
        val stop = tour.stops[prev]
        _uiState.update { it.copy(activeTourStopIndex = prev, dissectionDepth = stop.recommendedDissectionDepth) }
        AnatomyCatalog.findById(stop.structureId)?.let { inspectStructureIn3d(it) }
    }

    fun endTour() {
        _uiState.update { it.copy(activeTour = null, activeTourStopIndex = 0) }
    }

    fun saveStudyNote(structureId: String, content: String) {
        viewModelScope.launch {
            if (content.isBlank()) {
                dao.deleteStudyNote(structureId)
            } else {
                dao.upsertStudyNote(StudyNoteEntity(structureId, content.trim(), System.currentTimeMillis()))
            }
        }
    }

    fun exportAllNotesText(): String {
        val st = _uiState.value
        return buildString {
            appendLine("CorAtlas 3D — Study Notes")
            appendLine("=========================")
            st.studyNotes.forEach { note ->
                val name = AnatomyCatalog.findById(note.structureId)?.let {
                    "${it.name.english} (${it.name.latin})"
                } ?: note.structureId
                appendLine()
                appendLine("• $name")
                appendLine("  ${note.content}")
            }
        }
    }

    fun createCollection(name: String, description: String = "", firstStructureId: String? = null) {
        if (name.isBlank()) return
        val col = CustomCollectionEntity(
            id = "col_${System.currentTimeMillis()}",
            name = name.trim(),
            description = description.trim(),
            structureIdsCsv = firstStructureId.orEmpty(),
            createdAt = System.currentTimeMillis()
        )
        viewModelScope.launch { dao.upsertCollection(col) }
    }

    fun toggleInCollection(collectionId: String, structureId: String) {
        val col = _uiState.value.customCollections.firstOrNull { it.id == collectionId } ?: return
        val set = col.structureIds.toMutableSet()
        if (!set.add(structureId)) set.remove(structureId)
        viewModelScope.launch {
            dao.upsertCollection(col.copy(structureIdsCsv = set.joinToString(",")))
        }
    }

    fun deleteCollection(collectionId: String) {
        viewModelScope.launch { dao.deleteCollection(collectionId) }
    }

    fun speakStructure(structure: AnatomyStructure, useLocalized: Boolean = false) {
        if (useLocalized && _uiState.value.resolvedLanguage != AppLanguage.ENGLISH) {
            speechHelper.speak(structure.name.localName(_uiState.value.resolvedLanguage), _uiState.value.resolvedLanguage)
        } else {
            speechHelper.speakEnglishAndLatin(structure.name.english, structure.name.latin)
        }
    }

    fun setAiComplexity(level: AiComplexityLevel) {
        _uiState.update { it.copy(aiComplexity = level) }
    }

    fun askAiCompare(primary: AnatomyStructure, secondary: AnatomyStructure) {
        _uiState.update { it.copy(selectedStructureId = primary.id, compareStructureBId = secondary.id, showCompareSheet = false) }
        askAi(
            prompt = "Compare ${primary.name.english} and ${secondary.name.english} side by side.",
            quickAction = AiQuickAction.COMPARE_STRUCTURE,
            secondaryStructure = secondary
        )
    }

    override fun onCleared() {
        super.onCleared()
        speechHelper.shutdown()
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
        _uiState.update { it.copy(visibleSystems = BodySystem.entries.toSet(), systemOpacity = emptyMap(), dissectionDepth = 0) }
    }

    fun setSystemOpacity(system: BodySystem, alpha: Float) {
        _uiState.update { state ->
            val map = state.systemOpacity.toMutableMap()
            map[system] = alpha.coerceIn(0.1f, 1f)
            state.copy(systemOpacity = map)
        }
    }

    fun setDissectionDepth(depth: Int) {
        _uiState.update { it.copy(dissectionDepth = depth.coerceIn(0, 7)) }
    }

    fun setCutPlane(axis: CutPlaneAxis, offset: Float = _uiState.value.cutPlaneOffset) {
        _uiState.update { it.copy(cutPlaneAxis = axis, cutPlaneOffset = offset.coerceIn(-1f, 1f)) }
    }

    fun applyCameraPreset(preset: CameraPreset) {
        _uiState.update {
            it.copy(
                cameraPreset = preset,
                cameraPresetNonce = it.cameraPresetNonce + 1,
                focusTarget = null,
                isolateSelected = if (preset == CameraPreset.RESET) false else it.isolateSelected
            )
        }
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

    fun resetCamera() = applyCameraPreset(CameraPreset.RESET)

    fun openSettings(open: Boolean) {
        _uiState.update { it.copy(showSettingsSheet = open) }
    }

    fun openSimulations(open: Boolean, type: PhysiologySimType? = null) {
        _uiState.update {
            it.copy(
                showSimulationsSheet = open,
                activeSimulation = type ?: it.activeSimulation
            )
        }
    }

    fun setActiveSimulation(type: PhysiologySimType) {
        _uiState.update { it.copy(activeSimulation = type) }
    }

    fun setLanguage(language: AppLanguage) {
        _uiState.update { it.copy(language = language) }
        viewModelScope.launch { prefsRepo.setLanguage(language) }
    }

    fun setDarkTheme(isDark: Boolean) {
        _uiState.update { it.copy(darkTheme = isDark) }
        viewModelScope.launch { prefsRepo.setDarkTheme(isDark) }
    }

    fun setRenderQuality(quality: RenderQuality) {
        _uiState.update { it.copy(renderQuality = quality) }
        viewModelScope.launch { prefsRepo.setRenderQuality(quality) }
    }

    fun downloadPack(pack: GlbPackSpec) {
        if (pack.id in _uiState.value.downloadingPackIds) return
        _uiState.update { it.copy(downloadingPackIds = it.downloadingPackIds + pack.id, packError = null) }
        viewModelScope.launch {
            val res = packManager.downloadPack(pack)
            _uiState.update { state ->
                state.copy(
                    downloadingPackIds = state.downloadingPackIds - pack.id,
                    packError = res.exceptionOrNull()?.message
                )
            }
        }
    }

    fun deletePack(pack: GlbPackSpec) {
        viewModelScope.launch {
            packManager.deletePack(pack)
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        updateManifestSearch(query, _uiState.value.atlasSystemFilter)
    }

    private fun updateManifestSearch(query: String, sys: BodySystem?) {
        val q = query.trim().lowercase()
        val results = if (q.length >= 3) {
            AnatomyCatalog.glbManifestIndex.asSequence()
                .filter { (sys == null || it.system == sys) }
                .filter {
                    it.englishName.lowercase().contains(q) ||
                        it.latinName.lowercase().contains(q) ||
                        it.hierarchyPath.lowercase().contains(q)
                }
                .take(40)
                .toList()
        } else emptyList()
        _uiState.update { it.copy(manifestSearchResults = results) }
    }

    fun setAtlasCategoryFilter(category: StructureCategory?) {
        _uiState.update { it.copy(atlasCategoryFilter = category) }
    }

    fun setAtlasSystemFilter(system: BodySystem?) {
        _uiState.update { it.copy(atlasSystemFilter = system) }
        updateManifestSearch(_uiState.value.searchQuery, system)
    }

    fun setAtlasRegionFilter(region: AnatomyRegion?) {
        _uiState.update { it.copy(atlasRegionFilter = region) }
    }

    // ================= QUIZ & LEARNING =================
    fun setQuizMode(mode: QuizMode) {
        timerJob?.cancel()
        val isTimed = mode == QuizMode.TIMED
        _uiState.update {
            it.copy(
                quizMode = mode,
                quizScore = 0,
                quizTotal = 0,
                quizStreak = 0,
                quizBestStreak = 0,
                timedSecondsLeft = 60,
                timedActive = isTimed,
                quizQuestion = createQuizQuestion(excludeId = null, mode = mode)
            )
        }
        if (isTimed) {
            timerJob = viewModelScope.launch {
                while (_uiState.value.timedSecondsLeft > 0 && _uiState.value.timedActive) {
                    delay(1000L)
                    _uiState.update { st ->
                        val next = (st.timedSecondsLeft - 1).coerceAtLeast(0)
                        st.copy(timedSecondsLeft = next, timedActive = next > 0)
                    }
                }
                saveCurrentQuizSession()
            }
        }
    }

    fun answerQuiz(optionId: String) {
        val currentState = _uiState.value
        val current = currentState.quizQuestion ?: return
        if (current.selectedOptionId != null) return
        val isCorrect = optionId == current.target.id
        val nextStreak = if (isCorrect) currentState.quizStreak + 1 else 0
        val nextBest = maxOf(currentState.quizBestStreak, nextStreak)
        val nextScore = if (isCorrect) currentState.quizScore + 1 else currentState.quizScore
        val nextTotal = currentState.quizTotal + 1

        _uiState.update { state ->
            state.copy(
                quizQuestion = current.copy(selectedOptionId = optionId),
                quizScore = nextScore,
                quizTotal = nextTotal,
                quizStreak = nextStreak,
                quizBestStreak = nextBest
            )
        }
        recordLessonMastery(current.target.id, "structure", if (isCorrect) 15 else -5)
        if (nextTotal > 0 && nextTotal % 5 == 0) {
            saveCurrentQuizSession()
        }
    }

    fun nextQuizQuestion() {
        _uiState.update { state ->
            state.copy(
                quizQuestion = createQuizQuestion(excludeId = state.quizQuestion?.target?.id, mode = state.quizMode)
            )
        }
    }

    private fun saveCurrentQuizSession() {
        val st = _uiState.value
        if (st.quizTotal <= 0) return
        val stat = QuizStatEntity(
            sessionId = "quiz_${System.currentTimeMillis()}",
            mode = st.quizMode.id,
            score = st.quizScore,
            total = st.quizTotal,
            bestStreak = st.quizBestStreak,
            completedAt = System.currentTimeMillis()
        )
        val user = st.currentUser
        viewModelScope.launch {
            dao.insertQuizStat(stat)
            if (user != null) runCatching { firestoreRepo.saveQuizSession(user.uid, stat) }
        }
    }

    private fun createQuizQuestion(excludeId: String?, mode: QuizMode): QuizQuestionState {
        val pool = when (mode) {
            QuizMode.REVISION -> {
                val bookmarked = _uiState.value.bookmarkedIds
                AnatomyCatalog.allStructures.filter { it.id in bookmarked }.ifEmpty { AnatomyCatalog.allStructures }
            }
            QuizMode.ADAPTIVE -> {
                val masteryMap = _uiState.value.learningProgress.associateBy { it.itemId }
                val weak = AnatomyCatalog.allStructures.filter { st ->
                    val prog = masteryMap[st.id]
                    prog == null || prog.masteryLevel < 70 || (prog.nextReviewAt in 1..System.currentTimeMillis())
                }
                weak.ifEmpty { AnatomyCatalog.allStructures }
            }
            else -> AnatomyCatalog.allStructures
        }
        val candidates = pool.filter { it.id != excludeId }.ifEmpty { pool }
        val target = candidates.random()
        val sameCategory = AnatomyCatalog.allStructures.filter { it.id != target.id && it.category == target.category }
        val distractors = (sameCategory.shuffled() + AnatomyCatalog.allStructures.filter { it.id != target.id }.shuffled())
            .distinctBy { it.id }
            .take(3)
        return QuizQuestionState(
            target = target,
            options = (distractors + target).shuffled(),
            mode = mode
        )
    }

    // ================= GEMINI AI ANATOMY ASSISTANT 2.0 =================
    fun askAi(
        prompt: String,
        quickAction: AiQuickAction? = null,
        secondaryStructure: AnatomyStructure? = null
    ) {
        val activeStructure = _uiState.value.selectedStructure
        val lang = _uiState.value.resolvedLanguage
        val complexity = _uiState.value.aiComplexity
        val displayPrompt = when {
            prompt.isNotBlank() -> prompt.trim()
            quickAction != null -> quickAction.label
            else -> return
        }

        val userMsg = AiChatMessage(
            isUser = true,
            text = displayPrompt,
            structureTag = activeStructure?.name?.english
        )
        _uiState.update {
            it.copy(
                activeTab = MainTab.AI_TUTOR,
                aiMessages = it.aiMessages + userMsg,
                aiState = AiChatUiState.Loading
            )
        }

        aiStreamJob?.cancel()
        aiStreamJob = viewModelScope.launch {
            val acc = StringBuilder()
            try {
                aiAssistant.streamAnatomyAnswer(
                    prompt = prompt,
                    selectedStructure = activeStructure,
                    secondaryStructure = secondaryStructure,
                    language = lang,
                    complexity = complexity,
                    quickAction = quickAction
                ).collect { chunk ->
                    acc.append(chunk)
                    _uiState.update {
                        it.copy(aiState = AiChatUiState.Streaming(acc.toString()))
                    }
                }
                val finalAnswer = acc.toString().ifBlank { "No response returned. Please retry." }
                val botMsg = AiChatMessage(
                    isUser = false,
                    text = finalAnswer,
                    structureTag = activeStructure?.name?.latin
                )
                _uiState.update {
                    it.copy(
                        aiMessages = it.aiMessages + botMsg,
                        aiState = AiChatUiState.Success(finalAnswer)
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(aiState = AiChatUiState.Error(e.message ?: "Failed to reach AI Anatomy Tutor."))
                }
            }
        }
    }

    fun clearAiChat() {
        aiStreamJob?.cancel()
        _uiState.update { it.copy(aiMessages = emptyList(), aiState = AiChatUiState.Idle) }
    }
}
