package com.physicsmap.app.graph

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import kotlin.math.abs
import kotlin.math.sign
import kotlin.math.sqrt
import kotlin.random.Random

internal data class Branch(
    val parent: Int,
    val label: Offset,
    val depth: Int,
    val tracks: List<Track>,
)

internal data class Track(val points: List<Offset>) {
    val length = points.zipWithNext().sumOf { (a, b) -> (b - a).getDistance().toDouble() }.toFloat()
}

/** Shared landing position for the camera and the first powered branch. */
private class CircuitOrigin(size: Size, direction: Offset, random: Random) {
    val diameter = minOf(64f, size.minDimension * 0.2f)
    val center: Offset

    init {
        val inset = diameter / 2 + 14f
        fun coordinate(span: Float, component: Float) = when {
            component > 0.35f -> inset
            component < -0.35f -> span - inset
            else -> span * (0.41f + 0.18f * random.nextFloat())
        }
        center = Offset(coordinate(size.width, direction.x), coordinate(size.height, direction.y))
    }
}

/** All positions are in dp. Sampling depends on the domain, never on a frame or a swipe. */
internal class CircuitLayout(size: Size, direction: Offset, count: Int, seed: Int) {
    val rootSize: Float
    val root: Offset
    val labelSize: Size
    val branches: List<Branch>
    val trunk: Set<Int>

    init {
        val random = Random(seed)
        val origin = CircuitOrigin(size, direction, random)
        rootSize = origin.diameter
        root = origin.center
        val pitch = sqrt(size.width * size.height / (count + 1))
        val tile = Size(
            minOf(size.width * 0.29f, pitch * 0.7f, 136f),
            minOf(size.height * 0.2f, pitch * 0.41f, 64f),
        )
        // Keep the most spacious of a few irregular layouts. Shrink the tiles on
        // cramped screens instead of clipping them or hiding a branch.
        val positions = (1..16).map { scatter(size, tile, count, random) }.maxBy { clearance(it, tile) }
        labelSize = tile * clearance(positions, tile).coerceIn(0.01f, 1f)
        branches = connect(positions, direction, random)
        val tip = branches.indices.maxByOrNull { i ->
            val delta = branches[i].label - root
            delta.x * direction.x + delta.y * direction.y
        }
        trunk = generateSequence(tip) { branches[it].parent.takeIf { index -> index >= 0 } }.toSet()
    }

    private fun scatter(size: Size, tile: Size, count: Int, random: Random): List<Offset> {
        val margin = Offset(tile.width / 2 + 12f, tile.height / 2 + 12f)
        val available = Offset(size.width, size.height) - margin * 2f
        val placed = mutableListOf(root)
        repeat(count) {
            // Prefer empty space, with enough variation to avoid regular rows.
            var best = Offset.Zero
            var score = -1f
            repeat(24) {
                val point = margin + Offset(random.nextFloat() * available.x, random.nextFloat() * available.y)
                val nearest = placed.minOf { other ->
                    val dx = abs(point.x - other.x) / (tile.width + 20f)
                    val dy = abs(point.y - other.y) / (tile.height + 30f)
                    maxOf(dx, dy) + 0.23f * minOf(dx, dy)
                }
                val value = nearest * (0.85f + random.nextFloat() * 0.30f)
                if (value > score) {
                    best = point
                    score = value
                }
            }
            placed.add(best)
        }
        return placed.drop(1)
    }

    private fun clearance(points: List<Offset>, tile: Size): Float {
        var scale = Float.POSITIVE_INFINITY
        points.forEachIndexed { i, point ->
            val delta = point - root
            val keepOut = rootSize / 2 + 20f
            scale = minOf(scale, 2 * maxOf(
                (abs(delta.x) - keepOut) / tile.width, (abs(delta.y) - keepOut) / tile.height,
            ))
            for (j in 0 until i) {
                val gap = point - points[j]
                scale = minOf(scale, maxOf(
                    (abs(gap.x) - 22f) / tile.width, (abs(gap.y) - 22f) / tile.height,
                ))
            }
        }
        return scale
    }

    /** Grow from the hub. Prefer free sides of nearby chips with a clear corridor. */
    private fun connect(points: List<Offset>, direction: Offset, random: Random): List<Branch> {
        val remaining = points.toMutableList()
        val tree = mutableListOf<Branch>()
        val icon = Size(rootSize, rootSize)
        val used = mutableSetOf<Pair<Offset, Offset>>()
        while (remaining.isNotEmpty()) {
            var cost = Float.POSITIVE_INFINITY
            var parent = -1
            var next = remaining.first()
            var axis = Offset.Zero
            for (i in -1 until tree.size) {
                val start = tree.getOrNull(i)?.label ?: root
                val from = if (i < 0) icon else labelSize
                for (point in remaining) {
                    val delta = point - start
                    val backward = (-delta.dot(direction)).coerceAtLeast(0f)
                    val distance = delta.getDistance() + backward + (tree.getOrNull(i)?.depth ?: 0) * 12f
                    if (distance >= cost) continue
                    for (out in listOf(Offset(sign(delta.x), 0f), Offset(0f, sign(delta.y)))) {
                        val gap = delta.dot(out) - (from.along(out) + labelSize.along(out)) / 2
                        if (gap < 14f) continue
                        val side = abs(delta.dot(out.normal()))
                        var score = distance + (side - gap).coerceAtLeast(0f) * 0.65f
                        if (start to out in used) score += 150f
                        if (score >= cost) continue
                        val a = start + out * (from.along(out) / 2)
                        val b = point - out * (labelSize.along(out) / 2)
                        // Reserve the whole channel, including room for the outer lanes.
                        if (points.any { it != point && it != start && it.blocks(a, b, labelSize) } ||
                            (i >= 0 && root.blocks(a, b, icon))
                        ) score += 1000f
                        if (score < cost) {
                            cost = score
                            parent = i
                            next = point
                            axis = out
                        }
                    }
                }
            }
            val source = tree.getOrNull(parent)
            val start = source?.label ?: root
            val from = if (source == null) icon else labelSize
            val tracks = route(start, from, next, axis, random)
            used.add(start to axis)
            used.add(next to -axis)
            tree.add(Branch(parent, next, (source?.depth ?: 0) + 1, tracks))
            remaining.remove(next)
        }
        return tree
    }

