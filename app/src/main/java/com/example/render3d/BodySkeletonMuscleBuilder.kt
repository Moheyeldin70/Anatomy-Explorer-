package com.example.render3d

import com.example.model.BodySystem
import kotlin.math.cos
import kotlin.math.sin

object BodySkeletonMuscleBuilder {

    private val boneColor = Triple(0.89f, 0.87f, 0.80f)
    private val cartilageColor = Triple(0.74f, 0.81f, 0.84f)
    private val muscleColor = Triple(0.76f, 0.25f, 0.29f)
    private val deepMuscleColor = Triple(0.68f, 0.21f, 0.26f)

    fun buildSkeletalParts(): List<MeshPart> {
        val parts = ArrayList<MeshPart>()

        // 1. Cranium
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0f, 1.50f, 0.0f),
                rx = 0.145f, ry = 0.175f, rz = 0.17f,
                stacks = 20, slices = 24,
                deform = { _, v, p ->
                    val faceNarrow = if (p.z > 0f && v > 0.45f) 0.78f else 1f
                    val brow = if (p.z > 0.08f && v in 0.40f..0.55f) 1.07f else 1f
                    Vec3(p.x * faceNarrow, p.y, p.z * brow)
                }
            )
            // Zygomatic arches
            addEllipsoid(center = Vec3(0.085f, 1.40f, 0.09f), rx = 0.045f, ry = 0.032f, rz = 0.055f)
            addEllipsoid(center = Vec3(-0.085f, 1.40f, 0.09f), rx = 0.045f, ry = 0.032f, rz = 0.055f)
        }.build(
            structureId = "bone_cranium",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            shininess = 24f,
            specularStrength = 0.35f,
            explodeOffset = Vec3(0f, 0.25f, 0f)
        )

        // 2. Mandible
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.095f, 1.38f, 0.02f), 0.024f),
                    SplineNode(Vec3(-0.088f, 1.32f, 0.06f), 0.026f),
                    SplineNode(Vec3(0f, 1.30f, 0.135f), 0.028f),
                    SplineNode(Vec3(0.088f, 1.32f, 0.06f), 0.026f),
                    SplineNode(Vec3(0.095f, 1.38f, 0.02f), 0.024f)
                ),
                radialSegments = 10
            )
        }.build(
            structureId = "bone_mandible",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            shininess = 24f,
            explodeOffset = Vec3(0f, 0.16f, 0.12f)
        )

        // 3. Vertebral Column (Spine)
        parts += MeshAccumulator().apply {
            for (i in 0 until 22) {
                val t = i / 21f
                val y = 1.24f - t * 1.14f
                // S-curve: cervical lordosis, thoracic kyphosis, lumbar lordosis
                val zCurve = when {
                    t < 0.24f -> -0.05f + sin(t / 0.24f * 3.14f) * 0.03f
                    t < 0.72f -> -0.06f - sin((t - 0.24f) / 0.48f * 3.14f) * 0.08f
                    else -> -0.06f + sin((t - 0.72f) / 0.28f * 3.14f) * 0.05f
                }
                val r = 0.035f + t * 0.026f
                addEllipsoid(
                    center = Vec3(0f, y, zCurve),
                    rx = r * 1.15f, ry = 0.024f, rz = r,
                    stacks = 8, slices = 12
                )
                // Spinous process posteriorly
                addEllipsoid(
                    center = Vec3(0f, y - 0.008f, zCurve - r - 0.025f),
                    rx = 0.012f, ry = 0.015f, rz = 0.032f,
                    stacks = 6, slices = 8
                )
            }
        }.build(
            structureId = "bone_spine",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            shininess = 22f,
            explodeOffset = Vec3(0f, 0f, -0.26f)
        )

        // 4. Clavicles
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.035f, 1.04f, 0.145f), 0.020f),
                        SplineNode(Vec3(side * 0.16f, 1.07f, 0.15f), 0.018f),
                        SplineNode(Vec3(side * 0.30f, 1.08f, 0.07f), 0.019f),
                        SplineNode(Vec3(side * 0.40f, 1.06f, 0.01f), 0.022f)
                    ),
                    radialSegments = 10
                )
            }
        }.build(
            structureId = "bone_clavicle",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0f, 0.14f, 0.12f)
        )

        // 5. Sternum
        parts += MeshAccumulator().apply {
            addEllipsoid(center = Vec3(0f, 0.98f, 0.165f), rx = 0.055f, ry = 0.05f, rz = 0.020f)
            addEllipsoid(center = Vec3(0f, 0.80f, 0.185f), rx = 0.038f, ry = 0.15f, rz = 0.018f)
            addEllipsoid(center = Vec3(0f, 0.62f, 0.175f), rx = 0.018f, ry = 0.04f, rz = 0.014f)
        }.build(
            structureId = "bone_sternum",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0f, 0f, 0.28f)
        )

        // 6. Rib Cage (10 curved pairs + 2 floating pairs)
        parts += MeshAccumulator().apply {
            for (i in 0 until 10) {
                val t = i / 9f
                val yBack = 1.02f - t * 0.42f
                val yFront = 0.98f - t * 0.42f
                val width = 0.15f + sin(t * 2.5f + 0.3f) * 0.16f
                val depth = 0.14f + sin(t * 2.4f + 0.3f) * 0.06f
                for (side in listOf(-1f, 1f)) {
                    val nodes = ArrayList<SplineNode>()
                    nodes += SplineNode(Vec3(side * 0.04f, yBack, -0.10f), 0.013f)
                    nodes += SplineNode(Vec3(side * width * 0.72f, yBack - 0.02f, -0.09f), 0.013f)
                    nodes += SplineNode(Vec3(side * width, (yBack + yFront) * 0.5f - 0.02f, 0.03f), 0.014f)
                    if (i < 7) {
                        nodes += SplineNode(Vec3(side * width * 0.60f, yFront - 0.02f, depth), 0.013f)
                        nodes += SplineNode(Vec3(side * 0.035f, yFront, 0.175f), 0.012f)
                    } else {
                        nodes += SplineNode(Vec3(side * width * 0.68f, yFront, depth * 0.85f), 0.011f)
                    }
                    addSplineTube(nodes, subdivisionsPerSegment = 4, radialSegments = 8)
                }
            }
        }.build(
            structureId = "bone_ribs",
            system = BodySystem.SKELETAL,
            colorRgb = cartilageColor,
            shininess = 26f,
            explodeOffset = Vec3(-0.14f, 0f, 0.16f)
        )

        // 7. Scapulae
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.25f, 0.88f, -0.14f),
                    rx = 0.11f, ry = 0.16f, rz = 0.026f,
                    rotY = side * -0.25f, rotZ = side * 0.15f,
                    deform = { _, v, p ->
                        val taper = 1f - 0.65f * v
                        Vec3(p.x * taper, p.y, p.z)
                    }
                )
            }
        }.build(
            structureId = "bone_scapula",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(-0.14f, 0f, -0.22f)
        )

        // 8. Humeri (Left & Right)
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.42f, 1.00f, 0.00f), 0.044f),
                        SplineNode(Vec3(side * 0.45f, 0.86f, 0.00f), 0.030f),
                        SplineNode(Vec3(side * 0.49f, 0.62f, 0.01f), 0.028f),
                        SplineNode(Vec3(side * 0.52f, 0.44f, 0.02f), 0.040f)
                    ),
                    radialSegments = 12
                )
            }
        }.build(
            structureId = "bone_humerus",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0.24f, 0f, 0f)
        )

        // 9. Radius & Ulna (Forearms)
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                // Radius (lateral)
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.54f, 0.42f, 0.02f), 0.022f),
                        SplineNode(Vec3(side * 0.59f, 0.22f, 0.05f), 0.018f),
                        SplineNode(Vec3(side * 0.64f, 0.04f, 0.08f), 0.024f)
                    ),
                    radialSegments = 10
                )
                // Ulna (medial)
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.50f, 0.43f, 0.00f), 0.024f),
                        SplineNode(Vec3(side * 0.55f, 0.22f, 0.03f), 0.018f),
                        SplineNode(Vec3(side * 0.60f, 0.04f, 0.06f), 0.017f)
                    ),
                    radialSegments = 10
                )
            }
        }.build(
            structureId = "bone_forearm",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0.28f, 0f, 0f)
        )

        // 10. Pelvis
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                // Iliac wing
                addEllipsoid(
                    center = Vec3(side * 0.19f, 0.12f, 0.00f),
                    rx = 0.13f, ry = 0.16f, rz = 0.11f,
                    rotY = side * 0.35f, rotZ = side * -0.25f
                )
                // Ischiopubic arch
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.18f, 0.02f, -0.02f), 0.036f),
                        SplineNode(Vec3(side * 0.14f, -0.08f, 0.02f), 0.028f),
                        SplineNode(Vec3(side * 0.02f, -0.04f, 0.10f), 0.030f)
                    ),
                    radialSegments = 10
                )
            }
            // Sacrum
            addEllipsoid(
                center = Vec3(0f, 0.07f, -0.10f),
                rx = 0.085f, ry = 0.11f, rz = 0.045f
            )
        }.build(
            structureId = "bone_pelvis",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0f, 0f, 0.14f)
        )

        // 11. Femurs
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                // Femoral head + neck + shaft + condyles
                addEllipsoid(center = Vec3(side * 0.20f, -0.04f, 0.01f), rx = 0.048f, ry = 0.048f, rz = 0.048f)
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.20f, -0.04f, 0.01f), 0.034f),
                        SplineNode(Vec3(side * 0.27f, -0.12f, 0.01f), 0.042f),
                        SplineNode(Vec3(side * 0.24f, -0.46f, 0.02f), 0.036f),
                        SplineNode(Vec3(side * 0.22f, -0.80f, 0.02f), 0.055f)
                    ),
                    radialSegments = 12
                )
            }
        }.build(
            structureId = "bone_femur",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0.16f, 0f, 0f)
        )

        // 12. Patellae
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.22f, -0.84f, 0.085f),
                    rx = 0.036f, ry = 0.038f, rz = 0.022f
                )
            }
        }.build(
            structureId = "bone_patella",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0.12f, 0f, 0.16f)
        )

        // 13. Tibia & Fibula
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                // Tibia (medial, thick)
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.21f, -0.89f, 0.02f), 0.052f),
                        SplineNode(Vec3(side * 0.20f, -1.20f, 0.02f), 0.033f),
                        SplineNode(Vec3(side * 0.19f, -1.52f, 0.01f), 0.042f)
                    ),
                    radialSegments = 12
                )
                // Fibula (lateral, slender)
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.26f, -0.92f, -0.01f), 0.020f),
                        SplineNode(Vec3(side * 0.25f, -1.22f, -0.02f), 0.015f),
                        SplineNode(Vec3(side * 0.24f, -1.53f, -0.01f), 0.020f)
                    ),
                    radialSegments = 10
                )
            }
        }.build(
            structureId = "bone_tibia",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0.14f, 0f, 0f)
        )

        // 14. Hand & Foot Skeletons
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                // Hand
                addEllipsoid(
                    center = Vec3(side * 0.65f, -0.06f, 0.08f),
                    rx = 0.042f, ry = 0.09f, rz = 0.024f,
                    rotZ = side * 0.15f
                )
                // Foot
                addEllipsoid(
                    center = Vec3(side * 0.21f, -1.61f, 0.07f),
                    rx = 0.055f, ry = 0.036f, rz = 0.14f
                )
            }
        }.build(
            structureId = "bone_hand_foot",
            system = BodySystem.SKELETAL,
            colorRgb = boneColor,
            explodeOffset = Vec3(0.30f, 0f, 0f)
        )

        return parts
    }

    fun buildMuscularParts(): List<MeshPart> {
        val parts = ArrayList<MeshPart>()

        // 1. Sternocleidomastoid
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.025f, 1.05f, 0.13f), 0.024f),
                        SplineNode(Vec3(side * 0.075f, 1.18f, 0.07f), 0.028f),
                        SplineNode(Vec3(side * 0.11f, 1.32f, -0.02f), 0.022f)
                    ),
                    radialSegments = 10
                )
            }
        }.build(
            structureId = "mus_scm",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            shininess = 20f,
            explodeOffset = Vec3(-0.10f, 0f, 0.14f)
        )

        // 2. Deltoids
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.44f, 0.97f, 0.01f),
                    rx = 0.088f, ry = 0.13f, rz = 0.095f,
                    rotZ = side * -0.18f,
                    deform = { _, v, p ->
                        val taper = 1f - 0.55f * (v * v)
                        Vec3(p.x * taper, p.y, p.z * taper)
                    }
                )
            }
        }.build(
            structureId = "mus_deltoid",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            explodeOffset = Vec3(-0.26f, 0.10f, 0f)
        )

        // 3. Pectoralis Major
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.17f, 0.88f, 0.19f),
                    rx = 0.155f, ry = 0.125f, rz = 0.055f,
                    rotY = side * -0.22f,
                    deform = { _, v, p ->
                        val lower = if (v > 0.6f) 0.88f else 1f
                        Vec3(p.x * lower, p.y, p.z)
                    }
                )
            }
        }.build(
            structureId = "mus_pectoralis",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            explodeOffset = Vec3(-0.12f, 0f, 0.28f)
        )

        // 4. Rectus Abdominis (segmented pairs)
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                val ys = listOf(0.58f, 0.45f, 0.32f, 0.18f)
                for ((idx, y) in ys.withIndex()) {
                    addEllipsoid(
                        center = Vec3(side * 0.068f, y, 0.185f - idx * 0.008f),
                        rx = 0.056f, ry = 0.058f, rz = 0.036f
                    )
                }
            }
        }.build(
            structureId = "mus_abs",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            explodeOffset = Vec3(0f, 0f, 0.28f)
        )

        // 5. External Obliques
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.21f, 0.36f, 0.06f),
                    rx = 0.075f, ry = 0.21f, rz = 0.12f,
                    rotZ = side * -0.10f
                )
            }
        }.build(
            structureId = "mus_oblique",
            system = BodySystem.MUSCULAR,
            colorRgb = deepMuscleColor,
            explodeOffset = Vec3(-0.22f, 0f, 0.18f)
        )

        // 6. Biceps Brachii
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.49f, 0.70f, 0.055f),
                    rx = 0.048f, ry = 0.16f, rz = 0.054f,
                    rotZ = side * 0.08f
                )
            }
        }.build(
            structureId = "mus_biceps",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            explodeOffset = Vec3(-0.28f, 0f, 0.14f)
        )

        // 7. Triceps Brachii
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.49f, 0.70f, -0.055f),
                    rx = 0.052f, ry = 0.17f, rz = 0.056f,
                    rotZ = side * 0.08f
                )
            }
        }.build(
            structureId = "mus_triceps",
            system = BodySystem.MUSCULAR,
            colorRgb = deepMuscleColor,
            explodeOffset = Vec3(0.28f, 0f, -0.14f)
        )

        // 8. Quadriceps Femoris
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.24f, -0.44f, 0.07f),
                    rx = 0.095f, ry = 0.30f, rz = 0.095f,
                    rotZ = side * -0.04f,
                    deform = { _, v, p ->
                        val taper = 1f - 0.32f * v
                        Vec3(p.x * taper, p.y, p.z * taper)
                    }
                )
            }
        }.build(
            structureId = "mus_quads",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            explodeOffset = Vec3(-0.18f, 0f, 0.20f)
        )

        // 9. Gastrocnemius (Calf)
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.21f, -1.12f, -0.065f),
                    rx = 0.068f, ry = 0.18f, rz = 0.068f,
                    deform = { _, v, p ->
                        val taper = 1f - 0.45f * v
                        Vec3(p.x * taper, p.y, p.z * taper)
                    }
                )
            }
        }.build(
            structureId = "mus_gastroc",
            system = BodySystem.MUSCULAR,
            colorRgb = deepMuscleColor,
            explodeOffset = Vec3(-0.14f, 0f, -0.20f)
        )

        // 10. Tibialis Anterior
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.23f, -1.18f, 0.058f),
                    rx = 0.036f, ry = 0.18f, rz = 0.042f,
                    deform = { _, v, p ->
                        val taper = 1f - 0.50f * v
                        Vec3(p.x * taper, p.y, p.z * taper)
                    }
                )
            }
        }.build(
            structureId = "mus_tibialis",
            system = BodySystem.MUSCULAR,
            colorRgb = muscleColor,
            explodeOffset = Vec3(-0.14f, 0f, 0.18f)
        )

        return parts
    }
}
