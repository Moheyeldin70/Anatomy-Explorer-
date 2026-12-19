package com.example.i18n

import com.example.model.AppLanguage
import com.example.model.BodySystem
import com.example.model.DissectionLayer
import com.example.model.StructureCategory

data class UiStrings(
    val appTitle: String,
    val tabExplore: String,
    val tabAtlas: String,
    val tabLab: String = "Lab",
    val tabQuiz: String,
    val tabAiTutor: String,
    val modeHeart3d: String,
    val modeBody3d: String,
    val modeFemale3d: String,
    val bpmUnit: String,
    val xrayMode: String,
    val cutawayMode: String,
    val bloodFlow: String,
    val labelsToggle: String,
    val explodeView: String,
    val resetCamera: String,
    val isolateStructure: String,
    val showAll: String,
    val focusIn3d: String,
    val systemsTitle: String,
    val tapHint: String,
    val primaryNomenclature: String,
    val localizedNameLabel: String,
    val functionLabel: String,
    val clinicalNoteLabel: String,
    val searchHint: String,
    val allCategories: String,
    val catHeart: String,
    val catOrgans: String,
    val catBones: String,
    val catMuscles: String,
    val catVessels: String,
    val catNerves: String,
    val catGlands: String,
    val catSensory: String,
    val catLymph: String,
    val catIntegument: String,
    val catReproductive: String,
    val sysIntegumentary: String,
    val sysCardio: String,
    val sysSkeletal: String,
    val sysMuscular: String,
    val sysRespiratory: String,
    val sysNervous: String,
    val sysDigestive: String,
    val sysUrinary: String,
    val sysEndocrine: String,
    val sysLymphatic: String,
    val sysReproductive: String,
    val sysSensory: String,
    val settingsTitle: String,
    val languageSetting: String,
    val deviceAutoLabel: String,
    val themeSetting: String,
    val darkThemeLabel: String,
    val lightThemeLabel: String,
    val quizTitle: String,
    val quizSubtitle: String,
    val quizPromptPrefix: String,
    val quizNext: String,
    val quizScore: String,
    val quizStreak: String,
    val quizCorrect: String,
    val quizIncorrect: String,
    val quizViewIn3d: String,
    val structuresCountSuffix: String,
    val noResultsTitle: String,
    val noResultsSubtitle: String,
    val playHeartbeat: String,
    val pauseHeartbeat: String,
    val dissectionLabel: String,
    val cutPlaneLabel: String,
    val simulationsLabel: String,
    val askAiLabel: String,
    val bookmarkLabel: String,
    val bookmarkedLabel: String,
    val offlinePacksTitle: String,
    val qualityTitle: String,
    val cloudSyncTitle: String,
    val aiDisclaimer: String
) {
    fun systemName(system: BodySystem): String = when (system) {
        BodySystem.INTEGUMENTARY -> sysIntegumentary
        BodySystem.CARDIOVASCULAR -> sysCardio
        BodySystem.SKELETAL -> sysSkeletal
        BodySystem.MUSCULAR -> sysMuscular
        BodySystem.RESPIRATORY -> sysRespiratory
        BodySystem.NERVOUS -> sysNervous
        BodySystem.DIGESTIVE -> sysDigestive
        BodySystem.URINARY -> sysUrinary
        BodySystem.ENDOCRINE -> sysEndocrine
        BodySystem.LYMPHATIC -> sysLymphatic
        BodySystem.REPRODUCTIVE -> sysReproductive
        BodySystem.SENSORY -> sysSensory
    }

    fun categoryName(cat: StructureCategory): String = when (cat) {
        StructureCategory.HEART -> catHeart
        StructureCategory.ORGAN -> catOrgans
        StructureCategory.BONE -> catBones
        StructureCategory.MUSCLE -> catMuscles
        StructureCategory.VESSEL -> catVessels
        StructureCategory.NERVE -> catNerves
        StructureCategory.GLAND -> catGlands
        StructureCategory.SENSORY -> catSensory
        StructureCategory.LYMPH -> catLymph
        StructureCategory.INTEGUMENT -> catIntegument
        StructureCategory.REPRODUCTIVE -> catReproductive
    }

    fun dissectionLayerName(layer: DissectionLayer): String = when (layer) {
        DissectionLayer.SKIN -> "Skin"
        DissectionLayer.SUBCUTANEOUS -> "Subcutaneous"
        DissectionLayer.FASCIA_JOINTS -> "Fascia & Joints"
        DissectionLayer.SUPERFICIAL_MUSCLES -> "Superficial Muscle"
        DissectionLayer.DEEP_MUSCLES -> "Deep Muscle"
        DissectionLayer.SKELETAL -> "Bones"
        DissectionLayer.VASCULAR_NERVOUS -> "Vessels & Nerves"
        DissectionLayer.INTERNAL_ORGANS -> "Viscera"
    }
}

