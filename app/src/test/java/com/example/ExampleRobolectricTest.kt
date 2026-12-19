package com.example

import android.app.Application
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.test.core.app.ApplicationProvider
import com.example.data.AnatomyCatalog
import com.example.data.assets.ModelPackRegistry
import com.example.data.local.CorAtlasDatabase
import com.example.model.AppLanguage
import com.example.model.ModelFidelityTier
import com.example.render3d.BodyGeometryBuilder
import com.example.render3d.HeartGeometryBuilder
import com.example.viewmodel.AnatomyViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("CorAtlas 3D", appName)
    }

    @Test
    fun `all anatomical structures have complete multilingual nomenclature and valid geometry`() {
        val heartMeshes = HeartGeometryBuilder.buildHeartMeshes()
        val bodyMeshes = BodyGeometryBuilder.buildBodyMeshes()
        val allMeshIds = (heartMeshes + bodyMeshes).map { it.structureId }.toSet()
        val knownPackIds = ModelPackRegistry.allPacks.map { it.id }.toSet()

        for (mesh in heartMeshes + bodyMeshes) {
            val vertexCount = mesh.vertices.size / 6
            assertTrue("Mesh ${mesh.structureId} exceeds uint16 index limit: $vertexCount", vertexCount <= 65535)
            assertTrue("Mesh ${mesh.structureId} has NaN vertices", mesh.vertices.all { it.isFinite() })
            for (idx in mesh.indices) {
                val u = idx.toInt() and 0xFFFF
                assertTrue("Mesh ${mesh.structureId} index out of bounds: $u >= $vertexCount", u < vertexCount)
            }
        }

        assertTrue(AnatomyCatalog.heartStructures.isNotEmpty())
        assertTrue(AnatomyCatalog.bodyStructures.isNotEmpty())

        for (item in AnatomyCatalog.allStructures) {
            val hasValidGeometry = item.id in allMeshIds ||
                (item.glbPackId != null && item.glbPackId in knownPackIds) ||
                item.fidelityTier == ModelFidelityTier.EDUCATIONAL_PROCEDURAL
            assertTrue("Missing mesh/pack for ${item.id}", hasValidGeometry)
            assertTrue(item.name.english.isNotBlank())
            assertTrue(item.name.latin.isNotBlank())
            assertTrue(item.name.arabic.isNotBlank())
            assertTrue(item.name.japanese.isNotBlank())
            assertTrue(item.name.chinese.isNotBlank())
            assertTrue(item.matchesFullSearch(item.name.latin))
            assertTrue(item.matchesFullSearch(item.name.arabic))
        }
    }

    @Test
    fun `language search works across latin and localized scripts`() {
        val matchesHeart = AnatomyCatalog.allStructures.filter { it.matchesFullSearch("Cor") }
        assertTrue(matchesHeart.any { it.id == "org_heart" })

        val matchesArabic = AnatomyCatalog.allStructures.filter { it.matchesFullSearch("البطين") }
        assertTrue(matchesArabic.any { it.id == "heart_lv" })

        assertEquals(AppLanguage.ARABIC, AppLanguage.ARABIC.resolve())
    }

    @Test
    fun `room v1 to v2 migration succeeds without schema mismatch`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbName = "test_migration_v1_v2.db"
        val dbFile = context.getDatabasePath(dbName)
        dbFile.parentFile?.mkdirs()
        if (dbFile.exists()) dbFile.delete()

        // Create authentic v1 schema
        val v1 = SQLiteDatabase.openOrCreateDatabase(dbFile, null)
        v1.execSQL("CREATE TABLE IF NOT EXISTS `bookmarks` (`structureId` TEXT NOT NULL, `note` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`structureId`))")
        v1.execSQL("CREATE TABLE IF NOT EXISTS `recently_viewed` (`structureId` TEXT NOT NULL, `viewedAt` INTEGER NOT NULL, PRIMARY KEY(`structureId`))")
        v1.execSQL("CREATE TABLE IF NOT EXISTS `learning_progress` (`itemId` TEXT NOT NULL, `itemType` TEXT NOT NULL, `masteryLevel` INTEGER NOT NULL, `reviewCount` INTEGER NOT NULL, `lastReviewedAt` INTEGER NOT NULL, PRIMARY KEY(`itemId`))")
        v1.execSQL("CREATE TABLE IF NOT EXISTS `quiz_stats` (`sessionId` TEXT NOT NULL, `mode` TEXT NOT NULL, `score` INTEGER NOT NULL, `total` INTEGER NOT NULL, `bestStreak` INTEGER NOT NULL, `completedAt` INTEGER NOT NULL, PRIMARY KEY(`sessionId`))")
        v1.execSQL("CREATE TABLE IF NOT EXISTS `cached_packs` (`packId` TEXT NOT NULL, `fileName` TEXT NOT NULL, `fileSizeBytes` INTEGER NOT NULL, `localPath` TEXT NOT NULL, `license` TEXT NOT NULL, `attribution` TEXT NOT NULL, `downloadedAt` INTEGER NOT NULL, PRIMARY KEY(`packId`))")
        v1.execSQL("INSERT INTO `learning_progress` VALUES ('heart_lv', 'structure', 50, 2, 1000)")
        v1.version = 1
        v1.close()

        val roomDb = Room.databaseBuilder(context, CorAtlasDatabase::class.java, dbName)
            .addMigrations(CorAtlasDatabase.MIGRATION_1_2)
            .allowMainThreadQueries()
            .build()
        // Force open + migration + schema validation
        roomDb.openHelper.writableDatabase.query("SELECT itemId, intervalDays, nextReviewAt FROM learning_progress").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("heart_lv", c.getString(0))
            assertEquals(1, c.getInt(1))
            assertEquals(0L, c.getLong(2))
        }
        roomDb.close()
        dbFile.delete()
    }

    @Test
    fun `anatomy view model initializes cleanly on launch`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = AnatomyViewModel(app)
        assertNotNull(vm.uiState.value.quizQuestion)
        assertEquals("heart_lv", vm.uiState.value.selectedStructureId)
    }

    @Test
    fun `main activity launches without throwing`() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        assertNotNull(controller.get())
    }
}

