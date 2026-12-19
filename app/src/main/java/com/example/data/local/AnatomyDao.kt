package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AnatomyDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE structureId = :structureId")
    suspend fun deleteBookmark(structureId: String)

    @Query("SELECT * FROM recently_viewed ORDER BY viewedAt DESC LIMIT 30")
    fun observeRecentlyViewed(): Flow<List<RecentlyViewedEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentlyViewed(entry: RecentlyViewedEntity)

    @Query("SELECT * FROM learning_progress ORDER BY lastReviewedAt DESC")
    fun observeLearningProgress(): Flow<List<LearningProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLearningProgress(progress: LearningProgressEntity)

    @Query("SELECT * FROM quiz_stats ORDER BY completedAt DESC LIMIT 50")
    fun observeQuizStats(): Flow<List<QuizStatEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizStat(stat: QuizStatEntity)

    @Query("SELECT * FROM cached_packs")
    fun observeCachedPacks(): Flow<List<CachedPackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCachedPack(pack: CachedPackEntity)

    @Query("DELETE FROM cached_packs WHERE packId = :packId")
    suspend fun deleteCachedPack(packId: String)

    @Query("SELECT * FROM study_notes ORDER BY updatedAt DESC")
    fun observeStudyNotes(): Flow<List<StudyNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyNote(note: StudyNoteEntity)

    @Query("DELETE FROM study_notes WHERE structureId = :structureId")
    suspend fun deleteStudyNote(structureId: String)

    @Query("SELECT * FROM custom_collections ORDER BY createdAt DESC")
    fun observeCustomCollections(): Flow<List<CustomCollectionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCollection(collection: CustomCollectionEntity)

    @Query("DELETE FROM custom_collections WHERE id = :id")
    suspend fun deleteCollection(id: String)
}
