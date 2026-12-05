package com.pathvision.app.ar

import kotlin.math.cos
import kotlin.math.sin

data class LocalGroundPoint(
    val eastMeters: Float,
    val northMeters: Float,
    val upMeters: Float = 0.0f
)

object GroundSegmentProjector {

    fun projectForwardSegment(
        headingDegrees: Float,
        segmentLengthMeters: Float,
        maxRenderMeters: Float = 8.0f
    ): LocalGroundPoint {
        val clampedLength = segmentLengthMeters.coerceIn(0.5f, maxRenderMeters)
        val rad = Math.toRadians(headingDegrees.toDouble())
        val east = (sin(rad) * clampedLength).toFloat()
        val north = (cos(rad) * clampedLength).toFloat()
        return LocalGroundPoint(eastMeters = east, northMeters = north)
    }
}