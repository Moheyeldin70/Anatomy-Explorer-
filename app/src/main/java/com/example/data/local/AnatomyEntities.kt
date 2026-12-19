package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val structureId: String,
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "recently_viewed")
data class RecentlyViewedEntity(
    @PrimaryKey val structureId: String,
    val viewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "learning_progress")
data class LearningProgressEntity(
    @PrimaryKey val itemId: String,
    val itemType: String, // "lesson", "flashcard", "structure", "case"
    val masteryLevel: Int, // 0..100
    val reviewCount: Int,
    val lastReviewedAt: Long,
    val intervalDays: Int = 1,
    val nextReviewAt: Long = 0L
)

@Entity(tableName = "quiz_stats")
data class QuizStatEntity(
    @PrimaryKey val sessionId: String,
    val mode: String, // "mcq", "identification_3d", "timed", "revision", "adaptive"
    val score: Int,
    val total: Int,
    val bestStreak: Int,
    val completedAt: Long
)

@Entity(tableName = "cached_packs")
data class CachedPackEntity(
    @PrimaryKey val packId: String,
    val fileName: String,
    val fileSizeBytes: Long,
    val localPath: String,
    val license: String,
    val attribution: String,
    val downloadedAt: Long
)

@Entity(tableName = "study_notes")
data class StudyNoteEntity(
    @PrimaryKey val structureId: String,
    val content: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_collections")
data class CustomCollectionEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String = "",
    val structureIdsCsv: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    val structureIds: List<String>
        get() = structureIdsCsv.split(',').map { it.trim() }.filter { it.isNotEmpty() }
}