object AppLocalization {
    fun forLanguage(resolved: AppLanguage): UiStrings = when (resolved) {
        AppLanguage.ARABIC -> arabicStrings
        AppLanguage.JAPANESE -> japaneseStrings
        AppLanguage.CHINESE -> chineseStrings
        AppLanguage.SPANISH -> spanishStrings
        AppLanguage.FRENCH -> frenchStrings
        AppLanguage.GERMAN -> germanStrings
        else -> englishStrings
    }

    private val englishStrings = UiStrings(
        appTitle = "CorAtlas 3D",
        tabExplore = "Studio",
        tabAtlas = "Atlas",
        tabQuiz = "Learn",
        tabAiTutor = "AI Tutor",
        modeHeart3d = "Heart 3D",
        modeBody3d = "Body 3D",
        modeFemale3d = "Pelvis F",
        bpmUnit = "BPM",
        xrayMode = "X-Ray",
        cutawayMode = "Valves",
        bloodFlow = "Flow",
        labelsToggle = "Labels",
        explodeView = "Explode",
        resetCamera = "Reset",
        isolateStructure = "Isolate",
        showAll = "Show All",
        focusIn3d = "Inspect in 3D",
        systemsTitle = "Body Systems",
        tapHint = "Drag to rotate • Pinch to zoom • Tap structure",
        primaryNomenclature = "English & Latin (Terminologia Anatomica)",
        localizedNameLabel = "Localized Name",
        functionLabel = "Physiology & Function",
        clinicalNoteLabel = "Clinical Reference",
        searchHint = "Search organ, bone, muscle, Latin, synonym...",
        allCategories = "All",
        catHeart = "Heart",
        catOrgans = "Organs",
        catBones = "Bones",
        catMuscles = "Muscles",
        catVessels = "Vessels",
        catNerves = "Nerves",
        catGlands = "Glands",
        catSensory = "Sensory",
        catLymph = "Lymph",
        catIntegument = "Skin",
        catReproductive = "Repro",
        sysIntegumentary = "Integumentary",
        sysCardio = "Cardiovascular",
        sysSkeletal = "Skeletal",
        sysMuscular = "Muscular",
        sysRespiratory = "Respiratory",
        sysNervous = "Nervous",
        sysDigestive = "Digestive",
        sysUrinary = "Urinary",
        sysEndocrine = "Endocrine",
        sysLymphatic = "Lymphatic",
        sysReproductive = "Reproductive",
        sysSensory = "Sensory",
        settingsTitle = "Studio Settings",
        languageSetting = "Interface & Secondary Nomenclature",
        deviceAutoLabel = "Device Language (Auto)",
        themeSetting = "Studio Appearance",
        darkThemeLabel = "Obsidian Dark",
        lightThemeLabel = "Daylight Clinical",
        quizTitle = "Medical Learning Center",
        quizSubtitle = "Lessons, Flashcards, 3D ID & Progress",
        quizPromptPrefix = "Identify the Latin & English term for:",
        quizNext = "Next Question",
        quizScore = "Score",
        quizStreak = "Streak",
        quizCorrect = "Correct!",
        quizIncorrect = "Review term:",
        quizViewIn3d = "View in 3D",
        structuresCountSuffix = "structures",
        noResultsTitle = "No structures matched",
        noResultsSubtitle = "Try searching in English, Latin, or your device language.",
        playHeartbeat = "Play Pulse",
        pauseHeartbeat = "Pause Pulse",
        dissectionLabel = "Dissect",
        cutPlaneLabel = "Slice",
        simulationsLabel = "Physio",
        askAiLabel = "Ask AI",
        bookmarkLabel = "Save",
        bookmarkedLabel = "Saved",
        offlinePacksTitle = "3D Model Packs (Offline Cache)",
        qualityTitle = "Rendering Quality",
        cloudSyncTitle = "Cloud Sync (Google Sign-In)",
        aiDisclaimer = "Educational anatomy content only — not medical advice or diagnosis."
    )

