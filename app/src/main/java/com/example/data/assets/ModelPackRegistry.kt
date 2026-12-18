package com.example.data.assets

import android.content.Context
import com.example.data.local.AnatomyDao
import com.example.data.local.CachedPackEntity
import com.example.model.AnatomySceneMode
import com.example.model.BodySystem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.nio.ByteBuffer
import java.util.concurrent.TimeUnit

data class GlbPackSpec(
    val id: String,
    val title: String,
    val fileName: String,
    val sceneMode: AnatomySceneMode,
    val systems: Set<BodySystem>,
    val isBundled: Boolean,
    val estimatedSizeMb: Float,
    val license: String,
    val attribution: String,
    val remoteUrl: String? = null
)

object ModelPackRegistry {
    private const val BASE_URL =
        "https://raw.githubusercontent.com/Nurkan1/Anatria-3D/main/public/anatomy/"

    val allPacks: List<GlbPackSpec> = listOf(
        // Bundled Offline Male Atlas Packs (Z-Anatomy / BodyParts3D, CC BY-SA 4.0)
        GlbPackSpec(
            id = "skeletal_male",
            title = "Skeletal System (335 Bones)",
            fileName = "skeletal_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.SKELETAL),
            isBundled = true,
            estimatedSizeMb = 2.8f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "visceral_male",
            title = "Thoracic & Abdominal Viscera (120 Structures)",
            fileName = "visceral_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(
                BodySystem.CARDIOVASCULAR,
                BodySystem.RESPIRATORY,
                BodySystem.DIGESTIVE,
                BodySystem.NERVOUS
            ),
            isBundled = true,
            estimatedSizeMb = 1.7f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "respiratory_male",
            title = "Respiratory Tract & Bronchial Tree (35 Structures)",
            fileName = "respiratory_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.RESPIRATORY),
            isBundled = true,
            estimatedSizeMb = 0.6f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "digestive_male",
            title = "Digestive Tract & Hepatobiliary (75 Structures)",
            fileName = "digestive_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.DIGESTIVE),
            isBundled = true,
            estimatedSizeMb = 0.9f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "endocrine_male",
            title = "Endocrine Glands (Pituitary, Pineal, Thyroid, Adrenals)",
            fileName = "endocrine_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.ENDOCRINE),
            isBundled = true,
            estimatedSizeMb = 0.04f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "renal_male",
            title = "Urinary System (Kidneys, Ureters, Bladder, Urethra)",
            fileName = "renal_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.URINARY),
            isBundled = true,
            estimatedSizeMb = 0.06f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "reproductive_male",
            title = "Male Reproductive Anatomy (14 Structures)",
            fileName = "reproductive_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.REPRODUCTIVE),
            isBundled = true,
            estimatedSizeMb = 0.06f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        GlbPackSpec(
            id = "lymphatic_male",
            title = "Lymphatic & Immune System (163 Nodes & Ducts)",
            fileName = "lymphatic_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.LYMPHATIC),
            isBundled = true,
            estimatedSizeMb = 0.5f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)"
        ),
        // Bundled Offline Female Pelvic Atlas Packs (NIH Human Reference Atlas, CC BY 4.0)
        GlbPackSpec(
            id = "reproductive_female",
            title = "Female Reproductive Anatomy (36 Structures)",
            fileName = "reproductive_female.glb",
            sceneMode = AnatomySceneMode.FEMALE_PELVIS_3D,
            systems = setOf(BodySystem.REPRODUCTIVE),
            isBundled = true,
            estimatedSizeMb = 0.4f,
            license = "CC BY 4.0",
            attribution = "NIH Human Reference Atlas / Visible Human Female"
        ),
        GlbPackSpec(
            id = "cardiovascular_female",
            title = "Female Pelvic & Abdominal Vasculature (60 Vessels)",
            fileName = "cardiovascular_female.glb",
            sceneMode = AnatomySceneMode.FEMALE_PELVIS_3D,
            systems = setOf(BodySystem.CARDIOVASCULAR),
            isBundled = true,
            estimatedSizeMb = 0.4f,
            license = "CC BY 4.0",
            attribution = "NIH Human Reference Atlas / Visible Human Female"
        ),
        // On-Demand Downloadable HD Packs (Cached Offline via Room)
        GlbPackSpec(
            id = "muscular_male",
            title = "HD Muscular System (1,110 Muscles & Tendons)",
            fileName = "muscular_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.MUSCULAR),
            isBundled = false,
            estimatedSizeMb = 11.4f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)",
            remoteUrl = "${BASE_URL}muscular_male.glb"
        ),
        GlbPackSpec(
            id = "nervous_male",
            title = "HD Nervous System (525 Brain, Spinal & Cranial Nerves)",
            fileName = "nervous_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.NERVOUS, BodySystem.SENSORY),
            isBundled = false,
            estimatedSizeMb = 8.1f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)",
            remoteUrl = "${BASE_URL}nervous_male.glb"
        ),
        GlbPackSpec(
            id = "cardiovascular_male",
            title = "HD Cardiovascular Tree (640 Arteries, Veins & Heart)",
            fileName = "cardiovascular_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.CARDIOVASCULAR),
            isBundled = false,
            estimatedSizeMb = 6.9f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)",
            remoteUrl = "${BASE_URL}cardiovascular_male.glb"
        ),
        GlbPackSpec(
            id = "articular_male",
            title = "HD Articular & Ligaments (353 Joints)",
            fileName = "articular_male.glb",
            sceneMode = AnatomySceneMode.BODY_3D,
            systems = setOf(BodySystem.SKELETAL),
            isBundled = false,
            estimatedSizeMb = 1.5f,
            license = "CC BY-SA 4.0",
            attribution = "Z-Anatomy / BodyParts3D (DBCLS)",
            remoteUrl = "${BASE_URL}articular_male.glb"
        ),
        GlbPackSpec(
            id = "integumentary_female",
            title = "HD Integumentary & Subcutaneous Pack",
            fileName = "integumentary_female.glb",
            sceneMode = AnatomySceneMode.FEMALE_PELVIS_3D,
            systems = setOf(BodySystem.INTEGUMENTARY),
            isBundled = false,
            estimatedSizeMb = 2.1f,
            license = "CC BY 4.0",
            attribution = "NIH Human Reference Atlas / Visible Human Female",
            remoteUrl = "${BASE_URL}integumentary_female.glb"
        ),
        GlbPackSpec(
            id = "skeletal_female",
            title = "HD Female Pelvic & Skeletal Reference",
            fileName = "skeletal_female.glb",
            sceneMode = AnatomySceneMode.FEMALE_PELVIS_3D,
            systems = setOf(BodySystem.SKELETAL),
            isBundled = false,
            estimatedSizeMb = 1.3f,
            license = "CC BY 4.0",
            attribution = "NIH Human Reference Atlas / Visible Human Female",
            remoteUrl = "${BASE_URL}skeletal_female.glb"
        )
    )
}

