package com.example.render3d

object BodyGeometryBuilder {
    fun buildBodyMeshes(): List<MeshPart> {
        return BodySkeletonMuscleBuilder.buildSkeletalParts() +
            BodySkeletonMuscleBuilder.buildMuscularParts() +
            BodyOrgansBuilder.buildVisceralAndNeuroVascularParts()
    }
}
