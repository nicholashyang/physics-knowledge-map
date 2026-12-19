package com.physicsmap.app.graph

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.lerp
import kotlin.math.abs

/** Fractions of one stroke, shared by the hub, the camera and the module tree. */
internal object DomainTiming {
    const val charge = 0.32f
    const val end = 0.44f
    const val chargedScale = 1.045f
    fun power(progress: Float) = (progress / charge).coerceIn(0f, 1f)
    fun zoom(progress: Float) = ((progress - charge) / (end - charge)).smoothStep()
    fun modules(progress: Float) = ((progress - end) / (1f - end)).coerceIn(0f, 1f)
    fun pan(progress: Float, finish: Float) = ((progress - charge) / (finish - charge)).smoothStep()
}

/** Keep the live end of the wire just ahead of the finger. Continue moving the
 * same icon into place as the first module branches grow out of it. */
internal class DomainCamera(
    layout: DomainLayout,
    anchor: Offset,
    terminal: Offset,
    tree: CircuitLayout,
    timing: CircuitTiming,
) {
    private val icon = layout.position(anchor)
    private val axis = icon / icon.getDistance().coerceAtLeast(1f)
    private val reach = layout.strokeLength(anchor) * DomainTiming.charge + 16f
    private val charged = axis * reach + (icon - terminal) * DomainTiming.chargedScale
    val destination = tree.root - layout.middle
    private val panEnd: Float

    init {
        // A chip grows inside its final rectangle. Fit that rectangle from its first
        // visible frame onward, advancing the pan only for branches near an edge.
        val maxX = layout.middle.x - tree.labelSize.width / 2f - 1f
        val maxY = layout.middle.y - tree.labelSize.height / 2f - 1f
        var finish = 0.76f
        for ((i, branch) in tree.branches.withIndex()) {
            val arrival = DomainTiming.end + (1f - DomainTiming.end) * timing.branches[i].arrival / timing.end
            while (finish > arrival) {
                val shift = (charged - destination) * (1f - DomainTiming.pan(arrival, finish))
                val center = branch.label - layout.middle + shift
                if (abs(center.x) <= maxX && abs(center.y) <= maxY) break
                finish -= 0.02f
            }
        }
        panEnd = finish
    }

    fun position(progress: Float): Offset {
        val current = lerp(icon, charged, DomainTiming.power(progress))
        return lerp(current, destination, DomainTiming.pan(progress, panEnd))
    }
}

/** Relative times along the electrical path, including the dwell at each chip. */
internal data class BranchTiming(val start: Float, val arrival: Float) {
    val end = arrival + 110f
    fun power(time: Float) = ((time - start) / (arrival - start)).coerceIn(0f, 1f)
    fun reveal(time: Float) = ((time - arrival) / (end - arrival)).smoothStep()
}

/** A child can conduct only after its parent has received the signal. At a fork,
 * the outlet closest to the swipe direction leads, then the side branches follow. */
internal class CircuitTiming(layout: CircuitLayout, direction: Offset) {
    val branches: List<BranchTiming>
    val end: Float

    init {
        val forks = layout.branches.groupBy { it.parent }.mapValues { (parent, branches) ->
            val start = layout.branches.getOrNull(parent)?.label ?: layout.root
            branches.sortedByDescending {
                val delta = it.label - start
                (direction.x * delta.x + direction.y * delta.y) / delta.getDistance().coerceAtLeast(1f)
            }
        }
        branches = buildList {
            for (branch in layout.branches) {
                val source = getOrNull(branch.parent)
                val ready = if (source == null) 0f else source.arrival + 78f
                val start = ready + 54f * forks.getValue(branch.parent).indexOf(branch)
                val length = branch.tracks.maxOf { it.length }
                val travel = 55f + 0.58f * length.coerceAtMost(240f)
                add(BranchTiming(start, start + travel))
            }
        }
        end = branches.maxOfOrNull { it.end } ?: 1f
    }
}

private fun Float.smoothStep(): Float {
    val t = coerceIn(0f, 1f)
    return t * t * (3f - 2f * t)
}
