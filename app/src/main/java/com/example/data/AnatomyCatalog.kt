package com.example.data

import android.content.Context
import com.example.model.AnatomicalName
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.BodySystem
import com.example.model.LocalizedText
import com.example.model.ModelFidelityTier
import com.example.model.StructureCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.util.Locale

data class GlbManifestNodeEntry(
    val organId: String,
    val englishName: String,
    val latinName: String,
    val system: BodySystem,
    val packFile: String,
    val nodeName: String,
    val hierarchyPath: String
)

object AnatomyCatalog {
    val allStructures: List<AnatomyStructure> =
        HeartCatalogData.structures +
            BodyCatalogData.structures +
            ExpandedCatalogDataPart1.structures +
            ExpandedCatalogDataPart2.structures

    val heartStructures: List<AnatomyStructure> = HeartCatalogData.structures
    val bodyStructures: List<AnatomyStructure> =
        BodyCatalogData.structures +
            ExpandedCatalogDataPart1.structures +
            ExpandedCatalogDataPart2.structures

    @Volatile
    var glbManifestIndex: List<GlbManifestNodeEntry> = emptyList()
        private set

    fun forScene(mode: AnatomySceneMode): List<AnatomyStructure> = when (mode) {
        AnatomySceneMode.HEART_3D -> heartStructures
        AnatomySceneMode.BODY_3D -> bodyStructures
        AnatomySceneMode.FEMALE_PELVIS_3D -> bodyStructures.filter {
            it.sceneMode == AnatomySceneMode.FEMALE_PELVIS_3D ||
                it.system in setOf(BodySystem.REPRODUCTIVE, BodySystem.CARDIOVASCULAR, BodySystem.URINARY, BodySystem.INTEGUMENTARY, BodySystem.SKELETAL)
        }
    }

    fun findById(id: String?): AnatomyStructure? =
        if (id == null) null else allStructures.firstOrNull { it.id == id }

    fun findBestMatchForGlbNode(
        rawNodeName: String,
        preferredSystem: BodySystem? = null
    ): AnatomyStructure? {
        val clean = rawNodeName
            .removePrefix("VH_F_")
            .replace('_', ' ')
            .replace(".l", "")
            .replace(".r", "")
            .replace("(", "")
            .replace(")", "")
            .trim()
            .lowercase(Locale.ROOT)
        if (clean.isBlank()) return null

        // 1. Exact glbNodeHints match
        allStructures.firstOrNull { s ->
            (preferredSystem == null || s.system == preferredSystem) &&
                s.glbNodeHints.any { hint -> clean.contains(hint.lowercase(Locale.ROOT)) }
        }?.let { return it }

        // 2. Fallback keyword/English name match
        val tokens = clean.split(' ', '-').filter { it.length >= 4 }
        return allStructures.firstOrNull { s ->
            val en = s.name.english.lowercase(Locale.ROOT)
            val la = s.name.latin.lowercase(Locale.ROOT)
            en.contains(clean) || clean.contains(en) ||
                tokens.any { t -> en.contains(t) || la.contains(t) || s.synonyms.any { syn -> syn.contains(t) } }
        }
    }

    suspend fun loadManifestIndex(context: Context) = withContext(Dispatchers.IO) {
        if (glbManifestIndex.isNotEmpty()) return@withContext
        val entries = ArrayList<GlbManifestNodeEntry>()
        parseManifest(context, "models/manifest.json", entries)
        parseManifest(context, "models/manifest_female.json", entries)
        glbManifestIndex = entries
    }

    private fun parseManifest(
        context: Context,
        assetPath: String,
        out: MutableList<GlbManifestNodeEntry>
    ) {
        try {
            val raw = context.assets.open(assetPath).bufferedReader().use { it.readText() }
            val root = JSONObject(raw)
            val organs = root.optJSONArray("organs") ?: return
            for (i in 0 until organs.length()) {
                val obj = organs.getJSONObject(i)
                val sysStr = obj.optString("system", "skeletal")
                val sys = mapManifestSystem(sysStr)
                val pathArr = obj.optJSONArray("path")
                val pathStr = buildString {
                    if (pathArr != null) {
                        for (p in 0 until pathArr.length()) {
                            if (p > 0) append(" > ")
                            append(pathArr.optString(p))
                        }
                    }
                }
                out.add(
                    GlbManifestNodeEntry(
                        organId = obj.optString("organ_id"),
                        englishName = obj.optString("name_en"),
                        latinName = obj.optString("ta2_latin").removePrefix("(").removeSuffix(")"),
                        system = sys,
                        packFile = obj.optString("mesh_file"),
                        nodeName = obj.optString("node"),
                        hierarchyPath = pathStr
                    )
                )
            }
        } catch (_: Exception) {
        }
    }

