package com.pathvision.app.data.spatial

data class PilotCorridor(
    val name: String,
    val startNodeId: Long,
    val goalNodeId: Long,
    val notes: String
)

object KadikoyPilotRoutes {
    val corridors = listOf(
        PilotCorridor(
            name = "Kadıköy Rıhtım to Bahariye Approach",
            startNodeId = 1001L,
            goalNodeId = 1050L,
            notes = "Initial offline sidewalk test corridor with controlled obstacle zone"
        ),
        PilotCorridor(
            name = "Moda Coastline Sidewalk Loop",
            startNodeId = 1002L,
            goalNodeId = 1005L,
            notes = "Tests slope thresholds and stair exclusion along pedestrian path"
        )
    )
}