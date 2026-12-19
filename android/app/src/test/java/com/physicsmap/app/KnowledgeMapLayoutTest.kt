package com.physicsmap.app

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import com.physicsmap.app.data.repository.GraphParser
import com.physicsmap.app.graph.CircuitLayout
import com.physicsmap.app.graph.CircuitTiming
import com.physicsmap.app.graph.DomainCamera
import com.physicsmap.app.graph.DomainLayout
import com.physicsmap.app.graph.DomainTiming
import com.physicsmap.app.graph.MapDrag
import com.physicsmap.app.graph.chipTracks
import com.physicsmap.app.graph.focusAt
import com.physicsmap.app.graph.isReturnSwipe
import com.physicsmap.app.graph.mapGroups
import java.io.File
import kotlin.math.abs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KnowledgeMapLayoutTest {
    private val graph = GraphParser.parse(File("src/main/assets/knowledge_graph.json").readText())
    private val overview = mapGroups(null, graph.domains, graph.modules, graph.nodes)

    @Test fun everyModuleContainsExactlyItsOwnNodes() {
        assertEquals(7, overview.size)
        val visited = mutableSetOf<String>()
        var count = 0
        for (group in overview) {
            val domain = graph.domains.single { it.id == group.id }
            val modules = mapGroups(domain, graph.domains, graph.modules, group.nodes)
            assertEquals(domain.moduleIds, modules.map { it.id })
            for (module in modules) {
                assertEquals(group.direction, module.direction)
                assertEquals(graph.modules.single { it.id == module.id }.nodeIds, module.nodes.map { it.id })
                count++
                for (node in module.nodes) {
                    assertEquals(domain.id, node.domainId)
                    assertEquals(module.id, node.moduleId)
                    assertTrue(visited.add(node.id))
                }
            }
        }
        assertEquals(50, count)
        assertEquals(340, visited.size)
    }

    @Test fun swipeFollowsTheIconAndOnlyOppositeMotionReturns() {
        for (group in overview) {
            val d = group.direction
            assertNull(overview.focusAt(d * 0.1f))
            assertEquals(group, overview.focusAt(d * 0.6f))
            assertTrue(isReturnSwipe(-d, d))
            assertFalse(isReturnSwipe(d, d))
            assertFalse(isReturnSwipe(-d * 0.1f, d))
            assertFalse(isReturnSwipe(Offset(d.y, -d.x), d))
        }
    }

    @Test fun oneStrokeScrubsBothLevelsInEitherDirectionWithoutDependingOnEventRate() {
        for (size in listOf(
            Size(320f, 355f), Size(390f, 634f), Size(568f, 205f), Size(820f, 990f),
            Size(656f, 480f), Size(720f, 700f), Size(840f, 520f), Size(960f, 580f),
        )) {
            val layout = DomainLayout(size)
            for (group in overview) {
                val icon = layout.position(group.anchor)
                val axis = icon / icon.getDistance()
                val stroke = axis * layout.strokeLength(group.anchor)
                val forward = MapDrag(overview, layout, null, 0f, false)
                val backward = MapDrag(overview, layout, group, 1f, true)
                backward.move(Offset(stroke.y, -stroke.x))
                assertEquals(1f, backward.progress, 0f)
                backward.move(-stroke * 0.1f)
                for (p in listOf(0.2f, 0.82f, 0.61f, 0.32f, 1f, 0.75f, 0.02f, 0f)) {
                    forward.move(stroke * p)
                    backward.move(stroke * (p - 1f))
                    assertEquals(p, forward.progress, 0.0001f)
                    assertEquals(p, backward.progress, 0.0001f)
                    if (p > 0f) assertEquals(group.id, forward.focus?.id)
                }
                assertFalse(forward.releaseOpen())
                assertFalse(backward.releaseOpen())
                for (i in 1..100) forward.move(stroke * (i / 100f))
                assertTrue(forward.releaseOpen())
                assertEquals(1f, forward.progress, 0.0001f)
                assertEquals(group.id, forward.focus?.id)
            }
        }
    }

    @Test fun grabbingAPartialTransitionStartsAtTheCurrentFrameAndReversesOnRelease() {
        val layout = DomainLayout(Size(390f, 630f))
        for (group in overview) {
            val icon = layout.position(group.anchor)
            val axis = icon / icon.getDistance()
            val drag = MapDrag(overview, layout, group, 0.5f, true)
            drag.move(Offset.Zero)
            assertEquals(0.5f, drag.progress, 0f)
            drag.move(axis * -12f)
            assertFalse(drag.releaseOpen())
            drag.move(axis * -10f)
            assertFalse(drag.releaseOpen())
            drag.move(axis * 12f)
            assertTrue(drag.releaseOpen())
            drag.move(Offset.Zero)
            assertEquals(0.5f, drag.progress, 0f)
            assertFalse(drag.releaseOpen())
        }
    }

    @Test fun filtersKeepTheSameBearingAndOnlyShowMatchingModules() {
        val only = graph.nodes.last()
        val domains = mapGroups(null, graph.domains, graph.modules, listOf(only))
        val domain = graph.domains.single { it.id == only.domainId }
        assertEquals(overview.last().direction, domains.single().direction)
        assertNull(domains.focusAt(-domains.single().direction))
        val modules = mapGroups(domain, graph.domains, graph.modules, listOf(only))
        assertEquals(only.moduleId, modules.single().id)
        assertEquals(listOf(only), modules.single().nodes)
    }

    @Test fun chargeReachesTheIconBeforeTheFirstModuleAndLandsInTheSamePlace() {
        assertEquals(0.5f, DomainTiming.power(DomainTiming.charge / 2), 0.001f)
        assertEquals(0f, DomainTiming.zoom(DomainTiming.charge), 0f)
        assertEquals(1f, DomainTiming.power(DomainTiming.charge), 0f)
        assertEquals(1f, DomainTiming.zoom(DomainTiming.end), 0f)
        assertEquals(0f, DomainTiming.modules(DomainTiming.end), 0f)
        assertEquals(1f, DomainTiming.modules(1f), 0f)
        val layout = DomainLayout(Size(390f, 630f))
        for (group in overview) {
            val icon = layout.position(group.anchor)
            val wires = chipTracks(group.anchor, icon, layout.diameter)
            val pin = wires[wires.size / 2].points.last()
            val tree = CircuitLayout(layout.size, group.direction, 6, group.id.hashCode())
            val camera = DomainCamera(layout, group.anchor, pin, tree, CircuitTiming(tree, group.direction))
            assertEquals(icon, camera.position(0f))
            val tip = camera.position(DomainTiming.charge) + (pin - icon) * DomainTiming.chargedScale
            val finger = icon * DomainTiming.charge
            assertEquals(16f, (tip - finger).getDistance(), 0.001f)
            assertTrue((camera.position(1f) + layout.middle - tree.root).getDistance() < 0.001f)
        }
    }

    @Test fun modulesOpenAfterTheirIncomingWireAndCloseInReverseOrder() {
        for (domain in overview) {
            val count = domain.nodes.distinctBy { it.moduleId }.size
            val layout = CircuitLayout(Size(390f, 634f), domain.direction, count, domain.id.hashCode())
            val timing = CircuitTiming(layout, domain.direction)
            val departures = mutableSetOf<Pair<Int, Float>>()
            layout.branches.forEachIndexed { i, branch ->
                val stage = timing.branches[i]
                assertTrue(departures.add(branch.parent to stage.start))
                assertEquals(0f, stage.power(stage.start), 0f)
                assertEquals(0.5f, stage.power((stage.start + stage.arrival) / 2), 0.001f)
                assertEquals(1f, stage.power(stage.arrival), 0f)
                assertEquals(0f, stage.reveal(stage.arrival), 0f)
                assertEquals(1f, stage.reveal(timing.end), 0f)
                if (branch.parent >= 0) {
                    val parent = timing.branches[branch.parent]
                    assertTrue(parent.reveal(stage.start) > 0.5f)
                    assertEquals(0f, stage.power(parent.arrival), 0f)
                }
            }
        }
    }

    @Test fun circuitTracesUseStraightAndDiagonalRunsAndLabelsFit() {
        val sizes = listOf(
            Size(320f, 305f), Size(320f, 355f), Size(360f, 480f), Size(390f, 630f),
            Size(412f, 682f), Size(520f, 300f), Size(568f, 140f), Size(800f, 200f), Size(820f, 990f),
            Size(360f, 600f), Size(656f, 480f), Size(720f, 700f), Size(840f, 520f), Size(960f, 580f),
        )
        for (size in sizes) {
            for (domain in overview) {
                val d = domain.direction
                val hub = DomainLayout(size)
                val traces = chipTracks(domain.anchor, hub.position(domain.anchor), hub.diameter)
                assertTrue(traces.isNotEmpty())
                for (trace in traces) assertCircuitAngles(trace.points)
                val count = domain.nodes.distinctBy { it.moduleId }.size
                val seed = domain.id.hashCode()
                val layout = CircuitLayout(size, d, count, seed)
                assertEquals(count, layout.branches.size)
                assertEquals(layout.branches, CircuitLayout(size, d, count, seed).branches)
                val tip = layout.branches[layout.trunk.max()].label - layout.root
                assertTrue(tip.x * d.x + tip.y * d.y > 0f)
                val (w, h) = layout.labelSize
                val pin = traces[traces.size / 2].points.last()
                val timing = CircuitTiming(layout, d)
                val camera = DomainCamera(hub, domain.anchor, pin, layout, timing)
                layout.branches.forEachIndexed { index, branch ->
                    val arrival = DomainTiming.end + (1f - DomainTiming.end) * timing.branches[index].arrival / timing.end
                    val atReveal = branch.label + camera.position(arrival) - camera.destination
                    assertTrue(atReveal.x in w / 2..size.width - w / 2)
                    assertTrue(atReveal.y in h / 2..size.height - h / 2)
                    assertTrue(branch.parent in -1 until index)
                    assertEquals((layout.branches.getOrNull(branch.parent)?.depth ?: 0) + 1, branch.depth)
                    for (track in branch.tracks) {
                        assertTrue(track.length > 0)
                        assertCircuitAngles(track.points)
                        assertClearTrack(layout, index, track.points)
                    }
                    assertTrue(branch.label.x in w / 2..size.width - w / 2)
                    assertTrue(branch.label.y in h / 2..size.height - h / 2)
                    for (other in layout.branches.take(index)) {
                        val gap = branch.label - other.label
                        assertTrue(abs(gap.x) >= w || abs(gap.y) >= h)
                    }
                }
            }
        }
    }

    private fun assertClearTrack(layout: CircuitLayout, index: Int, points: List<Offset>) {
        val (w, h) = layout.labelSize
        val parent = layout.branches[index].parent
        val obstacles = layout.branches.filterIndexed { j, _ -> j != index && j != parent }
        for ((a, b) in points.zipWithNext()) {
            val steps = (b - a).getDistance().toInt().coerceAtLeast(1)
            for (step in 0..steps) {
                val point = a + (b - a) * (step.toFloat() / steps)
                for (obstacle in obstacles) {
                    val gap = point - obstacle.label
                    assertTrue("Trace crosses a module at $point", abs(gap.x) >= w / 2 || abs(gap.y) >= h / 2)
                }
            }
        }
    }

    private fun assertCircuitAngles(trace: List<Offset>) {
        for ((a, b) in trace.zipWithNext()) {
            val dx = abs(b.x - a.x)
            val dy = abs(b.y - a.y)
            assertTrue(dx < 0.001f || dy < 0.001f || abs(dx - dy) < 0.001f)
        }
    }
}
