package com.pathvision.app.perception

enum class HazardLevel {
    CLEAR,
    CAUTION,
    IMMEDIATE_BLOCK
}

object ObstacleSeverity {

    fun classify(obstacle: DetectedObstacle): HazardLevel {
        if (obstacle.confidence < 0.5f) return HazardLevel.CLEAR
        return when {
            obstacle.relativeDistanceMeters <= 1.2f && obstacle.confidence >= 0.75f -> HazardLevel.IMMEDIATE_BLOCK
            obstacle.relativeDistanceMeters <= 2.5f -> HazardLevel.CAUTION
            else -> HazardLevel.CLEAR
        }
    }
}