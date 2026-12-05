package com.pathvision.app.data.routing

object EdgeCostFormatter {

    fun formatCost(cost: Float): String {
        return when {
            cost.isInfinite() -> "BLOCKED"
            cost.isNaN() -> "UNKNOWN"
            else -> "%.1f".format(cost)
        }
    }
}