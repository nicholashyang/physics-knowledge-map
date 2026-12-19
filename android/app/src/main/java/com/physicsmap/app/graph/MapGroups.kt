package com.physicsmap.app.graph

import androidx.compose.ui.geometry.Offset
import com.physicsmap.app.data.model.PhysicsDomain
import com.physicsmap.app.data.model.PhysicsModule
import com.physicsmap.app.data.model.PhysicsNode
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

internal data class MapGroup(
    val id: String,
    val title: String,
    val nodes: List<PhysicsNode>,
    val anchor: Offset,
) {
    val direction = anchor / anchor.getDistance()
}

// Stagger the seven bearings so adjacent icons never form rows or mirrored pairs.
// The coordinates are fractions of the usable half-width and half-height.
private val bearings = listOf(
    Offset(0.24f, -0.98f), Offset(0.97f, -0.47f), Offset(0.81f, 0.27f),
    Offset(0.44f, 0.98f), Offset(-0.74f, 0.76f), Offset(-0.96f, 0.06f),
    Offset(-0.78f, -0.69f),
)

/** Use the same compass bearing for the icon, its module tree and the return gesture. */
internal fun domainAnchor(domains: List<PhysicsDomain>, id: String): Offset {
    val index = domains.sortedBy { it.order }.indexOfFirst { it.id == id }
    if (domains.size == bearings.size) return bearings[index]
    val angle = 2 * PI * index / domains.size - PI / 2
    return Offset(cos(angle).toFloat(), sin(angle).toFloat())
}

internal fun mapGroups(
    domain: PhysicsDomain?,
    domains: List<PhysicsDomain>,
    modules: List<PhysicsModule>,
    nodes: List<PhysicsNode>,
): List<MapGroup> {
    if (domain == null) {
        val members = nodes.groupBy { it.domainId }
        return domains.sortedBy { it.order }.mapNotNull {
            val group = members[it.id] ?: return@mapNotNull null
            MapGroup(it.id, it.name, group, domainAnchor(domains, it.id))
        }
    }
    val members = nodes.filter { it.domainId == domain.id }.groupBy { it.moduleId }
    val titles = modules.associate { it.id to it.title }
    val anchor = domainAnchor(domains, domain.id)
    return members.keys.sortedBy { domain.moduleIds.indexOf(it) }.map {
        MapGroup(it, titles[it] ?: it, members.getValue(it), anchor)
    }
}

private fun Offset.alignment(direction: Offset) = x * direction.x + y * direction.y

/** The displacement is measured in units of the horizontal and vertical orbit radii. */
internal fun List<MapGroup>.focusAt(drag: Offset, threshold: Float = 0.22f): MapGroup? {
    val distance = drag.getDistance()
    if (distance < threshold) return null
    return maxByOrNull { drag.alignment(it.direction) }
        ?.takeIf { drag.alignment(it.direction) >= 0.75f * distance }
}

internal fun isReturnSwipe(drag: Offset, direction: Offset, threshold: Float = 0.25f): Boolean =
    drag.getDistance() >= threshold && drag.alignment(-direction) >= 0.78f * drag.getDistance()

/** A stroke is measured from the original down event in screen dp, even across a level change. */
internal class MapDrag(
    private val groups: List<MapGroup>,
    private val layout: DomainLayout,
    initial: MapGroup?,
    private val start: Float,
    private val wasOpening: Boolean,
) {
    var focus = initial
        private set
    var progress = start
        private set
    private var opening = wasOpening
    private var extreme = start
    private var span = 1f
    private var tracking = false

    fun move(delta: Offset) {
        // Pick a bearing in orbit space, then follow its actual on-screen axis.
        if (start == 0f && (focus == null || progress < 0.12f)) {
            val radius = layout.radius
            focus = groups.focusAt(Offset(delta.x / radius.x, delta.y / radius.y), threshold = 0.01f)
        }
        val group = focus ?: run {
            progress = 0f
            return
        }
        val vector = layout.position(group.anchor)
        val axis = vector / vector.getDistance().coerceAtLeast(1f)
        if (!tracking && start == 1f && !isReturnSwipe(delta, axis, threshold = 0f)) return
        tracking = true
        span = layout.strokeLength(group.anchor)
        progress = (start + delta.alignment(axis) / span).coerceIn(0f, 1f)

        // Ignore finger jitter when deciding which way to finish. The drawing itself is unfiltered.
        if (opening && progress > extreme || !opening && progress < extreme) extreme = progress
        if (abs(progress - extreme) * span >= 8f) {
            opening = progress > extreme
            extreme = progress
        }
    }

    fun releaseOpen(): Boolean {
        if (!tracking) return wasOpening
        val margin = (span * 0.25f).coerceIn(34f, 54f) / span
        return when {
            progress < margin -> false
            progress > 1f - margin -> true
            else -> opening
        }
    }
}