    private fun Offset.blocks(a: Offset, b: Offset, size: Size): Boolean =
        abs(x - (a.x + b.x) / 2) < (abs(a.x - b.x) + size.width) / 2 + 9f &&
            abs(y - (a.y + b.y) / 2) < (abs(a.y - b.y) + size.height) / 2 + 9f

    private fun Size.along(axis: Offset) = if (axis.x == 0f) height else width

    private fun route(start: Offset, from: Size, end: Offset, axis: Offset, random: Random): List<Track> {
        val cross = axis.normal()
        val a = start + axis * (from.along(axis) / 2)
        val b = end - axis * (labelSize.along(axis) / 2)
        val gap = (b - a).dot(axis)
        val lateral = (b - a).dot(cross)
        // Use off-centre pads when they can eliminate a short kink or a steep turn.
        val room = (minOf(from.along(cross), labelSize.along(cross)) / 2 - 16f).coerceAtLeast(0f)
        val shift = if (abs(lateral) <= 12f) lateral / 2 else {
            sign(lateral) * ((abs(lateral) - gap + 26f) / 2).coerceIn(0f, room)
        }
        val pad = cross * shift
        val path = steppedTrace(a + pad, b - pad, axis.x == 0f, 0.3f + random.nextFloat() * 0.4f)
        val lanes = when {
            gap >= 86f -> 4
            gap >= 46f -> 3
            gap >= 30f -> 2
            else -> 1
        }
        return path.tracks(lanes)
    }
}

private fun Offset.normal() = Offset(-y, x)
private fun Offset.dot(other: Offset) = x * other.x + y * other.y

private fun List<Offset>.tracks(lanes: Int) =
    List(lanes) { lane -> Track(parallel((lane - (lanes - 1) / 2f) * 5.5f)) }

/** Intersect adjacent offset segments to preserve lane spacing through each bend. */
private fun List<Offset>.parallel(distance: Float): List<Offset> {
    if (distance == 0f) return this
    val normals = zipWithNext { a, b -> (b - a).normal() / (b - a).getDistance() }
    return mapIndexed { i, point ->
        val before = normals[(i - 1).coerceAtLeast(0)]
        val after = normals[i.coerceAtMost(normals.lastIndex)]
        point + (before + after) * (distance / (1f + before.dot(after)))
    }
}

/** Long runs need only one diagonal. Tight corners get two 45-degree cuts. */
private fun steppedTrace(first: Offset, last: Offset, vertical: Boolean, bend: Float): List<Offset> {
    fun Offset.oriented() = if (vertical) Offset(y, x) else this
    val a = first.oriented()
    val b = last.oriented()
    val dx = sign(b.x - a.x)
    val dy = sign(b.y - a.y)
    val run = abs(b.x - a.x)
    val rise = abs(b.y - a.y)
    if (rise < 0.001f) return listOf(first, last)
    if (run >= rise + 14f) {
        val turn = a.x + dx * (7f + (run - rise - 14f) * bend)
        return listOf(first, Offset(turn, a.y).oriented(), Offset(turn + dx * rise, b.y).oriented(), last)
    }
    val lead = minOf(run * 0.3f, 7f)
    val cut = minOf(run / 2 - lead, rise / 2, 24f)
    val mid = a.x + dx * (cut + lead + (run - 2 * cut - 2 * lead) * bend)
    return listOf(
        a, Offset(mid - dx * cut, a.y), Offset(mid, a.y + dy * cut),
        Offset(mid, b.y - dy * cut), Offset(mid + dx * cut, b.y), b,
    ).distinct().map { it.oriented() }
}

/** The same viewport transform drives placement and both swipe directions. */
internal class DomainLayout(val size: Size) {
    val diameter = minOf(size.minDimension, 440f) * 0.22f
    val middle = Offset(size.width / 2, size.height / 2)
    val radius = middle - Offset(diameter, diameter) * 0.68f

    fun position(anchor: Offset) = Offset(anchor.x * radius.x, anchor.y * radius.y)
    fun strokeLength(anchor: Offset) = position(anchor).getDistance().coerceIn(80f, 280f)
}

/** Choose a separate hub pin from the resting bearing, even during a drag. */
internal fun chipTracks(anchor: Offset, end: Offset, diameter: Float): List<Track> {
    val vertical = abs(anchor.y) > 0.6f
    val axis = if (vertical) Offset(0f, sign(anchor.y)) else Offset(sign(anchor.x), 0f)
    val cross = if (vertical) Offset(sign(anchor.x), 0f) else Offset(0f, sign(anchor.y))
    val pin = (axis * 0.36f + cross * 0.14f) * diameter
    val terminal = end - axis * (diameter / 2)
    val gap = (terminal - pin).dot(axis)
    if (gap < 2f) return emptyList()
    val path = steppedTrace(pin, terminal, vertical, 0.5f + 0.2f * anchor.x)
    val lanes = when {
        diameter < 48f || gap < 30f -> 1
        gap < 86f -> 2
        else -> 3
    }
    return path.tracks(lanes)
}
