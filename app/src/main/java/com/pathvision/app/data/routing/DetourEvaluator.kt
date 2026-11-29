package com.pathvision.app.data.routing

data class DetourComparison(
    val isFeasible: Boolean,
    val extraDistanceMeters: Float,
    val costRatio: Float
)

object DetourEvaluator {

    fun compareDetour(
        original: RoutePlanResult?,
        rerouted: RoutePlanResult?
    ): DetourComparison {
        if (rerouted == null) {
            return DetourComparison(
                isFeasible = false,
                extraDistanceMeters = Float.POSITIVE_INFINITY,
                costRatio = Float.POSITIVE_INFINITY
            )
        }

        val baseDist = original?.totalDistanceMeters ?: rerouted.totalDistanceMeters
        val baseCost = (original?.totalCost ?: rerouted.totalCost).coerceAtLeast(0.001f)

        return DetourComparison(
            isFeasible = true,
            extraDistanceMeters = (rerouted.totalDistanceMeters - baseDist).coerceAtLeast(0f),
            costRatio = rerouted.totalCost / baseCost
        )
    }
}