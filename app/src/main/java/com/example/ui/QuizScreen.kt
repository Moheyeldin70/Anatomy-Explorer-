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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.AnatomyCatalog
import com.example.data.AnatomyLesson
import com.example.data.LearningCurriculum
import com.example.data.LessonDifficulty
import com.example.data.cloud.findActivity
import com.example.i18n.UiStrings
import com.example.model.AppLanguage
import com.example.viewmodel.AnatomyUiState
import com.example.viewmodel.AnatomyViewModel
import com.example.viewmodel.QuizMode

private enum class LearnSubTab(val label: String) {
    LESSONS("Lessons"),
    FLASHCARDS("Flashcards"),
    QUIZ("Quiz"),
    STATS("Stats & Sync")
}

@Composable
fun QuizScreen(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel
) {
    var activeSubTab by remember { mutableStateOf(LearnSubTab.LESSONS) }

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
                    text = strings.quizTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = strings.quizSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = { viewModel.openSettings(true) },
                modifier = Modifier.testTag("learn_settings_button")
            ) {
                Icon(Icons.Filled.Settings, contentDescription = strings.settingsTitle)
            }
        }

        // Sub-tab selector
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(LearnSubTab.entries) { tab ->
                FilterChip(
                    selected = activeSubTab == tab,
                    onClick = { activeSubTab = tab },
                    label = { Text(tab.label) },
                    modifier = Modifier.testTag("learn_subtab_${tab.name.lowercase()}")
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (activeSubTab) {
            LearnSubTab.LESSONS -> LessonsSection(state, strings, viewModel)
            LearnSubTab.FLASHCARDS -> FlashcardsSection(state, strings, viewModel)
            LearnSubTab.QUIZ -> QuizSection(state, strings, viewModel)
            LearnSubTab.STATS -> StatsAndSyncSection(state, strings, viewModel)
        }
    }
}

@Composable
private fun LessonsSection(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel
) {
    var difficultyFilter by remember { mutableStateOf<LessonDifficulty?>(null) }
    var expandedLessonId by remember { mutableStateOf<String?>(LearningCurriculum.lessons.firstOrNull()?.id) }
    val filtered = LearningCurriculum.lessons.filter { difficultyFilter == null || it.difficulty == difficultyFilter }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = difficultyFilter == null,
                        onClick = { difficultyFilter = null },
                        label = { Text(strings.allCategories) }
                    )
                }
                items(LessonDifficulty.entries) { diff ->
                    FilterChip(
                        selected = difficultyFilter == diff,
                        onClick = { difficultyFilter = if (difficultyFilter == diff) null else diff },
                        label = { Text(diff.name.lowercase().replaceFirstChar { it.uppercase() }) }
                    )
                }
            }
        }

        items(filtered, key = { it.id }) { lesson ->
            val progress = state.learningProgress.firstOrNull { it.itemId == lesson.id }
            LessonCard(
                lesson = lesson,
                strings = strings,
                mastery = progress?.masteryLevel ?: 0,
                expanded = expandedLessonId == lesson.id,
                onToggleExpand = {
                    expandedLessonId = if (expandedLessonId == lesson.id) null else lesson.id
                },
                onMarkComplete = { viewModel.recordLessonMastery(lesson.id, "lesson", 34) },
                onInspectStructure = { id ->
                    AnatomyCatalog.findById(id)?.let { viewModel.inspectStructureIn3d(it) }
                }
            )
        }
    }
}

