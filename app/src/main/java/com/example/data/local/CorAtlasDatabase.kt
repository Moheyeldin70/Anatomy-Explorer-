package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        BookmarkEntity::class,
        RecentlyViewedEntity::class,
        LearningProgressEntity::class,
        QuizStatEntity::class,
        CachedPackEntity::class,
        StudyNoteEntity::class,
        CustomCollectionEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class CorAtlasDatabase : RoomDatabase() {
    abstract fun anatomyDao(): AnatomyDao

    companion object {
        @Volatile
        private var INSTANCE: CorAtlasDatabase? = null

        internal val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE learning_progress ADD COLUMN intervalDays INTEGER NOT NULL DEFAULT 1"
                )
                db.execSQL(
                    "ALTER TABLE learning_progress ADD COLUMN nextReviewAt INTEGER NOT NULL DEFAULT 0"
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS study_notes (
                        structureId TEXT NOT NULL PRIMARY KEY,
                        content TEXT NOT NULL,
                        updatedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS custom_collections (
                        id TEXT NOT NULL PRIMARY KEY,
                        name TEXT NOT NULL,
                        description TEXT NOT NULL,
                        structureIdsCsv TEXT NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): CorAtlasDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CorAtlasDatabase::class.java,
                    "coratlas_offline.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