class ModelPackManager(
    private val context: Context,
    private val dao: AnatomyDao
) {
    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    private val packsDir: File
        get() = File(context.filesDir, "anatomy_packs").apply { mkdirs() }

    fun isPackAvailableLocally(pack: GlbPackSpec): Boolean {
        if (pack.isBundled) return true
        val file = File(packsDir, pack.fileName)
        return file.exists() && file.length() > 1024L
    }

    suspend fun loadPackBytes(pack: GlbPackSpec): ByteBuffer? = withContext(Dispatchers.IO) {
        try {
            val bytes = if (pack.isBundled) {
                context.assets.open("models/${pack.fileName}").use { it.readBytes() }
            } else {
                val file = File(packsDir, pack.fileName)
                if (!file.exists()) return@withContext null
                file.readBytes()
            }
            ByteBuffer.allocateDirect(bytes.size).apply {
                put(bytes)
                rewind()
            }
        } catch (_: Exception) {
            null
        }
    }

    suspend fun downloadPack(pack: GlbPackSpec): Result<CachedPackEntity> = withContext(Dispatchers.IO) {
        val url = pack.remoteUrl ?: return@withContext Result.failure(
            IllegalArgumentException("Pack ${pack.id} has no remote URL")
        )
        runCatching {
            val request = Request.Builder()
                .url(url)
                .header("User-Agent", "CorAtlas-3D-Android")
                .build()
            client.newCall(request).execute().use { resp ->
                if (!resp.isSuccessful) {
                    throw IllegalStateException("HTTP ${resp.code} downloading ${pack.fileName}")
                }
                val body = resp.body ?: throw IllegalStateException("Empty body")
                val tmp = File(packsDir, "${pack.fileName}.tmp")
                val dst = File(packsDir, pack.fileName)
                body.byteStream().use { input ->
                    tmp.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }
                if (dst.exists()) dst.delete()
                if (!tmp.renameTo(dst)) {
                    throw IllegalStateException("Failed to finalize ${pack.fileName}")
                }
                val entity = CachedPackEntity(
                    packId = pack.id,
                    fileName = pack.fileName,
                    fileSizeBytes = dst.length(),
                    localPath = dst.absolutePath,
                    license = pack.license,
                    attribution = pack.attribution,
                    downloadedAt = System.currentTimeMillis()
                )
                dao.upsertCachedPack(entity)
                entity
            }
        }
    }

    suspend fun deletePack(pack: GlbPackSpec) = withContext(Dispatchers.IO) {
        val dst = File(packsDir, pack.fileName)
        if (dst.exists()) dst.delete()
        dao.deleteCachedPack(pack.id)
    }
}
