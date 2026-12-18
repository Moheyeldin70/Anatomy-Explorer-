package com.example.model

import java.util.Locale

enum class AppLanguage(val code: String, val nativeLabel: String, val isRtl: Boolean = false) {
    DEVICE("auto", "Device", false),
    ENGLISH("en", "English", false),
    ARABIC("ar", "العربية", true),
    JAPANESE("ja", "日本語", false),
    CHINESE("zh", "中文", false),
    SPANISH("es", "Español", false),
    FRENCH("fr", "Français", false),
    GERMAN("de", "Deutsch", false);

    fun resolve(): AppLanguage {
        if (this != DEVICE) return this
        val lang = Locale.getDefault().language.lowercase(Locale.ROOT)
        return when {
            lang.startsWith("ar") -> ARABIC
            lang.startsWith("ja") -> JAPANESE
            lang.startsWith("zh") -> CHINESE
            lang.startsWith("es") -> SPANISH
            lang.startsWith("fr") -> FRENCH
            lang.startsWith("de") -> GERMAN
            else -> ENGLISH
        }
    }
}

enum class AnatomySceneMode {
    HEART_3D,
    BODY_3D,
    FEMALE_PELVIS_3D
}

enum class BodySystem(val id: String, val defaultLayer: DissectionLayer) {
    INTEGUMENTARY("integumentary", DissectionLayer.SKIN),
    MUSCULAR("muscular", DissectionLayer.SUPERFICIAL_MUSCLES),
    SKELETAL("skeletal", DissectionLayer.SKELETAL),
    CARDIOVASCULAR("cardiovascular", DissectionLayer.VASCULAR_NERVOUS),
    LYMPHATIC("lymphatic", DissectionLayer.VASCULAR_NERVOUS),
    NERVOUS("nervous", DissectionLayer.VASCULAR_NERVOUS),
    RESPIRATORY("respiratory", DissectionLayer.INTERNAL_ORGANS),
    DIGESTIVE("digestive", DissectionLayer.INTERNAL_ORGANS),
    URINARY("urinary", DissectionLayer.INTERNAL_ORGANS),
    ENDOCRINE("endocrine", DissectionLayer.INTERNAL_ORGANS),
    REPRODUCTIVE("reproductive", DissectionLayer.INTERNAL_ORGANS),
    SENSORY("sensory", DissectionLayer.INTERNAL_ORGANS)
}

enum class DissectionLayer(val depthIndex: Int) {
    SKIN(0),
    SUBCUTANEOUS(1),
    FASCIA_JOINTS(2),
    SUPERFICIAL_MUSCLES(3),
    DEEP_MUSCLES(4),
    SKELETAL(5),
    VASCULAR_NERVOUS(6),
    INTERNAL_ORGANS(7)
}

enum class StructureCategory(val id: String) {
    HEART("heart"),
    ORGAN("organ"),
    BONE("bone"),
    MUSCLE("muscle"),
    VESSEL("vessel"),
    NERVE("nerve"),
    GLAND("gland"),
    SENSORY("sensory"),
    LYMPH("lymph"),
    INTEGUMENT("integument"),
    REPRODUCTIVE("reproductive")
}

enum class AnatomyRegion(val id: String) {
    HEAD_NECK("head_neck"),
    THORAX("thorax"),
    ABDOMEN("abdomen"),
    PELVIS_PERINEUM("pelvis"),
    UPPER_LIMB("upper_limb"),
    LOWER_LIMB("lower_limb"),
    SYSTEMIC("systemic")
}

enum class ModelFidelityTier {
    REAL_GLB_ASSET,
    CARDIAC_DYNAMIC_3D,
    EDUCATIONAL_PROCEDURAL
}

enum class CameraPreset {
    FRONT,
    BACK,
    LEFT,
    RIGHT,
    TOP,
    BOTTOM,
    RESET
}

enum class CutPlaneAxis {
    NONE,
    AXIAL,
    SAGITTAL,
    CORONAL
}