    private val arabicStrings = englishStrings.copy(
        appTitle = "أطلس القلب والتشريح",
        tabExplore = "الاستوديو",
        tabAtlas = "الأطلس",
        tabLab = "المختبر",
        tabQuiz = "التعلم",
        tabAiTutor = "الذكاء الطبي",
        modeHeart3d = "القلب 3D",
        modeBody3d = "الجسم 3D",
        modeFemale3d = "الحوض الأنثوي",
        bpmUnit = "نبضة/د",
        xrayMode = "أشعة",
        cutawayMode = "الصمامات",
        bloodFlow = "تدفق الدم",
        labelsToggle = "الأسماء",
        explodeView = "تفكيك",
        resetCamera = "إعادة ضبط",
        isolateStructure = "عزل",
        showAll = "إظهار الكل",
        focusIn3d = "عرض في 3D",
        systemsTitle = "أجهزة الجسم",
        tapHint = "اسحب للتدوير • قرّب بإصبعين • اضغط على أي بنية",
        primaryNomenclature = "التسمية الأساسية (الإنجليزية واللاتينية)",
        localizedNameLabel = "الاسم بالعربية",
        functionLabel = "الوظيفة الفسيولوجية",
        clinicalNoteLabel = "مرجع تشريحي",
        searchHint = "ابحث عن عضو أو عظمة أو عضلة أو اسم لاتيني...",
        allCategories = "الكل",
        catHeart = "القلب",
        catOrgans = "الأعضاء",
        catBones = "العظام",
        catMuscles = "العضلات",
        catVessels = "الأوعية",
        catNerves = "الأعصاب",
        catGlands = "الغدد",
        catSensory = "الحواس",
        catLymph = "اللمف",
        catIntegument = "الجلد",
        catReproductive = "التناسلي",
        sysIntegumentary = "الجلدي",
        sysCardio = "الدوري والقلب",
        sysSkeletal = "الهيكلي",
        sysMuscular = "العضلي",
        sysRespiratory = "التنفسي",
        sysNervous = "العصبي",
        sysDigestive = "الهضمي",
        sysUrinary = "البولي",
        sysEndocrine = "الصماء",
        sysLymphatic = "اللمفاوي",
        sysReproductive = "التناسلي",
        sysSensory = "الحواس",
        settingsTitle = "الإعدادات واللغة",
        languageSetting = "لغة الواجهة والأسماء الثانوية",
        deviceAutoLabel = "لغة الجهاز (تلقائي)",
        themeSetting = "مظهر الاستوديو",
        darkThemeLabel = "الوضع الداكن",
        lightThemeLabel = "الوضع الفاتح",
        quizTitle = "مركز التعلم الطبي",
        quizSubtitle = "دروس، بطاقات، اختبارات وتقدم",
        quizPromptPrefix = "اختر المصطلح اللاتيني والإنجليزي الصحيح لـ:",
        quizNext = "السؤال التالي",
        quizScore = "النتيجة",
        quizStreak = "التتابع",
        quizCorrect = "إجابة صحيحة!",
        quizIncorrect = "المصطلح الصحيح:",
        quizViewIn3d = "عرض في 3D",
        structuresCountSuffix = "بنية",
        noResultsTitle = "لا توجد نتائج مطابقة",
        noResultsSubtitle = "جرّب البحث بالعربية أو الإنجليزية أو اللاتينية.",
        playHeartbeat = "تشغيل النبض",
        pauseHeartbeat = "إيقاف النبض",
        dissectionLabel = "التشريح",
        cutPlaneLabel = "مقطع",
        simulationsLabel = "محاكاة",
        askAiLabel = "اسأل AI",
        bookmarkLabel = "حفظ",
        bookmarkedLabel = "محفوظ",
        offlinePacksTitle = "حزم نماذج 3D دون اتصال",
        qualityTitle = "جودة العرض",
        cloudSyncTitle = "المزامنة السحابية (Google)",
        aiDisclaimer = "محتوى تعليمي تشريحي فقط — لا يمثل تشخيصاً أو استشارة طبية."
    )

    private val japaneseStrings = englishStrings.copy(
        tabExplore = "スタジオ",
        tabAtlas = "解剖図鑑",
        tabLab = "ラボ",
        tabQuiz = "学習",
        tabAiTutor = "AI講師",
        modeHeart3d = "心臓 3D",
        modeBody3d = "全身 3D",
        modeFemale3d = "骨盤(女)",
        xrayMode = "X線",
        cutawayMode = "弁断面",
        bloodFlow = "血流",
        labelsToggle = "ラベル",
        explodeView = "分解",
        resetCamera = "リセット",
        isolateStructure = "単独",
        showAll = "全表示",
        focusIn3d = "3Dで確認",
        localizedNameLabel = "日本語名称",
        searchHint = "臓器・骨・筋肉・ラテン語で検索...",
        allCategories = "すべて",
        dissectionLabel = "解剖層",
        cutPlaneLabel = "断面",
        simulationsLabel = "生理",
        askAiLabel = "AI質問",
        bookmarkLabel = "保存",
        bookmarkedLabel = "保存済",
        aiDisclaimer = "医学教育用の情報であり、診断や医療助言ではありません。"
    )

