package com.example.data

import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure

object AnatomyCatalog {
    val allStructures: List<AnatomyStructure> =
        HeartCatalogData.structures + BodyCatalogData.structures

    val heartStructures: List<AnatomyStructure> = HeartCatalogData.structures
    val bodyStructures: List<AnatomyStructure> = BodyCatalogData.structures

    fun forScene(mode: AnatomySceneMode): List<AnatomyStructure> = when (mode) {
        AnatomySceneMode.HEART_3D -> heartStructures
        AnatomySceneMode.BODY_3D -> bodyStructures
    }

    fun findById(id: String?): AnatomyStructure? =
        if (id == null) null else allStructures.firstOrNull { it.id == id }
}
