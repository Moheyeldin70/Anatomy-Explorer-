package com.example.render3d

import com.example.model.BodySystem
import kotlin.math.cos
import kotlin.math.sin

object BodyOrgansBuilder {

    fun buildVisceralAndNeuroVascularParts(): List<MeshPart> {
        val parts = ArrayList<MeshPart>()

        // 1. Heart inside thorax (slightly left = +X)
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0.055f, 0.74f, 0.075f),
                rx = 0.095f, ry = 0.125f, rz = 0.095f,
                rotZ = 0.35f,
                deform = { _, v, p ->
                    val taper = 1f - 0.45f * (v * v)
                    Vec3(p.x * taper + 0.03f * v, p.y, p.z * taper)
                }
            )
            // Aortic arch mini
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.04f, 0.84f, 0.07f), 0.025f),
                    SplineNode(Vec3(0.00f, 0.94f, 0.05f), 0.024f),
                    SplineNode(Vec3(0.03f, 0.88f, -0.03f), 0.022f)
                ),
                radialSegments = 10
            )
        }.build(
            structureId = "org_heart",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.84f, 0.16f, 0.24f),
            shininess = 46f,
            specularStrength = 0.6f,
            isHeartbeatChamber = true,
            beatAmplitude = 0.07f,
            explodeOffset = Vec3(0f, 0f, 0.34f)
        )

        // 2. Systemic Arterial & Venous Tree
        parts += MeshAccumulator().apply {
            // Descending Aorta + Iliac/Femoral arteries (Red)
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.02f, 0.88f, -0.02f), 0.024f),
                    SplineNode(Vec3(0.01f, 0.56f, -0.02f), 0.022f),
                    SplineNode(Vec3(0.01f, 0.22f, -0.01f), 0.019f)
                ),
                radialSegments = 10
            )
            for (side in listOf(-1f, 1f)) {
                // Iliac -> Femoral artery
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(0.01f, 0.22f, -0.01f), 0.015f),
                        SplineNode(Vec3(side * 0.15f, 0.02f, 0.02f), 0.013f),
                        SplineNode(Vec3(side * 0.20f, -0.50f, 0.04f), 0.010f),
                        SplineNode(Vec3(side * 0.20f, -1.25f, 0.00f), 0.007f)
                    ),
                    radialSegments = 8
                )
                // Carotid / Subclavian -> Brachial
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(0.00f, 0.94f, 0.04f), 0.013f),
                        SplineNode(Vec3(side * 0.055f, 1.18f, 0.03f), 0.010f),
                        SplineNode(Vec3(side * 0.065f, 1.38f, 0.01f), 0.008f)
                    ),
                    radialSegments = 8
                )
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(0.00f, 0.94f, 0.03f), 0.013f),
                        SplineNode(Vec3(side * 0.30f, 1.00f, 0.01f), 0.011f),
                        SplineNode(Vec3(side * 0.46f, 0.72f, 0.02f), 0.009f),
                        SplineNode(Vec3(side * 0.58f, 0.18f, 0.06f), 0.007f)
                    ),
                    radialSegments = 8
                )
            }
            // Vena Cava running slightly right (-X)
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.045f, 0.96f, 0.02f), 0.020f),
                    SplineNode(Vec3(-0.045f, 0.62f, 0.00f), 0.022f),
                    SplineNode(Vec3(-0.045f, 0.22f, -0.02f), 0.021f)
                ),
                radialSegments = 10
            )
        }.build(
            structureId = "org_vessels",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.24f, 0.58f, 0.88f),
            shininess = 40f,
            explodeOffset = Vec3(0f, 0f, 0.22f)
        )

        // 3. Brain (Cerebrum + Cerebellum)
        parts += MeshAccumulator().apply {
            for (side in listOf(-1f, 1f)) {
                addEllipsoid(
                    center = Vec3(side * 0.055f, 1.53f, 0.0f),
                    rx = 0.062f, ry = 0.10f, rz = 0.125f,
                    stacks = 18, slices = 20,
                    deform = { u, v, p ->
                        val gyri = 1f + 0.035f * sin(u * 28f) * cos(v * 20f)
                        Vec3(p.x * gyri, p.y * gyri, p.z * gyri)
                    }
                )
            }
            // Cerebellum
            addEllipsoid(center = Vec3(0f, 1.40f, -0.075f), rx = 0.085f, ry = 0.045f, rz = 0.055f)
            // Brainstem
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0f, 1.44f, -0.01f), 0.022f),
                    SplineNode(Vec3(0f, 1.32f, -0.04f), 0.016f)
                ),
                radialSegments = 10
            )
        }.build(
            structureId = "org_brain",
            system = BodySystem.NERVOUS,
            colorRgb = Triple(0.95f, 0.76f, 0.56f),
            shininess = 30f,
            explodeOffset = Vec3(0f, 0.34f, 0f)
        )

        // 4. Spinal Cord & Major Nerves
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0f, 1.32f, -0.04f), 0.015f),
                    SplineNode(Vec3(0f, 0.90f, -0.10f), 0.014f),
                    SplineNode(Vec3(0f, 0.42f, -0.08f), 0.013f),
                    SplineNode(Vec3(0f, 0.12f, -0.07f), 0.010f)
                ),
                radialSegments = 10
            )
            // Sciatic & Brachial nerve trunks
            for (side in listOf(-1f, 1f)) {
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.02f, 1.05f, -0.06f), 0.008f),
                        SplineNode(Vec3(side * 0.34f, 0.96f, -0.02f), 0.007f),
                        SplineNode(Vec3(side * 0.48f, 0.52f, 0.00f), 0.006f)
                    ),
                    radialSegments = 8
                )
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.03f, 0.08f, -0.06f), 0.010f),
                        SplineNode(Vec3(side * 0.18f, -0.08f, -0.04f), 0.009f),
                        SplineNode(Vec3(side * 0.22f, -0.78f, -0.03f), 0.007f),
                        SplineNode(Vec3(side * 0.21f, -1.35f, -0.03f), 0.005f)
                    ),
                    radialSegments = 8
                )
            }
        }.build(
            structureId = "org_spinal_cord",
            system = BodySystem.NERVOUS,
            colorRgb = Triple(0.98f, 0.80f, 0.22f),
            shininess = 32f,
            explodeOffset = Vec3(0f, 0f, -0.30f)
        )

        // 5. Trachea & Bronchi
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0f, 1.22f, 0.04f), 0.026f),
                    SplineNode(Vec3(0f, 1.02f, 0.04f), 0.023f),
                    SplineNode(Vec3(0f, 0.88f, 0.02f), 0.022f)
                ),
                radialSegments = 12
            )
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0f, 0.88f, 0.02f), 0.020f),
                    SplineNode(Vec3(-0.15f, 0.80f, 0.01f), 0.016f)
                ),
                radialSegments = 10
            )
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0f, 0.88f, 0.02f), 0.019f),
                    SplineNode(Vec3(0.16f, 0.79f, 0.01f), 0.015f)
                ),
                radialSegments = 10
            )
        }.build(
            structureId = "org_trachea",
            system = BodySystem.RESPIRATORY,
            colorRgb = Triple(0.30f, 0.84f, 0.78f),
            shininess = 34f,
            explodeOffset = Vec3(0f, 0f, 0.16f)
        )

        // 6. Right Lung (-X)
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(-0.16f, 0.78f, 0.01f),
                rx = 0.125f, ry = 0.22f, rz = 0.135f,
                stacks = 20, slices = 22,
                deform = { _, v, p ->
                    val apexTaper = 0.55f + 0.45f * sin(v * 2.2f)
                    Vec3(p.x * apexTaper, p.y, p.z * apexTaper)
                }
            )
        }.build(
            structureId = "org_lung_r",
            system = BodySystem.RESPIRATORY,
            colorRgb = Triple(0.86f, 0.54f, 0.58f),
            shininess = 24f,
            explodeOffset = Vec3(-0.26f, 0f, 0f)
        )

        // 7. Left Lung (+X, narrower for heart cardiac notch)
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0.17f, 0.78f, 0.01f),
                rx = 0.11f, ry = 0.22f, rz = 0.13f,
                stacks = 20, slices = 22,
                deform = { _, v, p ->
                    val apexTaper = 0.55f + 0.45f * sin(v * 2.2f)
                    val notch = if (p.x < -0.02f && v > 0.45f) 0.55f else 1f
                    Vec3(p.x * apexTaper * notch, p.y, p.z * apexTaper)
                }
            )
        }.build(
            structureId = "org_lung_l",
            system = BodySystem.RESPIRATORY,
            colorRgb = Triple(0.84f, 0.50f, 0.56f),
            shininess = 24f,
            explodeOffset = Vec3(0.26f, 0f, 0f)
        )

        // 8. Diaphragm
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0f, 0.56f, 0.02f),
                rx = 0.25f, ry = 0.055f, rz = 0.14f,
                deform = { _, _, p ->
                    val dome = if (p.y > 0f) 1.25f else 0.45f
                    Vec3(p.x, p.y * dome, p.z)
                }
            )
        }.build(
            structureId = "org_diaphragm",
            system = BodySystem.RESPIRATORY,
            colorRgb = Triple(0.70f, 0.34f, 0.42f),
            explodeOffset = Vec3(0f, 0f, 0.20f)
        )

        // 9. Liver (Wedge tucked under right hemidiaphragm, -X)
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(-0.11f, 0.45f, 0.05f),
                rx = 0.145f, ry = 0.095f, rz = 0.10f,
                rotZ = 0.22f,
                deform = { _, _, p ->
                    val taperLeft = if (p.x > 0f) 1f - (p.x / 0.18f) * 0.45f else 1f
                    Vec3(p.x, p.y * taperLeft, p.z)
                }
            )
        }.build(
            structureId = "org_liver",
            system = BodySystem.DIGESTIVE,
            colorRgb = Triple(0.55f, 0.20f, 0.18f),
            shininess = 48f,
            specularStrength = 0.58f,
            explodeOffset = Vec3(-0.22f, 0f, 0.20f)
        )

        // 10. Stomach (J-sac on left, +X)
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.03f, 0.52f, 0.02f), 0.024f),
                    SplineNode(Vec3(0.14f, 0.47f, 0.05f), 0.068f),
                    SplineNode(Vec3(0.16f, 0.38f, 0.07f), 0.062f),
                    SplineNode(Vec3(0.07f, 0.35f, 0.07f), 0.042f),
                    SplineNode(Vec3(0.00f, 0.37f, 0.05f), 0.024f)
                ),
                radialSegments = 14
            )
        }.build(
            structureId = "org_stomach",
            system = BodySystem.DIGESTIVE,
            colorRgb = Triple(0.84f, 0.48f, 0.42f),
            shininess = 36f,
            explodeOffset = Vec3(0.20f, 0f, 0.22f)
        )

        // 11. Small & Large Intestines
        parts += MeshAccumulator().apply {
            // Colon frame (Ascending -> Transverse -> Descending -> Sigmoid)
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.15f, 0.08f, 0.05f), 0.042f),
                    SplineNode(Vec3(-0.16f, 0.30f, 0.04f), 0.040f),
                    SplineNode(Vec3(0.00f, 0.32f, 0.09f), 0.038f),
                    SplineNode(Vec3(0.16f, 0.30f, 0.04f), 0.038f),
                    SplineNode(Vec3(0.15f, 0.08f, 0.04f), 0.038f),
                    SplineNode(Vec3(0.02f, 0.02f, 0.01f), 0.036f)
                ),
                radialSegments = 12
            )
            // Coiled Small Intestine loops inside frame
            val smallNodes = ArrayList<SplineNode>()
            for (k in 0..10) {
                val t = k / 10f
                val x = sin(t * 14f) * 0.095f
                val y = 0.26f - t * 0.18f
                val z = 0.075f + cos(t * 12f) * 0.025f
                smallNodes += SplineNode(Vec3(x, y, z), 0.025f)
            }
            addSplineTube(smallNodes, subdivisionsPerSegment = 4, radialSegments = 10)
        }.build(
            structureId = "org_intestines",
            system = BodySystem.DIGESTIVE,
            colorRgb = Triple(0.86f, 0.62f, 0.56f),
            shininess = 30f,
            explodeOffset = Vec3(0f, 0f, 0.28f)
        )

        // 12. Kidneys + Ureters
        parts += MeshAccumulator().apply {
            // Right kidney slightly lower than left
            addEllipsoid(center = Vec3(-0.11f, 0.33f, -0.05f), rx = 0.042f, ry = 0.068f, rz = 0.034f, rotZ = 0.14f)
            addEllipsoid(center = Vec3(0.11f, 0.36f, -0.05f), rx = 0.042f, ry = 0.068f, rz = 0.034f, rotZ = -0.14f)
            for (side in listOf(-1f, 1f)) {
                addSplineTube(
                    nodes = listOf(
                        SplineNode(Vec3(side * 0.09f, 0.31f, -0.04f), 0.008f),
                        SplineNode(Vec3(side * 0.06f, 0.14f, -0.02f), 0.007f),
                        SplineNode(Vec3(side * 0.03f, -0.01f, 0.03f), 0.007f)
                    ),
                    radialSegments = 8
                )
            }
        }.build(
            structureId = "org_kidneys",
            system = BodySystem.URINARY,
            colorRgb = Triple(0.62f, 0.26f, 0.44f),
            shininess = 42f,
            explodeOffset = Vec3(0.16f, 0f, -0.20f)
        )

        return parts
    }
}
