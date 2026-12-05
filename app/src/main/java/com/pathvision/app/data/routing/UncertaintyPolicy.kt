package com.pathvision.app.data.routing

object UncertaintyPolicy {

    fun computeUncertaintyCost(
        hasVerifiedSlope: Boolean,
        hasVerifiedSurface: Boolean,
        depthConfidence: Float
    ): Float {
        var score = 0.0f
        if (!hasVerifiedSlope) score += 1.5f
        if (!hasVerifiedSurface) score += 1.0f
        val clampedConfidence = depthConfidence.coerceIn(0.0f, 1.0f)
        score += (1.0f - clampedConfidence) * 2.0f
        return score
    }
}