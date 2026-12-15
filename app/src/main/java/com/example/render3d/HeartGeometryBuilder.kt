package com.example.render3d

import com.example.model.BodySystem
import kotlin.math.cos
import kotlin.math.sin

data class FlowPath(
    val points: List<Vec3>,
    val isOxygenated: Boolean
)

object HeartGeometryBuilder {

    fun buildHeartMeshes(): List<MeshPart> {
        val parts = ArrayList<MeshPart>()

        // 1. Left Ventricle (Ventriculus sinister) - muscular cone tapering to left-inferior apex
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0.24f, -0.34f, 0.08f),
                rx = 0.36f, ry = 0.56f, rz = 0.34f,
                stacks = 24, slices = 28,
                rotX = 0.14f, rotZ = 0.32f,
                deform = { _, v, p ->
                    // Taper toward apex (v near 1.0 -> bottom)
                    val apexTaper = 1f - 0.58f * (v * v)
                    val swayX = 0.16f * v * v
                    val swayZ = 0.12f * v
                    Vec3(p.x * apexTaper + swayX, p.y, p.z * apexTaper + swayZ)
                }
            )
        }.build(
            structureId = "heart_lv",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.76f, 0.16f, 0.22f),
            shininess = 42f,
            specularStrength = 0.55f,
            isHeartbeatChamber = true,
            beatPhaseOffset = 0.25f,
            beatAmplitude = 0.075f,
            explodeOffset = Vec3(0.26f, -0.22f, 0.16f)
        )

        // 2. Right Ventricle (Ventriculus dexter) - anterior crescentic chamber
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(-0.20f, -0.24f, 0.22f),
                rx = 0.34f, ry = 0.48f, rz = 0.28f,
                stacks = 22, slices = 26,
                rotX = 0.18f, rotZ = 0.20f,
                deform = { _, v, p ->
                    val taper = 1f - 0.45f * (v * v)
                    val conusLift = if (v < 0.35f) (0.35f - v) * 0.14f else 0f
                    Vec3(p.x * taper + conusLift, p.y, p.z * taper)
                }
            )
        }.build(
            structureId = "heart_rv",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.64f, 0.18f, 0.28f),
            shininess = 38f,
            specularStrength = 0.5f,
            isHeartbeatChamber = true,
            beatPhaseOffset = 0.25f,
            beatAmplitude = 0.07f,
            explodeOffset = Vec3(-0.24f, -0.18f, 0.24f)
        )

        // 3. Right Atrium (Atrium dextrum) + right auricle
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(-0.50f, 0.22f, 0.08f),
                rx = 0.27f, ry = 0.29f, rz = 0.25f,
                stacks = 18, slices = 22
            )
            // Right auricle appendage
            addEllipsoid(
                center = Vec3(-0.34f, 0.36f, 0.25f),
                rx = 0.14f, ry = 0.11f, rz = 0.12f,
                rotZ = -0.4f
            )
        }.build(
            structureId = "heart_ra",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.56f, 0.19f, 0.34f),
            shininess = 34f,
            specularStrength = 0.45f,
            isHeartbeatChamber = true,
            beatPhaseOffset = 0.0f,
            beatAmplitude = 0.06f,
            explodeOffset = Vec3(-0.34f, 0.14f, 0.08f)
        )

        // 4. Left Atrium (Atrium sinistrum) + left auricle
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0.32f, 0.30f, -0.18f),
                rx = 0.28f, ry = 0.24f, rz = 0.23f,
                stacks = 18, slices = 22
            )
            // Left auricle peeking anteriorly
            addEllipsoid(
                center = Vec3(0.42f, 0.26f, 0.10f),
                rx = 0.12f, ry = 0.10f, rz = 0.14f,
                rotY = 0.4f
            )
        }.build(
            structureId = "heart_la",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.72f, 0.20f, 0.27f),
            shininess = 36f,
            specularStrength = 0.48f,
            isHeartbeatChamber = true,
            beatPhaseOffset = 0.0f,
            beatAmplitude = 0.055f,
            explodeOffset = Vec3(0.28f, 0.16f, -0.24f)
        )

        // 5. Aorta & Aortic Arch + 3 Supra-aortic branches + Descending Aorta
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.06f, 0.18f, 0.05f), 0.13f),
                    SplineNode(Vec3(-0.08f, 0.52f, 0.12f), 0.135f),
                    SplineNode(Vec3(-0.06f, 0.84f, 0.06f), 0.125f),
                    SplineNode(Vec3(0.16f, 0.90f, -0.08f), 0.115f),
                    SplineNode(Vec3(0.28f, 0.64f, -0.24f), 0.105f),
                    SplineNode(Vec3(0.18f, 0.05f, -0.34f), 0.095f),
                    SplineNode(Vec3(0.12f, -0.78f, -0.32f), 0.09f)
                ),
                subdivisionsPerSegment = 7,
                radialSegments = 16
            )
            // Brachiocephalic trunk
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.08f, 0.84f, 0.06f), 0.055f),
                    SplineNode(Vec3(-0.18f, 1.06f, 0.04f), 0.048f),
                    SplineNode(Vec3(-0.24f, 1.24f, 0.02f), 0.042f)
                )
            )
            // Left common carotid
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.04f, 0.88f, 0.00f), 0.042f),
                    SplineNode(Vec3(0.05f, 1.12f, 0.01f), 0.036f),
                    SplineNode(Vec3(0.06f, 1.28f, 0.02f), 0.032f)
                )
            )
            // Left subclavian
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.16f, 0.87f, -0.08f), 0.044f),
                    SplineNode(Vec3(0.26f, 1.08f, -0.10f), 0.038f),
                    SplineNode(Vec3(0.36f, 1.22f, -0.12f), 0.034f)
                )
            )
        }.build(
            structureId = "heart_aorta",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.88f, 0.18f, 0.22f),
            shininess = 48f,
            specularStrength = 0.60f,
            explodeOffset = Vec3(0.05f, 0.36f, 0.04f)
        )

        // 6. Pulmonary Trunk & Left/Right Pulmonary Arteries (venous-blue arterial trunk)
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.16f, 0.14f, 0.28f), 0.115f),
                    SplineNode(Vec3(-0.08f, 0.42f, 0.26f), 0.11f),
                    SplineNode(Vec3(0.04f, 0.56f, 0.14f), 0.105f)
                )
            )
            // Left pulmonary artery
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.02f, 0.55f, 0.12f), 0.08f),
                    SplineNode(Vec3(0.32f, 0.54f, 0.00f), 0.072f),
                    SplineNode(Vec3(0.60f, 0.50f, -0.10f), 0.062f)
                )
            )
            // Right pulmonary artery passing behind aorta
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.00f, 0.55f, 0.10f), 0.08f),
                    SplineNode(Vec3(-0.28f, 0.52f, -0.05f), 0.072f),
                    SplineNode(Vec3(-0.62f, 0.48f, -0.12f), 0.062f)
                )
            )
        }.build(
            structureId = "heart_pulm_trunk",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.24f, 0.56f, 0.86f),
            shininess = 44f,
            specularStrength = 0.55f,
            explodeOffset = Vec3(-0.10f, 0.24f, 0.28f)
        )

        // 7. Superior Vena Cava + Brachiocephalic venous fork
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.48f, 0.36f, 0.06f), 0.105f),
                    SplineNode(Vec3(-0.48f, 0.68f, 0.04f), 0.10f),
                    SplineNode(Vec3(-0.48f, 0.94f, 0.02f), 0.095f)
                )
            )
            // Right brachiocephalic vein
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.48f, 0.92f, 0.02f), 0.065f),
                    SplineNode(Vec3(-0.58f, 1.15f, 0.02f), 0.055f)
                )
            )
            // Left brachiocephalic vein
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.46f, 0.92f, 0.02f), 0.065f),
                    SplineNode(Vec3(-0.12f, 1.04f, 0.12f), 0.058f),
                    SplineNode(Vec3(0.22f, 1.14f, 0.06f), 0.052f)
                )
            )
        }.build(
            structureId = "heart_svc",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.16f, 0.44f, 0.78f),
            shininess = 40f,
            specularStrength = 0.5f,
            explodeOffset = Vec3(-0.32f, 0.30f, 0.0f)
        )

        // 8. Inferior Vena Cava
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.48f, -0.02f, -0.04f), 0.115f),
                    SplineNode(Vec3(-0.48f, -0.44f, -0.10f), 0.11f),
                    SplineNode(Vec3(-0.46f, -0.82f, -0.14f), 0.105f)
                )
            )
        }.build(
            structureId = "heart_ivc",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.14f, 0.39f, 0.72f),
            shininess = 38f,
            specularStrength = 0.48f,
            explodeOffset = Vec3(-0.28f, -0.30f, -0.10f)
        )

        // 9. Pulmonary Veins (4 vessels entering Left Atrium)
        parts += MeshAccumulator().apply {
            // Left superior & inferior pulmonary veins
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.42f, 0.38f, -0.18f), 0.055f),
                    SplineNode(Vec3(0.68f, 0.44f, -0.18f), 0.048f)
                )
            )
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.42f, 0.22f, -0.20f), 0.052f),
                    SplineNode(Vec3(0.68f, 0.20f, -0.20f), 0.046f)
                )
            )
            // Right superior & inferior pulmonary veins
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.12f, 0.36f, -0.24f), 0.052f),
                    SplineNode(Vec3(-0.26f, 0.34f, -0.28f), 0.046f)
                )
            )
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.12f, 0.20f, -0.24f), 0.050f),
                    SplineNode(Vec3(-0.26f, 0.18f, -0.28f), 0.044f)
                )
            )
        }.build(
            structureId = "heart_pulm_veins",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.86f, 0.24f, 0.30f),
            shininess = 42f,
            specularStrength = 0.52f,
            explodeOffset = Vec3(0.36f, 0.14f, -0.20f)
        )

        // 10. Left Coronary Artery (LAD + Circumflex branches wrapping anterior sulcus)
        parts += MeshAccumulator().apply {
            // LAD trunk
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.14f, 0.18f, 0.26f), 0.028f),
                    SplineNode(Vec3(0.07f, 0.02f, 0.44f), 0.026f),
                    SplineNode(Vec3(0.14f, -0.26f, 0.45f), 0.022f),
                    SplineNode(Vec3(0.28f, -0.56f, 0.38f), 0.017f),
                    SplineNode(Vec3(0.44f, -0.78f, 0.26f), 0.012f)
                ),
                radialSegments = 10
            )
            // Diagonal branch
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.09f, -0.10f, 0.46f), 0.018f),
                    SplineNode(Vec3(0.28f, -0.26f, 0.43f), 0.014f),
                    SplineNode(Vec3(0.44f, -0.44f, 0.32f), 0.010f)
                ),
                radialSegments = 8
            )
            // Circumflex branch
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(0.14f, 0.16f, 0.28f), 0.022f),
                    SplineNode(Vec3(0.42f, 0.08f, 0.26f), 0.018f),
                    SplineNode(Vec3(0.56f, -0.02f, 0.04f), 0.014f)
                ),
                radialSegments = 8
            )
        }.build(
            structureId = "heart_lca",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.98f, 0.32f, 0.36f),
            shininess = 60f,
            specularStrength = 0.72f,
            explodeOffset = Vec3(0.10f, -0.05f, 0.34f)
        )

        // 11. Right Coronary Artery (RCA wrapping right AV groove + marginal branch)
        parts += MeshAccumulator().apply {
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.12f, 0.16f, 0.34f), 0.026f),
                    SplineNode(Vec3(-0.34f, 0.06f, 0.38f), 0.024f),
                    SplineNode(Vec3(-0.48f, -0.10f, 0.26f), 0.020f),
                    SplineNode(Vec3(-0.46f, -0.28f, 0.04f), 0.017f),
                    SplineNode(Vec3(-0.26f, -0.40f, -0.20f), 0.014f)
                ),
                radialSegments = 10
            )
            // Acute marginal branch
            addSplineTube(
                nodes = listOf(
                    SplineNode(Vec3(-0.44f, -0.06f, 0.30f), 0.016f),
                    SplineNode(Vec3(-0.34f, -0.34f, 0.34f), 0.013f),
                    SplineNode(Vec3(-0.16f, -0.56f, 0.30f), 0.010f)
                ),
                radialSegments = 8
            )
        }.build(
            structureId = "heart_rca",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.95f, 0.28f, 0.34f),
            shininess = 58f,
            specularStrength = 0.70f,
            explodeOffset = Vec3(-0.26f, 0.0f, 0.30f)
        )

        // 12. Internal Cardiac Valves (revealed clearly in Valves/Cutaway or X-Ray mode!)
        // Mitral Valve
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(0.24f, 0.08f, 0.05f),
                rx = 0.12f, ry = 0.045f, rz = 0.11f,
                rotZ = 0.35f
            )
            addEllipsoid(
                center = Vec3(0.22f, -0.02f, 0.06f),
                rx = 0.08f, ry = 0.07f, rz = 0.08f,
                rotZ = 0.35f
            )
        }.build(
            structureId = "heart_mitral",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.96f, 0.78f, 0.28f),
            shininess = 52f,
            specularStrength = 0.65f,
            isInternalValve = true,
            explodeOffset = Vec3(0.14f, 0.05f, 0.0f)
        )

        // Tricuspid Valve
        parts += MeshAccumulator().apply {
            addEllipsoid(
                center = Vec3(-0.32f, 0.02f, 0.14f),
                rx = 0.13f, ry = 0.045f, rz = 0.12f,
                rotZ = -0.25f
            )
            addEllipsoid(
                center = Vec3(-0.30f, -0.07f, 0.15f),
                rx = 0.09f, ry = 0.06f, rz = 0.09f,
                rotZ = -0.25f
            )
        }.build(
            structureId = "heart_tricuspid",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.20f, 0.85f, 0.75f),
            shininess = 52f,
            specularStrength = 0.65f,
            isInternalValve = true,
            explodeOffset = Vec3(-0.18f, 0.02f, 0.0f)
        )

        // Aortic & Pulmonary Semilunar Valves
        parts += MeshAccumulator().apply {
            // Aortic valve ring
            addEllipsoid(
                center = Vec3(0.05f, 0.22f, 0.06f),
                rx = 0.10f, ry = 0.045f, rz = 0.10f
            )
            // Pulmonary valve ring
            addEllipsoid(
                center = Vec3(-0.14f, 0.24f, 0.26f),
                rx = 0.095f, ry = 0.045f, rz = 0.095f
            )
        }.build(
            structureId = "heart_semilunar",
            system = BodySystem.CARDIOVASCULAR,
            colorRgb = Triple(0.72f, 0.56f, 0.98f),
            shininess = 56f,
            specularStrength = 0.68f,
            isInternalValve = true,
            explodeOffset = Vec3(0.0f, 0.14f, 0.12f)
        )

        return parts
    }

    fun buildBloodFlowPaths(): List<FlowPath> = listOf(
        // Venous path: SVC -> Right Atrium -> Right Ventricle -> Pulmonary Trunk
        FlowPath(
            isOxygenated = false,
            points = listOf(
                Vec3(-0.48f, 0.92f, 0.02f),
                Vec3(-0.48f, 0.52f, 0.05f),
                Vec3(-0.46f, 0.18f, 0.10f),
                Vec3(-0.26f, -0.18f, 0.22f),
                Vec3(-0.16f, 0.14f, 0.28f),
                Vec3(-0.08f, 0.44f, 0.25f),
                Vec3(0.04f, 0.56f, 0.12f),
                Vec3(-0.42f, 0.50f, -0.08f)
            )
        ),
        // Venous path 2: IVC -> Right Atrium -> Right Ventricle -> Left Pulmonary Artery
        FlowPath(
            isOxygenated = false,
            points = listOf(
                Vec3(-0.46f, -0.78f, -0.12f),
                Vec3(-0.48f, -0.25f, -0.06f),
                Vec3(-0.45f, 0.14f, 0.08f),
                Vec3(-0.22f, -0.20f, 0.24f),
                Vec3(-0.14f, 0.20f, 0.28f),
                Vec3(0.02f, 0.55f, 0.14f),
                Vec3(0.50f, 0.52f, -0.06f)
            )
        ),
        // Arterial path: Pulmonary Veins -> Left Atrium -> Left Ventricle -> Aorta
        FlowPath(
            isOxygenated = true,
            points = listOf(
                Vec3(0.64f, 0.40f, -0.18f),
                Vec3(0.32f, 0.28f, -0.16f),
                Vec3(0.24f, 0.04f, 0.04f),
                Vec3(0.28f, -0.36f, 0.14f),
                Vec3(0.14f, -0.04f, 0.10f),
                Vec3(0.04f, 0.26f, 0.06f),
                Vec3(-0.08f, 0.62f, 0.10f),
                Vec3(0.04f, 0.88f, 0.02f),
                Vec3(0.26f, 0.68f, -0.22f),
                Vec3(0.14f, -0.45f, -0.32f)
            )
        )
    )
}
