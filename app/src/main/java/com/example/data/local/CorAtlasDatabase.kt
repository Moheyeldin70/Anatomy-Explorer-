package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        BookmarkEntity::class,
        RecentlyViewedEntity::class,
        LearningProgressEntity::class,
        QuizStatEntity::class,
        CachedPackEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CorAtlasDatabase : RoomDatabase() {
    abstract fun anatomyDao(): AnatomyDao

    companion object {
        @Volatile
        private var INSTANCE: CorAtlasDatabase? = null

        fun getInstance(context: Context): CorAtlasDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CorAtlasDatabase::class.java,
                    "coratlas_offline.db"
                ).build().also { INSTANCE = it }
            }
    }
}
