package com.physicsmap.app.graph

import com.physicsmap.app.data.model.ConceptualBridge
import com.physicsmap.app.data.model.PhysicsNode
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class FractalNodePlacement(
    val node: PhysicsNode,
    val x: Float,
    val y: Float,
    val hop: Int,
    val scale: Float,
    val alpha: Float,
    val isPrerequisiteOfFocus: Boolean = false,
    val isUnlockOfFocus: Boolean = false,
)

enum class FractalEdgeKind {
    PREREQUISITE,
    UNLOCK,
    SUB_BRANCH,
    CONCEPTUAL_BRIDGE,
}

data class FractalEdge(
    val fromId: String,
    val toId: String,
    val kind: FractalEdgeKind,
)

data class FractalTreeScene(
    val focusedNodeId: String,
    val placements: List<FractalNodePlacement>,
    val edges: List<FractalEdge>,
)

object FractalTreeLayout {

    /**
     * Builds a deterministic Cayley/radial fractal tree centered on [focusedNodeId].
     * All 7 physics domains have strictly equal priority — ordering is purely topological.
     */
    fun compute(
        nodes: List<PhysicsNode>,
        bridges: List<ConceptualBridge>,
        focusedNodeId: String,
        maxDepth: Int = 3,
        maxPrimaryBranches: Int = 10,
        maxChildrenPerBranch: Int = 3,
        baseRadius: Float = 148f,
    ): FractalTreeScene {
        if (nodes.isEmpty()) {
            return FractalTreeScene(focusedNodeId, emptyList(), emptyList())
        }
        val nodeById = nodes.associateBy { it.id }
        val focusNode = nodeById[focusedNodeId] ?: nodes.first()

        val placed = LinkedHashMap<String, FractalNodePlacement>()
        val edges = LinkedHashSet<FractalEdge>()
        val visited = HashSet<String>()

        placed[focusNode.id] = FractalNodePlacement(
            node = focusNode,
            x = 0f,
            y = 0f,
            hop = 0,
            scale = 1.0f,
            alpha = 1.0f,
        )
        visited.add(focusNode.id)

        // Gather hop-1 neighbors (prereqs + unlocks), balanced so both upstream and downstream appear cleanly.
        val prereqs = focusNode.prerequisites.filter { it in nodeById && it != focusNode.id }.distinct()
        val unlocks = focusNode.unlocks.filter { it in nodeById && it != focusNode.id && it !in prereqs }.distinct()

        val chosenPrereqs = prereqs.take((maxPrimaryBranches / 2).coerceAtLeast(1))
        val remaining = (maxPrimaryBranches - chosenPrereqs.size).coerceAtLeast(0)
        val chosenUnlocks = unlocks.take(remaining)
        val hop1All = (chosenPrereqs + chosenUnlocks).distinct()

        if (hop1All.isNotEmpty() && maxDepth >= 1) {
            val sectorStep = (2.0 * PI) / hop1All.size
            // Start slightly above horizontal so prereqs sit left/top and unlocks radiate right/around.
            val startAngle = -PI * 0.78

            hop1All.forEachIndexed { idx, neighborId ->
                val neighbor = nodeById[neighborId] ?: return@forEachIndexed
                val isPrereq = neighborId in chosenPrereqs
                val angle = startAngle + idx * sectorStep
                val x = (cos(angle) * baseRadius).toFloat()
                val y = (sin(angle) * baseRadius).toFloat()

                visited.add(neighborId)
                placed[neighborId] = FractalNodePlacement(
                    node = neighbor,
                    x = x,
                    y = y,
                    hop = 1,
                    scale = 0.78f,
                    alpha = 0.96f,
                    isPrerequisiteOfFocus = isPrereq,
                    isUnlockOfFocus = !isPrereq,
                )

                edges.add(
                    if (isPrereq) {
                        FractalEdge(neighborId, focusNode.id, FractalEdgeKind.PREREQUISITE)
                    } else {
                        FractalEdge(focusNode.id, neighborId, FractalEdgeKind.UNLOCK)
                    }
                )

                if (maxDepth >= 2) {
                    expandSubBranches(
                        parent = neighbor,
                        parentX = x,
                        parentY = y,
                        parentAngle = angle,
                        sectorSpan = sectorStep * 0.86,
                        depth = 2,
                        maxDepth = maxDepth,
                        maxChildren = maxChildrenPerBranch,
                        branchLength = baseRadius * 0.64f,
                        nodeById = nodeById,
                        visited = visited,
                        placed = placed,
                        edges = edges,
                    )
                }
            }
        }

        // Cross-domain conceptual bridges connecting any two currently visible nodes.
        val visibleIds = placed.keys
        for (bridge in bridges) {
            val visibleInBridge = bridge.nodeIds.filter { it in visibleIds }
            for (i in 0 until visibleInBridge.size - 1) {
                val a = visibleInBridge[i]
                val b = visibleInBridge[i + 1]
                if (a != b) {
                    edges.add(FractalEdge(a, b, FractalEdgeKind.CONCEPTUAL_BRIDGE))
                }
            }
        }

        return FractalTreeScene(
            focusedNodeId = focusNode.id,
            placements = placed.values.toList(),
            edges = edges.toList(),
        )
    }

    private fun expandSubBranches(
        parent: PhysicsNode,
        parentX: Float,
        parentY: Float,
        parentAngle: Double,
        sectorSpan: Double,
        depth: Int,
        maxDepth: Int,
        maxChildren: Int,
        branchLength: Float,
        nodeById: Map<String, PhysicsNode>,
        visited: MutableSet<String>,
        placed: MutableMap<String, FractalNodePlacement>,
        edges: MutableSet<FractalEdge>,
    ) {
        val candidates = (parent.unlocks + parent.prerequisites)
            .distinct()
            .filter { it in nodeById && it !in visited }
            .take(if (depth == 2) maxChildren else 2)

        if (candidates.isEmpty()) return

        val step = if (candidates.size == 1) 0.0 else sectorSpan / (candidates.size - 1)
        val firstAngle = if (candidates.size == 1) parentAngle else parentAngle - sectorSpan / 2.0

        val scale = when (depth) {
            2 -> 0.56f
            3 -> 0.42f
            else -> 0.34f
        }
        val alpha = when (depth) {
            2 -> 0.74f
            3 -> 0.48f
            else -> 0.35f
        }

        candidates.forEachIndexed { idx, childId ->
            val child = nodeById[childId] ?: return@forEachIndexed
            val angle = firstAngle + idx * step
            val cx = parentX + (cos(angle) * branchLength).toFloat()
            val cy = parentY + (sin(angle) * branchLength).toFloat()

            visited.add(childId)
            placed[childId] = FractalNodePlacement(
                node = child,
                x = cx,
                y = cy,
                hop = depth,
                scale = scale,
                alpha = alpha,
            )
            edges.add(FractalEdge(parent.id, childId, FractalEdgeKind.SUB_BRANCH))

            if (depth < maxDepth) {
                expandSubBranches(
                    parent = child,
                    parentX = cx,
                    parentY = cy,
                    parentAngle = angle,
                    sectorSpan = (sectorSpan * 0.62).coerceAtLeast(0.45),
                    depth = depth + 1,
                    maxDepth = maxDepth,
                    maxChildren = 2,
                    branchLength = branchLength * 0.68f,
                    nodeById = nodeById,
                    visited = visited,
                    placed = placed,
                    edges = edges,
                )
            }
        }
    }
}
