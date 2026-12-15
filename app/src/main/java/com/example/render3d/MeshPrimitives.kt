package com.example.render3d

import com.example.model.BodySystem
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import java.nio.ShortBuffer
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class Vec3(val x: Float, val y: Float, val z: Float) {
    operator fun plus(o: Vec3) = Vec3(x + o.x, y + o.y, z + o.z)
    operator fun minus(o: Vec3) = Vec3(x - o.x, y - o.y, z - o.z)
    operator fun times(s: Float) = Vec3(x * s, y * s, z * s)
    fun length(): Float = sqrt(x * x + y * y + z * z)
    fun normalized(): Vec3 {
        val len = length()
        return if (len > 1e-6f) Vec3(x / len, y / len, z / len) else Vec3(0f, 1f, 0f)
    }
    fun cross(o: Vec3) = Vec3(
        y * o.z - z * o.y,
        z * o.x - x * o.z,
        x * o.y - y * o.x
    )
    fun dot(o: Vec3): Float = x * o.x + y * o.y + z * o.z
}

data class SplineNode(
    val pos: Vec3,
    val radiusX: Float,
    val radiusZ: Float = radiusX
)

class MeshPart(
    val structureId: String,
    val system: BodySystem,
    val colorRgb: Triple<Float, Float, Float>,
    val shininess: Float = 28f,
    val specularStrength: Float = 0.45f,
    val isInternalValve: Boolean = false,
    val isHeartbeatChamber: Boolean = false,
    val beatPhaseOffset: Float = 0f,
    val beatAmplitude: Float = 0.06f,
    val explodeOffset: Vec3 = Vec3(0f, 0f, 0f),
    val vertices: FloatArray, // interleaved: x, y, z, nx, ny, nz (6 floats per vertex)
    val indices: ShortArray,
    val hitCenters: List<Pair<Vec3, Float>> // local-space spheres for fast accurate ray-picking
) {
    val vertexBuffer: FloatBuffer = ByteBuffer
        .allocateDirect(vertices.size * 4)
        .order(ByteOrder.nativeOrder())
        .asFloatBuffer()
        .apply {
            put(vertices)
            position(0)
        }

    val indexBuffer: ShortBuffer = ByteBuffer
        .allocateDirect(indices.size * 2)
        .order(ByteOrder.nativeOrder())
        .asShortBuffer()
        .apply {
            put(indices)
            position(0)
        }

    val indexCount: Int = indices.size
}

class MeshAccumulator {
    private val posList = ArrayList<Float>()
    private val idxList = ArrayList<Short>()
    private val hitSpheres = ArrayList<Pair<Vec3, Float>>()

    fun addEllipsoid(
        center: Vec3,
        rx: Float,
        ry: Float,
        rz: Float,
        stacks: Int = 18,
        slices: Int = 24,
        rotX: Float = 0f,
        rotY: Float = 0f,
        rotZ: Float = 0f,
        deform: ((u: Float, v: Float, p: Vec3) -> Vec3)? = null,
        hitScale: Float = 1.0f
    ) {
        val baseVertex = posList.size / 3
        val tempPoints = ArrayList<Vec3>((stacks + 1) * (slices + 1))

        for (i in 0..stacks) {
            val v = i.toFloat() / stacks
            val phi = v * PI.toFloat()
            val sinPhi = sin(phi)
            val cosPhi = cos(phi)

            for (j in 0..slices) {
                val u = j.toFloat() / slices
                val theta = u * 2f * PI.toFloat()
                val cosTheta = cos(theta)
                val sinTheta = sin(theta)

                var p = Vec3(
                    rx * sinPhi * cosTheta,
                    ry * cosPhi,
                    rz * sinPhi * sinTheta
                )
                if (deform != null) {
                    p = deform(u, v, p)
                }
                p = rotateVec(p, rotX, rotY, rotZ) + center
                tempPoints.add(p)
                posList.add(p.x)
                posList.add(p.y)
                posList.add(p.z)
            }
        }

        val stride = slices + 1
        for (i in 0 until stacks) {
            for (j in 0 until slices) {
                val a = baseVertex + i * stride + j
                val b = a + stride
                val c = a + 1
                val d = b + 1
                idxList.add(a.toShort())
                idxList.add(b.toShort())
                idxList.add(c.toShort())
                idxList.add(c.toShort())
                idxList.add(b.toShort())
                idxList.add(d.toShort())
            }
        }

        val approxR = ((rx + ry + rz) / 3f) * hitScale
        hitSpheres.add(center to approxR.coerceAtLeast(0.05f))
    }

