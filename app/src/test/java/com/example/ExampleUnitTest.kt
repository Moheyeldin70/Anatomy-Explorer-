package com.example

import com.example.data.AnatomyCatalog
import com.example.data.LearningCurriculum
import com.example.data.assets.ModelPackRegistry
import com.example.i18n.AppLocalization
import com.example.model.AppLanguage
import com.example.model.BodySystem
import com.example.model.ModelFidelityTier
import com.example.render3d.BodyGeometryBuilder
import com.example.render3d.HeartGeometryBuilder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun allTwelveSystemsAndMultilingualNamesAreValid() {
        val heartMeshes = HeartGeometryBuilder.buildHeartMeshes().map { it.structureId }.toSet()
        val bodyMeshes = BodyGeometryBuilder.buildBodyMeshes().map { it.structureId }.toSet()
        val allMeshIds = heartMeshes + bodyMeshes
        val knownPackIds = ModelPackRegistry.allPacks.map { it.id }.toSet()

        assertTrue(AnatomyCatalog.heartStructures.isNotEmpty())
        assertTrue(AnatomyCatalog.bodyStructures.isNotEmpty())

        val coveredSystems = AnatomyCatalog.allStructures.map { it.system }.toSet()
        for (system in BodySystem.entries) {
            assertTrue("Missing structures for system ${system.id}", system in coveredSystems)
        }

        for (item in AnatomyCatalog.allStructures) {
            val hasValidGeometry = item.id in allMeshIds ||
                (item.glbPackId != null && item.glbPackId in knownPackIds) ||
                item.fidelityTier == ModelFidelityTier.EDUCATIONAL_PROCEDURAL
            assertTrue("Missing mesh or GLB pack mapping for ${item.id}", hasValidGeometry)
            assertTrue(item.name.english.isNotBlank())
            assertTrue(item.name.latin.isNotBlank())
            assertTrue(item.name.arabic.isNotBlank())
            assertTrue(item.name.japanese.isNotBlank())
            assertTrue(item.name.chinese.isNotBlank())
            assertTrue(item.name.spanish.isNotBlank())
            assertTrue(item.name.french.isNotBlank())
            assertTrue(item.name.german.isNotBlank())
            assertTrue(item.matchesFullSearch(item.name.latin))
            assertTrue(item.matchesFullSearch(item.name.arabic))
        }
    }

    @Test
    fun multilingualSearchCurriculumAndLocalizationWork() {
        val matchesHeart = AnatomyCatalog.allStructures.filter { it.matchesFullSearch("Cor") }
        assertTrue(matchesHeart.any { it.id == "org_heart" })

        val matchesArabic = AnatomyCatalog.allStructures.filter { it.matchesFullSearch("البطين") }
        assertTrue(matchesArabic.any { it.id == "heart_lv" })

        val matchesJapanese = AnatomyCatalog.allStructures.filter { it.matchesFullSearch("大腿骨") }
        assertTrue(matchesJapanese.any { it.id == "bone_femur" })

        assertTrue(LearningCurriculum.lessons.isNotEmpty())
        assertEquals(6, LearningCurriculum.simulations.size)
        for (lesson in LearningCurriculum.lessons) {
            for (linkedId in lesson.linkedStructureIds) {
                assertTrue(
                    "Lesson ${lesson.id} links unknown structure $linkedId",
                    AnatomyCatalog.findById(linkedId) != null
                )
            }
        }

        assertEquals(AppLanguage.ARABIC, AppLanguage.ARABIC.resolve())
        assertTrue(AppLocalization.forLanguage(AppLanguage.ARABIC).tabAiTutor.isNotBlank())
        assertTrue(AppLocalization.forLanguage(AppLanguage.JAPANESE).tabAtlas.isNotBlank())
        assertTrue(AppLocalization.forLanguage(AppLanguage.CHINESE).tabAtlas.isNotBlank())
    }

    @Test
    fun immersiveContentLinksAndTranslationsAreValid() {
        assertEquals(5, com.example.data.ImmersiveContent.clinicalCases.size)
        assertEquals(5, com.example.data.ImmersiveContent.histologySpecimens.size)
        assertEquals(4, com.example.data.ImmersiveContent.tours.size)
        assertTrue(com.example.data.ImmersiveContent.glossaryTerms.size >= 12)

        for (case in com.example.data.ImmersiveContent.clinicalCases) {
            for (id in case.keyAnatomyIds) {
                assertTrue("Case ${case.id} references unknown $id", AnatomyCatalog.findById(id) != null)
            }
        }
        for (tour in com.example.data.ImmersiveContent.tours) {
            for (stop in tour.stops) {
                assertTrue("Tour ${tour.id} stop references unknown ${stop.structureId}", AnatomyCatalog.findById(stop.structureId) != null)
            }
        }
        for (term in com.example.data.ImmersiveContent.glossaryTerms) {
            assertTrue(term.term.isNotBlank() && term.latin.isNotBlank() && term.arabic.isNotBlank())
        }
    }
}