enum class RenderQuality {
    PERFORMANCE,
    BALANCED,
    ULTRA
}

enum class PhysiologySimType {
    CARDIAC_CYCLE,
    LUNG_VENTILATION,
    DIGESTIVE_PERISTALSIS,
    RENAL_FILTRATION,
    NEURAL_CONDUCTION,
    MUSCLE_CONTRACTION
}

data class AnatomicalName(
    val english: String,
    val latin: String,
    val arabic: String,
    val japanese: String,
    val chinese: String,
    val spanish: String,
    val french: String,
    val german: String
) {
    fun localName(resolvedLang: AppLanguage): String = when (resolvedLang) {
        AppLanguage.ARABIC -> arabic
        AppLanguage.JAPANESE -> japanese
        AppLanguage.CHINESE -> chinese
        AppLanguage.SPANISH -> spanish
        AppLanguage.FRENCH -> french
        AppLanguage.GERMAN -> german
        else -> english
    }

    fun matchesQuery(query: String): Boolean {
        val q = query.trim().lowercase(Locale.ROOT)
        if (q.isEmpty()) return true
        return english.lowercase(Locale.ROOT).contains(q) ||
            latin.lowercase(Locale.ROOT).contains(q) ||
            arabic.contains(q) ||
            japanese.contains(q) ||
            chinese.contains(q) ||
            spanish.lowercase(Locale.ROOT).contains(q) ||
            french.lowercase(Locale.ROOT).contains(q) ||
            german.lowercase(Locale.ROOT).contains(q)
    }
}

data class LocalizedText(
    val en: String,
    val ar: String,
    val ja: String,
    val zh: String,
    val es: String,
    val fr: String,
    val de: String
) {
    fun get(resolvedLang: AppLanguage): String = when (resolvedLang) {
        AppLanguage.ARABIC -> ar
        AppLanguage.JAPANESE -> ja
        AppLanguage.CHINESE -> zh
        AppLanguage.SPANISH -> es
        AppLanguage.FRENCH -> fr
        AppLanguage.GERMAN -> de
        else -> en
    }
}

data class AnatomyStructure(
    val id: String,
    val sceneMode: AnatomySceneMode,
    val system: BodySystem,
    val category: StructureCategory,
    val region: AnatomyRegion = AnatomyRegion.SYSTEMIC,
    val dissectionLayer: DissectionLayer = system.defaultLayer,
    val fidelityTier: ModelFidelityTier = ModelFidelityTier.EDUCATIONAL_PROCEDURAL,
    val name: AnatomicalName,
    val summary: LocalizedText,
    val functionNote: LocalizedText,
    val clinicalFact: String,
    val location: String = "",
    val relationships: String = "",
    val internalStructures: String = "",
    val bloodSupply: String = "",
    val nerveSupply: String = "",
    val variations: String = "",
    val synonyms: List<String> = emptyList(),
    val glbNodeHints: List<String> = emptyList(),
    val glbPackId: String? = null,
    val anchorX: Float,
    val anchorY: Float,
    val anchorZ: Float,
    val explodeX: Float = 0f,
    val explodeY: Float = 0f,
    val explodeZ: Float = 0f,
    val accentHex: Long = 0xFFEF4444L
) {
    fun matchesFullSearch(query: String): Boolean {
        val q = query.trim().lowercase(Locale.ROOT)
        if (q.isEmpty()) return true
        if (name.matchesQuery(q)) return true
        if (synonyms.any { it.lowercase(Locale.ROOT).contains(q) }) return true
        if (location.lowercase(Locale.ROOT).contains(q)) return true
        if (bloodSupply.lowercase(Locale.ROOT).contains(q)) return true
        if (nerveSupply.lowercase(Locale.ROOT).contains(q)) return true
        if (system.id.contains(q) || region.id.contains(q) || category.id.contains(q)) return true
        return false
    }
}