    fun addSplineTube(
        nodes: List<SplineNode>,
        subdivisionsPerSegment: Int = 6,
        radialSegments: Int = 14,
        capEnds: Boolean = true,
        hitScale: Float = 1.15f
    ) {
        if (nodes.size < 2) return

        val sampled = ArrayList<SplineNode>()
        for (i in 0 until nodes.size - 1) {
            val p0 = nodes[(i - 1).coerceAtLeast(0)]
            val p1 = nodes[i]
            val p2 = nodes[i + 1]
            val p3 = nodes[(i + 2).coerceAtMost(nodes.size - 1)]

            val steps = subdivisionsPerSegment
            for (s in 0 until steps) {
                val t = s.toFloat() / steps
                val pos = catmullRom(p0.pos, p1.pos, p2.pos, p3.pos, t)
                val rx = p1.radiusX + (p2.radiusX - p1.radiusX) * t
                val rz = p1.radiusZ + (p2.radiusZ - p1.radiusZ) * t
                sampled.add(SplineNode(pos, rx, rz))
            }
        }
        sampled.add(nodes.last())

        val ringCount = sampled.size
        val baseVertex = posList.size / 3
        val stride = radialSegments + 1

        // Parallel transport frame to prevent twisting
        var tangent = (sampled[1].pos - sampled[0].pos).normalized()
        var refUp = if (kotlin.math.abs(tangent.y) < 0.9f) Vec3(0f, 1f, 0f) else Vec3(1f, 0f, 0f)
        var normal = tangent.cross(refUp).normalized()
        var binormal = tangent.cross(normal).normalized()

        for (i in 0 until ringCount) {
            val cur = sampled[i]
            tangent = when (i) {
                0 -> (sampled[1].pos - sampled[0].pos).normalized()
                ringCount - 1 -> (sampled[ringCount - 1].pos - sampled[ringCount - 2].pos).normalized()
                else -> (sampled[i + 1].pos - sampled[i - 1].pos).normalized()
            }
            // Re-orthogonalize frame
            normal = (normal - tangent * tangent.dot(normal)).let {
                if (it.length() > 1e-5f) it.normalized() else tangent.cross(Vec3(0f, 1f, 0f)).normalized()
            }
            binormal = tangent.cross(normal).normalized()

            for (j in 0..radialSegments) {
                val theta = (j.toFloat() / radialSegments) * 2f * PI.toFloat()
                val offset = normal * (cos(theta) * cur.radiusX) + binormal * (sin(theta) * cur.radiusZ)
                val p = cur.pos + offset
                posList.add(p.x)
                posList.add(p.y)
                posList.add(p.z)
            }

            if (i % 3 == 0 || i == ringCount - 1) {
                val r = ((cur.radiusX + cur.radiusZ) * 0.5f) * hitScale
                hitSpheres.add(cur.pos to r.coerceAtLeast(0.04f))
            }
        }

        for (i in 0 until ringCount - 1) {
            for (j in 0 until radialSegments) {
                val a = baseVertex + i * stride + j
                val b = a + stride
                val c = a + 1
                val d = b + 1
                idxList.add(a.toShort())
                idxList.add(b.toShort())
                idxList.add(c.toShort())
                idxList.add(c.toShort())
                idxList.add(b.toShort())
                idxList.add(d.toShort())
            }
        }

        if (capEnds && ringCount >= 2) {
            // Start cap
            val startCenterIdx = posList.size / 3
            val first = sampled.first().pos
            posList.add(first.x); posList.add(first.y); posList.add(first.z)
            for (j in 0 until radialSegments) {
                idxList.add(startCenterIdx.toShort())
                idxList.add((baseVertex + j + 1).toShort())
                idxList.add((baseVertex + j).toShort())
            }
            // End cap
            val endCenterIdx = posList.size / 3
            val last = sampled.last().pos
            val lastRingBase = baseVertex + (ringCount - 1) * stride
            posList.add(last.x); posList.add(last.y); posList.add(last.z)
            for (j in 0 until radialSegments) {
                idxList.add(endCenterIdx.toShort())
                idxList.add((lastRingBase + j).toShort())
                idxList.add((lastRingBase + j + 1).toShort())
            }
        }
    }

