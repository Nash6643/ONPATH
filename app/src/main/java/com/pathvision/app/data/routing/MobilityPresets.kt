package com.pathvision.app.data.routing

object MobilityPresets {
    val manualWheelchair = MobilityProfile(
        maxSlopeDegrees = 4.5f,
        avoidsStairs = true,
        minSidewalkWidthMeters = 1.3f,
        weightDistance = 1.0f,
        weightSlope = 4.0f,
        weightSurface = 2.5f,
        weightObstacle = 6.0f,
        weightUncertainty = 2.5f
    )

    val strollerOrCart = MobilityProfile(
        maxSlopeDegrees = 7.0f,
        avoidsStairs = true,
        minSidewalkWidthMeters = 1.0f,
        weightDistance = 1.0f,
        weightSlope = 2.0f,
        weightSurface = 1.5f,
        weightObstacle = 4.0f,
        weightUncertainty = 1.5f
    )

    val standardPedestrian = MobilityProfile(
        maxSlopeDegrees = 18.0f,
        avoidsStairs = false,
        minSidewalkWidthMeters = 0.7f,
        weightDistance = 1.0f,
        weightSlope = 0.5f,
        weightSurface = 0.5f,
        weightObstacle = 3.0f,
        weightUncertainty = 1.0f
    )
}