    private val chineseStrings = englishStrings.copy(
        tabExplore = "实验室",
        tabAtlas = "图谱",
        tabLab = "实验",
        tabQuiz = "学习",
        tabAiTutor = "AI导师",
        modeHeart3d = "心脏 3D",
        modeBody3d = "全身 3D",
        modeFemale3d = "女性盆腔",
        xrayMode = "透视",
        cutawayMode = "瓣膜",
        bloodFlow = "血流",
        labelsToggle = "标注",
        explodeView = "拆解",
        resetCamera = "重置",
        isolateStructure = "单独",
        showAll = "全部",
        focusIn3d = "在3D中查看",
        localizedNameLabel = "中文名称",
        searchHint = "搜索器官、骨骼、肌肉或拉丁名称...",
        allCategories = "全部",
        dissectionLabel = "逐层解剖",
        cutPlaneLabel = "剖面",
        simulationsLabel = "生理模拟",
        askAiLabel = "问AI",
        bookmarkLabel = "收藏",
        bookmarkedLabel = "已收藏",
        aiDisclaimer = "仅用于医学教育，不构成医疗诊断或治疗建议。"
    )

    private val spanishStrings = englishStrings.copy(
        tabExplore = "Estudio",
        tabAtlas = "Atlas",
        tabQuiz = "Aprender",
        tabAiTutor = "Tutor IA",
        modeHeart3d = "Corazón 3D",
        modeBody3d = "Cuerpo 3D",
        modeFemale3d = "Pelvis F",
        xrayMode = "Rayos X",
        cutawayMode = "Válvulas",
        bloodFlow = "Flujo",
        labelsToggle = "Etiquetas",
        explodeView = "Explotar",
        resetCamera = "Reiniciar",
        isolateStructure = "Aislar",
        localizedNameLabel = "Nombre en Español",
        dissectionLabel = "Disecar",
        cutPlaneLabel = "Corte",
        simulationsLabel = "Fisio",
        askAiLabel = "Preguntar IA",
        aiDisclaimer = "Solo fines educativos anatómicos; no sustituye consejo médico."
    )

    private val frenchStrings = englishStrings.copy(
        tabExplore = "Studio",
        tabAtlas = "Atlas",
        tabQuiz = "Étudier",
        tabAiTutor = "Tuteur IA",
        modeHeart3d = "Cœur 3D",
        modeBody3d = "Corps 3D",
        modeFemale3d = "Bassin F",
        xrayMode = "Rayons X",
        cutawayMode = "Valves",
        bloodFlow = "Flux",
        labelsToggle = "Libellés",
        explodeView = "Éclaté",
        resetCamera = "Réinitialiser",
        isolateStructure = "Isoler",
        localizedNameLabel = "Nom en Français",
        dissectionLabel = "Disséquer",
        cutPlaneLabel = "Coupe",
        simulationsLabel = "Physio",
        askAiLabel = "IA",
        aiDisclaimer = "Contenu éducatif uniquement — ne constitue pas un avis médical."
    )

    private val germanStrings = englishStrings.copy(
        tabExplore = "Studio",
        tabAtlas = "Atlas",
        tabQuiz = "Lernen",
        tabAiTutor = "KI-Tutor",
        modeHeart3d = "Herz 3D",
        modeBody3d = "Körper 3D",
        modeFemale3d = "Becken W",
        xrayMode = "Röntgen",
        cutawayMode = "Klappen",
        bloodFlow = "Fluss",
        labelsToggle = "Namen",
        explodeView = "Explodieren",
        resetCamera = "Reset",
        isolateStructure = "Isolieren",
        localizedNameLabel = "Deutscher Name",
        dissectionLabel = "Sektion",
        cutPlaneLabel = "Schnitt",
        simulationsLabel = "Physio",
        askAiLabel = "KI fragen",
        aiDisclaimer = "Nur zu medizinischen Bildungszwecken — keine Diagnose."
    )
}