    fun build(
        structureId: String,
        system: BodySystem,
        colorRgb: Triple<Float, Float, Float>,
        shininess: Float = 28f,
        specularStrength: Float = 0.45f,
        isInternalValve: Boolean = false,
        isHeartbeatChamber: Boolean = false,
        beatPhaseOffset: Float = 0f,
        beatAmplitude: Float = 0.06f,
        explodeOffset: Vec3 = Vec3(0f, 0f, 0f)
    ): MeshPart {
        val vertexCount = posList.size / 3
        val normals = FloatArray(posList.size)

        var k = 0
        while (k < idxList.size) {
            val i0 = idxList[k].toInt() and 0xFFFF
            val i1 = idxList[k + 1].toInt() and 0xFFFF
            val i2 = idxList[k + 2].toInt() and 0xFFFF

            val p0x = posList[i0 * 3]; val p0y = posList[i0 * 3 + 1]; val p0z = posList[i0 * 3 + 2]
            val p1x = posList[i1 * 3]; val p1y = posList[i1 * 3 + 1]; val p1z = posList[i1 * 3 + 2]
            val p2x = posList[i2 * 3]; val p2y = posList[i2 * 3 + 1]; val p2z = posList[i2 * 3 + 2]

            val ux = p1x - p0x; val uy = p1y - p0y; val uz = p1z - p0z
            val vx = p2x - p0x; val vy = p2y - p0y; val vz = p2z - p0z

            val nx = uy * vz - uz * vy
            val ny = uz * vx - ux * vz
            val nz = ux * vy - uy * vx

            normals[i0 * 3] += nx; normals[i0 * 3 + 1] += ny; normals[i0 * 3 + 2] += nz
            normals[i1 * 3] += nx; normals[i1 * 3 + 1] += ny; normals[i1 * 3 + 2] += nz
            normals[i2 * 3] += nx; normals[i2 * 3 + 1] += ny; normals[i2 * 3 + 2] += nz
            k += 3
        }

        val interleaved = FloatArray(vertexCount * 6)
        for (i in 0 until vertexCount) {
            val nx = normals[i * 3]
            val ny = normals[i * 3 + 1]
            val nz = normals[i * 3 + 2]
            val len = sqrt(nx * nx + ny * ny + nz * nz)
            val inv = if (len > 1e-6f) 1f / len else 1f
            interleaved[i * 6] = posList[i * 3]
            interleaved[i * 6 + 1] = posList[i * 3 + 1]
            interleaved[i * 6 + 2] = posList[i * 3 + 2]
            interleaved[i * 6 + 3] = nx * inv
            interleaved[i * 6 + 4] = ny * inv
            interleaved[i * 6 + 5] = nz * inv
        }

        return MeshPart(
            structureId = structureId,
            system = system,
            colorRgb = colorRgb,
            shininess = shininess,
            specularStrength = specularStrength,
            isInternalValve = isInternalValve,
            isHeartbeatChamber = isHeartbeatChamber,
            beatPhaseOffset = beatPhaseOffset,
            beatAmplitude = beatAmplitude,
            explodeOffset = explodeOffset,
            vertices = interleaved,
            indices = idxList.toShortArray(),
            hitCenters = hitSpheres.toList()
        )
    }

    private fun catmullRom(p0: Vec3, p1: Vec3, p2: Vec3, p3: Vec3, t: Float): Vec3 {
        val t2 = t * t
        val t3 = t2 * t
        val x = 0.5f * ((2f * p1.x) + (-p0.x + p2.x) * t + (2f * p0.x - 5f * p1.x + 4f * p2.x - p3.x) * t2 + (-p0.x + 3f * p1.x - 3f * p2.x + p3.x) * t3)
        val y = 0.5f * ((2f * p1.y) + (-p0.y + p2.y) * t + (2f * p0.y - 5f * p1.y + 4f * p2.y - p3.y) * t2 + (-p0.y + 3f * p1.y - 3f * p2.y + p3.y) * t3)
        val z = 0.5f * ((2f * p1.z) + (-p0.z + p2.z) * t + (2f * p0.z - 5f * p1.z + 4f * p2.z - p3.z) * t2 + (-p0.z + 3f * p1.z - 3f * p2.z + p3.z) * t3)
        return Vec3(x, y, z)
    }

    private fun rotateVec(p: Vec3, rx: Float, ry: Float, rz: Float): Vec3 {
        var x = p.x; var y = p.y; var z = p.z
        if (rx != 0f) {
            val c = cos(rx); val s = sin(rx)
            val ny = y * c - z * s; val nz = y * s + z * c
            y = ny; z = nz
        }
        if (ry != 0f) {
            val c = cos(ry); val s = sin(ry)
            val nx = x * c + z * s; val nz = -x * s + z * c
            x = nx; z = nz
        }
        if (rz != 0f) {
            val c = cos(rz); val s = sin(rz)
            val nx = x * c - y * s; val ny = x * s + y * c
            x = nx; y = ny
        }
        return Vec3(x, y, z)
    }
}
