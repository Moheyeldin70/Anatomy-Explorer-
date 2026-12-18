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
    val itemType: String, // "lesson", "flashcard", "structure"
    val masteryLevel: Int, // 0..100
    val reviewCount: Int,
    val lastReviewedAt: Long
)

@Entity(tableName = "quiz_stats")
data class QuizStatEntity(
    @PrimaryKey val sessionId: String,
    val mode: String, // "mcq", "identification_3d", "timed", "revision"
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