    private fun mapManifestSystem(sys: String): BodySystem = when (sys.lowercase(Locale.ROOT)) {
        "cardiovascular" -> BodySystem.CARDIOVASCULAR
        "skeletal", "articular" -> BodySystem.SKELETAL
        "muscular" -> BodySystem.MUSCULAR
        "respiratory" -> BodySystem.RESPIRATORY
        "nervous" -> BodySystem.NERVOUS
        "digestive" -> BodySystem.DIGESTIVE
        "renal", "urinary" -> BodySystem.URINARY
        "endocrine" -> BodySystem.ENDOCRINE
        "reproductive" -> BodySystem.REPRODUCTIVE
        "lymphatic" -> BodySystem.LYMPHATIC
        "integumentary" -> BodySystem.INTEGUMENTARY
        else -> BodySystem.SKELETAL
    }

    fun toTemporaryStructure(node: GlbManifestNodeEntry): AnatomyStructure {
        val sceneMode = if (node.packFile.contains("female")) {
            AnatomySceneMode.FEMALE_PELVIS_3D
        } else {
            AnatomySceneMode.BODY_3D
        }
        return AnatomyStructure(
            id = "glb_${node.organId}",
            sceneMode = sceneMode,
            system = node.system,
            category = when (node.system) {
                BodySystem.SKELETAL -> StructureCategory.BONE
                BodySystem.MUSCULAR -> StructureCategory.MUSCLE
                BodySystem.CARDIOVASCULAR -> StructureCategory.VESSEL
                BodySystem.NERVOUS -> StructureCategory.NERVE
                BodySystem.ENDOCRINE -> StructureCategory.GLAND
                BodySystem.LYMPHATIC -> StructureCategory.LYMPH
                BodySystem.INTEGUMENTARY -> StructureCategory.INTEGUMENT
                BodySystem.REPRODUCTIVE -> StructureCategory.REPRODUCTIVE
                else -> StructureCategory.ORGAN
            },
            dissectionLayer = node.system.defaultLayer,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = node.englishName,
                latin = node.latinName.ifBlank { node.englishName },
                arabic = node.englishName,
                japanese = node.englishName,
                chinese = node.englishName,
                spanish = node.englishName,
                french = node.englishName,
                german = node.englishName
            ),
            summary = LocalizedText(
                en = "Anatomical mesh from ${node.packFile} (${node.hierarchyPath.ifBlank { node.system.id }}).",
                ar = "بنية تشريحية ثلاثية الأبعاد ضمن ملف ${node.packFile} (${node.hierarchyPath.ifBlank { node.system.id }}).",
                ja = "${node.packFile} に含まれる解剖学メッシュ (${node.hierarchyPath.ifBlank { node.system.id }})。",
                zh = "来自 ${node.packFile} 的高精度三维解剖结构 (${node.hierarchyPath.ifBlank { node.system.id }})。",
                es = "Estructura anatómica en ${node.packFile}.",
                fr = "Structure anatomique issue de ${node.packFile}.",
                de = "Anatomische 3D-Struktur aus ${node.packFile}."
            ),
            functionNote = LocalizedText(
                en = "Indexed from Terminologia Anatomica 2 / Z-Anatomy & NIH HRA node '${node.nodeName}'. Ask the AI Tutor for detailed clinical breakdown.",
                ar = "مفهرس من أطلس المصطلحات التشريحية ('${node.nodeName}'). اسأل المساعد الذكي للشرح التفصيلي.",
                ja = "TA2準拠ノード '${node.nodeName}' より参照。詳細はAIチューターへ質問できます。",
                zh = "索引自国际解剖学术语节点 '${node.nodeName}'。可使用AI解剖导师进一步解析。",
                es = "Nodo TA2 '${node.nodeName}'. Consulta al tutor IA para detalles.",
                fr = "Nœud TA2 '${node.nodeName}'. Utilisez le tuteur IA pour plus de détails.",
                de = "TA2-Knoten '${node.nodeName}'. Für Details den KI-Tutor fragen."
            ),
            clinicalFact = "Source GLB: ${node.packFile} • Hierarchy: ${node.hierarchyPath.ifBlank { "Primary" }}",
            glbNodeHints = listOf(node.nodeName, node.englishName),
            glbPackId = node.packFile.removeSuffix(".glb"),
            anchorX = 0f,
            anchorY = 0.2f,
            anchorZ = 0f,
            accentHex = 0xFF38BDF8L
        )
    }
}