@Composable
private fun LessonCard(
    lesson: AnatomyLesson,
    strings: UiStrings,
    mastery: Int,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onMarkComplete: () -> Unit,
    onInspectStructure: (String) -> Unit
) {
    val diffColor = when (lesson.difficulty) {
        LessonDifficulty.BEGINNER -> Color(0xFF10B981)
        LessonDifficulty.INTERMEDIATE -> Color(0xFFF59E0B)
        LessonDifficulty.ADVANCED -> Color(0xFFEF4444)
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .testTag("lesson_card_${lesson.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = diffColor.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = lesson.difficulty.name.lowercase().replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = diffColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = "${lesson.durationMinutes} min • ${strings.systemName(lesson.system)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = lesson.subtitle,
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { mastery / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            Text(
                text = "Mastery: $mastery%",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )

            if (expanded) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = lesson.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                lesson.keyPoints.forEach { pt ->
                    Row(
                        modifier = Modifier.padding(vertical = 3.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = pt,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(lesson.linkedStructureIds) { id ->
                        val st = AnatomyCatalog.findById(id) ?: return@items
                        OutlinedButton(
                            onClick = { onInspectStructure(id) },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.testTag("lesson_inspect_$id")
                        ) {
                            Icon(Icons.Filled.ViewInAr, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(st.name.english, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onMarkComplete,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lesson_mark_studied_${lesson.id}")
                ) {
                    Icon(Icons.Filled.School, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (mastery >= 100) "Reviewed (+Mastery)" else "Mark Lesson Studied (+34%)")
                }
            }
        }
    }
}

@Composable
private fun FlashcardsSection(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel
) {
    val deck = remember(state.atlasSystemFilter) {
        val list = AnatomyCatalog.allStructures
        if (list.isEmpty()) emptyList() else list
    }
    var cardIndex by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    if (deck.isEmpty()) return
    val current = deck[cardIndex % deck.size]
    val mastery = state.learningProgress.firstOrNull { it.itemId == current.id }?.masteryLevel ?: 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Card ${(cardIndex % deck.size) + 1} / ${deck.size} • Mastery $mastery%",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clickable { flipped = !flipped }
                .testTag("flashcard_surface")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                if (!flipped) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = strings.systemName(current.system),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = current.name.latin,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Italic,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (state.resolvedLanguage != AppLanguage.ENGLISH) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = current.name.localName(state.resolvedLanguage),
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Flip, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Tap card to reveal English & physiology",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = current.name.english,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = current.summary.get(state.resolvedLanguage),
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        Text(
                            text = current.functionNote.get(state.resolvedLanguage),
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        OutlinedButton(
                            onClick = { viewModel.inspectStructureIn3d(current) },
                            modifier = Modifier.testTag("flashcard_view_3d")
                        ) {
                            Icon(Icons.Filled.ViewInAr, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.focusIn3d)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    viewModel.recordLessonMastery(current.id, "flashcard", -5)
                    flipped = false
                    cardIndex = (cardIndex + 1) % deck.size
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("flashcard_review_again")
            ) {
                Text("Review Again")
            }
            Button(
                onClick = {
                    viewModel.recordLessonMastery(current.id, "flashcard", 20)
                    flipped = false
                    cardIndex = (cardIndex + 1) % deck.size
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("flashcard_know_it")
            ) {
                Text("Know It (+20%)")
            }
        }
    }
}

@Composable
private fun QuizSection(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel
) {
    val question = state.quizQuestion ?: return
    val resolvedLang = state.resolvedLanguage
    val answered = question.selectedOptionId != null

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(QuizMode.entries) { mode ->
                    FilterChip(
                        selected = state.quizMode == mode,
                        onClick = { viewModel.setQuizMode(mode) },
                        label = { Text(mode.label) },
                        modifier = Modifier.testTag("quiz_mode_${mode.id}")
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatMiniCard(
                    label = strings.quizScore,
                    value = "${state.quizScore}/${state.quizTotal}",
                    modifier = Modifier.weight(1f)
                )
                StatMiniCard(
                    label = strings.quizStreak,
                    value = "${state.quizStreak}",
                    icon = Icons.Filled.LocalFireDepartment,
                    modifier = Modifier.weight(1f)
                )
                if (state.quizMode == QuizMode.TIMED) {
                    StatMiniCard(
                        label = "Time",
                        value = "${state.timedSecondsLeft}s",
                        icon = Icons.Filled.Timer,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = strings.quizPromptPrefix,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (state.quizMode == QuizMode.IDENTIFICATION_3D) {
                            question.target.summary.get(resolvedLang)
                        } else {
                            question.target.name.localName(resolvedLang)
                        },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.systemName(question.target.system),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (state.quizMode == QuizMode.IDENTIFICATION_3D) {
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = { viewModel.inspectStructureIn3d(question.target) },
                            modifier = Modifier.testTag("quiz_peek_3d_button")
                        ) {
                            Icon(Icons.Filled.ViewInAr, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.quizViewIn3d)
                        }
                    }
                }
            }
        }

        items(question.options, key = { it.id }) { option ->
            val isSelected = question.selectedOptionId == option.id
            val isCorrect = option.id == question.target.id
            val bgColor = when {
                !answered -> MaterialTheme.colorScheme.surface
                isCorrect -> Color(0xFF065F46).copy(alpha = 0.25f)
                isSelected && !isCorrect -> Color(0xFF7F1D1D).copy(alpha = 0.25f)
                else -> MaterialTheme.colorScheme.surface
            }
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = bgColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !answered && !(state.quizMode == QuizMode.TIMED && !state.timedActive)) {
                        viewModel.answerQuiz(option.id)
                    }
                    .testTag("quiz_option_${option.id}")
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = option.name.english,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = option.name.latin,
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (answered) {
            item {
                val isCorrect = question.selectedOptionId == question.target.id
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isCorrect) strings.quizCorrect else "${strings.quizIncorrect} ${question.target.name.english}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isCorrect) Color(0xFF10B981) else MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(
                        onClick = { viewModel.inspectStructureIn3d(question.target) },
                        modifier = Modifier.testTag("quiz_view_in_3d")
                    ) {
                        Text(strings.quizViewIn3d)
                    }
                    Button(
                        onClick = { viewModel.nextQuizQuestion() },
                        modifier = Modifier.testTag("quiz_next_button")
                    ) {
                        Text(strings.quizNext)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatsAndSyncSection(
    state: AnatomyUiState,
    strings: UiStrings,
    viewModel: AnatomyViewModel
) {
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }
    val masteredCount = state.learningProgress.count { it.masteryLevel >= 80 }
    val totalAnswers = state.quizStats.sumOf { it.total }
    val totalCorrect = state.quizStats.sumOf { it.score }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (state.currentUser != null) Icons.Filled.CloudDone else Icons.Filled.CloudOff,
                            contentDescription = null,
                            tint = if (state.currentUser != null) Color(0xFF10B981) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.cloudSyncTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    val user = state.currentUser
                    if (user != null) {
                        Text(
                            text = "Signed in as ${user.displayName ?: user.email ?: "Learner"}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Bookmarks, lesson mastery, and quiz sessions sync securely across your devices.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedButton(
                            onClick = { viewModel.signOut() },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                            modifier = Modifier.testTag("cloud_sign_out_button")
                        ) {
                            Text("Sign Out (Stay Offline)")
                        }
                    } else {
                        Text(
                            text = "Everything works offline via Room. Sign in with Google to back up bookmarks, quiz scores, and lesson progress.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { activity?.let { viewModel.signInWithGoogle(it) } },
                            enabled = !state.isSigningIn && activity != null,
                            modifier = Modifier.testTag("cloud_sign_in_button")
                        ) {
                            if (state.isSigningIn) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            } else {
                                Icon(Icons.Filled.AccountCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Sign in with Google")
                        }
                    }
                    state.authStatusMessage?.let { msg ->
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatMiniCard("Mastered", "$masteredCount", Icons.Filled.AutoAwesome, Modifier.weight(1f))
                StatMiniCard("Due Review", "${state.dueForReviewCount}", Icons.Filled.Timer, Modifier.weight(1f))
                StatMiniCard("Accuracy", if (totalAnswers > 0) "${(totalCorrect * 100 / totalAnswers)}%" else "--", Icons.Filled.School, Modifier.weight(1f))
            }
        }

        // Weak-Area Detection + Adaptive Launch
        item {
            val weakSystems = remember(state.learningProgress) {
                val progMap = state.learningProgress.associateBy { it.itemId }
                AnatomyCatalog.allStructures
                    .groupBy { it.system }
                    .map { (sys, list) ->
                        val avg = list.map { progMap[it.id]?.masteryLevel ?: 0 }.average()
                        sys to avg
                    }
                    .sortedBy { it.second }
                    .take(3)
            }
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Weak-Area Focus & Spaced Repetition", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    weakSystems.forEach { (sys, avg) ->
                        Column {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(strings.systemName(sys), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                Text("${avg.toInt()}%", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                            LinearProgressIndicator(
                                progress = { (avg / 100.0).toFloat().coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(5.dp)
                            )
                        }
                    }
                    Button(
                        onClick = { viewModel.setQuizMode(QuizMode.ADAPTIVE) },
                        modifier = Modifier.fillMaxWidth().testTag("start_adaptive_quiz_button")
                    ) {
                        Text("Practice Weak Areas (Adaptive Quiz)")
                    }
                }
            }
        }

        // Achievements
        item {
            val badges = listOf(
                Triple("First Note", state.studyNotes.isNotEmpty(), "Attach a study note"),
                Triple("Curator", state.customCollections.isNotEmpty(), "Build a collection"),
                Triple("5 Bookmarks", state.bookmarks.size >= 5, "Save 5 structures"),
                Triple("Scholar", masteredCount >= 3, "Master 3 items (80%+)")
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(badges) { (title, unlocked, hint) ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (unlocked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                            Text(
                                text = if (unlocked) "★ $title" else title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (unlocked) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(hint, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        if (state.quizStats.isNotEmpty()) {
            item {
                Text(
                    text = "Recent Quiz Sessions",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
            items(state.quizStats.take(10), key = { it.sessionId }) { session ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = session.mode.replace('_', ' ').uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Best streak: ${session.bestStreak}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "${session.score} / ${session.total}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.height(4.dp))
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}
