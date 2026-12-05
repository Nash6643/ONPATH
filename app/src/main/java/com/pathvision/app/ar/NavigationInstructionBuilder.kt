package com.pathvision.app.ar

import com.pathvision.app.data.routing.SegmentEdge

object NavigationInstructionBuilder {

    fun buildSegmentInstruction(edge: SegmentEdge, trackingReliable: Boolean): String {
        val distanceMeters = edge.distanceMeters.toInt().coerceAtLeast(1)
        val base = if (edge.slopeDegrees > 4.0f) {
            "Walk forward ${distanceMeters} meters along a gentle incline."
        } else {
            "Walk forward ${distanceMeters} meters along the sidewalk."
        }

        return if (!trackingReliable) {
            "$base Ground tracking is uncertain; rely on voice and check surroundings."
        } else {
            base
        }
    }

    fun buildHazardWarning(obstacleLabel: String, distanceMeters: Float): String {
        val roundedDist = "%.1f".format(distanceMeters)
        return "Warning: $obstacleLabel about $roundedDist meters ahead."
    }
}