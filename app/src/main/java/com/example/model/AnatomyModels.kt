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
    BODY_3D
}

enum class BodySystem(val id: String) {
    CARDIOVASCULAR("cardiovascular"),
    SKELETAL("skeletal"),
    MUSCULAR("muscular"),
    RESPIRATORY("respiratory"),
    NERVOUS("nervous"),
    DIGESTIVE("digestive"),
    URINARY("urinary")
}

enum class StructureCategory(val id: String) {
    HEART("heart"),
    ORGAN("organ"),
    BONE("bone"),
    MUSCLE("muscle"),
    VESSEL("vessel")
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
    val name: AnatomicalName,
    val summary: LocalizedText,
    val functionNote: LocalizedText,
    val clinicalFact: String,
    val anchorX: Float,
    val anchorY: Float,
    val anchorZ: Float,
    val explodeX: Float = 0f,
    val explodeY: Float = 0f,
    val explodeZ: Float = 0f,
    val accentHex: Long = 0xFFEF4444L
)
