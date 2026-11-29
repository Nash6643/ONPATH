package com.pathvision.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.pathvision.app.data.routing.MobilityProfile
import com.pathvision.app.data.routing.OfflinePathfinder
import com.pathvision.app.data.routing.SegmentEdge
import com.pathvision.app.data.routing.TraversabilityCalculator
import com.pathvision.app.data.spatial.OfflineAssetVerifier
import com.pathvision.app.data.spatial.SpatialDbHelper
import com.pathvision.app.perception.DetectedObstacle
import com.pathvision.app.perception.ObstacleFilter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class NavUiState(
    val currentInstruction: String = "Proceed straight along the sidewalk",
    val activeSegment: SegmentEdge? = null,
    val detectedObstacles: List<DetectedObstacle> = emptyList(),
    val isRerouting: Boolean = false,
    val warningMessage: String? = null,
    val totalDistanceMeters: Float = 0f,
    val offlineAssetsReady: Boolean = false
)

class NavViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(NavUiState())
    val uiState: StateFlow<NavUiState> = _uiState.asStateFlow()

    private val dbHelper = SpatialDbHelper(application)
    private val assetVerifier = OfflineAssetVerifier(application)
    private val mobilityProfile = MobilityProfile(avoidsStairs = true, maxSlopeDegrees = 5.0f)
    private val traversabilityCalculator = TraversabilityCalculator(mobilityProfile)
    private val pathfinder = OfflinePathfinder(traversabilityCalculator)
    private val obstacleFilter = ObstacleFilter(requiredConsecutiveHits = 2)

    private var graphEdges: List<SegmentEdge> = emptyList()
    private var activeRoute: List<SegmentEdge> = emptyList()
    private var routeIndex = 0

    init {
        val report = assetVerifier.verify()
        _uiState.value = _uiState.value.copy(offlineAssetsReady = report.isReadyForOfflineNav)
        loadInitialRoute(1001L, 1050L)
    }

    fun loadInitialRoute(startNodeId: Long, goalNodeId: Long) {
        viewModelScope.launch {
            graphEdges = dbHelper.getAllPedestrianEdges()
            val plan = pathfinder.findShortestPath(startNodeId, goalNodeId, graphEdges)
            activeRoute = plan?.edges.orEmpty()
            routeIndex = 0
            _uiState.value = _uiState.value.copy(totalDistanceMeters = plan?.totalDistanceMeters ?: 0f)
            evaluateNextSegment()
        }
    }

    private fun evaluateNextSegment() {
        val edge = activeRoute.getOrNull(routeIndex)
        if (edge == null) {
            _uiState.value = _uiState.value.copy(
                activeSegment = null,
                isRerouting = false,
                currentInstruction = "Destination reached along offline route."
            )
            return
        }

        val cost = traversabilityCalculator.calculateEdgeCost(edge)
        if (cost.isInfinite()) {
            _uiState.value = _uiState.value.copy(
                warningMessage = "Barrier ahead: Stairs or steep slope excluded. Rerouting...",
                isRerouting = true
            )
            triggerRerouting(edge.startNodeId, 1050L)
        } else {
            _uiState.value = _uiState.value.copy(
                activeSegment = edge,
                warningMessage = null,
                isRerouting = false,
                currentInstruction = "Continue forward for ${edge.distanceMeters.toInt()} meters on pavement."
            )
        }
    }

    fun onObstaclesDetected(obstacles: List<DetectedObstacle>) {
        val confirmedLabels = obstacleFilter.evaluate(
            obstacles.filter { it.relativeDistanceMeters < 2.2f && it.confidence > 0.65f }.map { it.label }
        )

        if (confirmedLabels.isNotEmpty()) {
            val label = confirmedLabels.first()
            _uiState.value = _uiState.value.copy(
                detectedObstacles = obstacles,
                warningMessage = "Confirmed obstacle ($label) ahead. Recalculating offline path...",
                isRerouting = true
            )
            activeRoute.getOrNull(routeIndex)?.let { currentEdge ->
                currentEdge.obstacleCost = 10.0f
                triggerRerouting(currentEdge.startNodeId, 1050L)
            }
        } else {
            _uiState.value = _uiState.value.copy(detectedObstacles = obstacles)
        }
    }

    private fun triggerRerouting(fromNodeId: Long, goalNodeId: Long) {
        viewModelScope.launch {
            val replan = pathfinder.findShortestPath(fromNodeId, goalNodeId, graphEdges)
            if (replan != null && replan.edges.isNotEmpty()) {
                activeRoute = replan.edges
                routeIndex = 0
                _uiState.value = _uiState.value.copy(
                    totalDistanceMeters = replan.totalDistanceMeters,
                    isRerouting = false
                )
                evaluateNextSegment()
            } else {
                _uiState.value = _uiState.value.copy(
                    isRerouting = false,
                    warningMessage = "No accessible offline detour found. Stop and check surroundings."
                )
            }
        }
    }
}