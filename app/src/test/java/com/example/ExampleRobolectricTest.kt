package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.AnatomyCatalog
import com.example.model.AppLanguage
import com.example.render3d.BodyGeometryBuilder
import com.example.render3d.HeartGeometryBuilder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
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
    fun `all anatomical structures have complete multilingual nomenclature and 3d meshes`() {
        val heartMeshes = HeartGeometryBuilder.buildHeartMeshes().map { it.structureId }.toSet()
        val bodyMeshes = BodyGeometryBuilder.buildBodyMeshes().map { it.structureId }.toSet()
        val allMeshIds = heartMeshes + bodyMeshes

        assertTrue(AnatomyCatalog.heartStructures.isNotEmpty())
        assertTrue(AnatomyCatalog.bodyStructures.isNotEmpty())

        for (item in AnatomyCatalog.allStructures) {
            assertTrue("Missing mesh for ${item.id}", item.id in allMeshIds)
            assertTrue(item.name.english.isNotBlank())
            assertTrue(item.name.latin.isNotBlank())
            assertTrue(item.name.arabic.isNotBlank())
            assertTrue(item.name.japanese.isNotBlank())
            assertTrue(item.name.chinese.isNotBlank())
            assertTrue(item.name.matchesQuery(item.name.latin))
            assertTrue(item.name.matchesQuery(item.name.arabic))
        }
    }

    @Test
    fun `language search works across latin and localized scripts`() {
        val matchesHeart = AnatomyCatalog.allStructures.filter { it.name.matchesQuery("Cor") }
        assertTrue(matchesHeart.any { it.id == "org_heart" })

        val matchesArabic = AnatomyCatalog.allStructures.filter { it.name.matchesQuery("البطين") }
        assertTrue(matchesArabic.any { it.id == "heart_lv" })

        assertEquals(AppLanguage.ARABIC, AppLanguage.ARABIC.resolve())
    }
}
