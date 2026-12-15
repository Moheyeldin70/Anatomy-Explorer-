package com.example

import com.example.data.AnatomyCatalog
import com.example.i18n.AppLocalization
import com.example.model.AppLanguage
import com.example.render3d.BodyGeometryBuilder
import com.example.render3d.HeartGeometryBuilder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun allAnatomicalStructuresHaveCompleteMultilingualNamesAndMeshes() {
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
            assertTrue(item.name.spanish.isNotBlank())
            assertTrue(item.name.french.isNotBlank())
            assertTrue(item.name.german.isNotBlank())
            assertTrue(item.name.matchesQuery(item.name.latin))
            assertTrue(item.name.matchesQuery(item.name.arabic))
        }
    }

    @Test
    fun multilingualSearchAndUiLocalizationWork() {
        val matchesHeart = AnatomyCatalog.allStructures.filter { it.name.matchesQuery("Cor") }
        assertTrue(matchesHeart.any { it.id == "org_heart" })

        val matchesArabic = AnatomyCatalog.allStructures.filter { it.name.matchesQuery("البطين") }
        assertTrue(matchesArabic.any { it.id == "heart_lv" })

        val matchesJapanese = AnatomyCatalog.allStructures.filter { it.name.matchesQuery("大腿骨") }
        assertTrue(matchesJapanese.any { it.id == "bone_femur" })

        assertEquals(AppLanguage.ARABIC, AppLanguage.ARABIC.resolve())
        assertTrue(AppLocalization.forLanguage(AppLanguage.ARABIC).tabAtlas.isNotBlank())
        assertTrue(AppLocalization.forLanguage(AppLanguage.JAPANESE).tabAtlas.isNotBlank())
        assertTrue(AppLocalization.forLanguage(AppLanguage.CHINESE).tabAtlas.isNotBlank())
    }
}
