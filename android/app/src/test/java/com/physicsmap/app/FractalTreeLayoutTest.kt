package com.physicsmap.app

import com.physicsmap.app.data.model.ConceptualBridge
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.graph.FractalEdgeKind
import com.physicsmap.app.graph.FractalTreeLayout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FractalTreeLayoutTest {

    @Test
    fun centersFocusNodeAtOriginAndScalesSubBranches() {
        val nodes = listOf(
            PhysicsNode("F1.4", "01_Foundations", "F1", "DimReg", prerequisites = listOf("F1.2"), unlocks = listOf("QCD1.1", "CM3.1")),
            PhysicsNode("F1.2", "01_Foundations", "F1", "Path Integral", unlocks = listOf("F1.4", "F1.3")),
            PhysicsNode("F1.3", "01_Foundations", "F1", "Feynman Rules", prerequisites = listOf("F1.2")),
            PhysicsNode("QCD1.1", "02_HEP_PH_QCD", "QCD1", "QCD", prerequisites = listOf("F1.4"), unlocks = listOf("QCD3.1")),
            PhysicsNode("QCD3.1", "02_HEP_PH_QCD", "QCD3", "RG", prerequisites = listOf("QCD1.1")),
            PhysicsNode("CM3.1", "06_Condensed_Matter", "CM3", "Wilson RG", prerequisites = listOf("F1.4")),
        )
        val bridges = listOf(
            ConceptualBridge("B1", "RG Bridge", listOf("QCD3.1", "CM3.1")),
        )

        val scene = FractalTreeLayout.compute(nodes, bridges, focusedNodeId = "F1.4")
        val focus = scene.placements.first { it.node.id == "F1.4" }

        assertEquals(0f, focus.x, 0.001f)
        assertEquals(0f, focus.y, 0.001f)
        assertEquals(0, focus.hop)
        assertEquals(1.0f, focus.scale, 0.001f)

        val hop1 = scene.placements.filter { it.hop == 1 }
        val hop2 = scene.placements.filter { it.hop == 2 }
        assertTrue(hop1.isNotEmpty())
        assertTrue(hop2.isNotEmpty())
        assertTrue(hop2.first().scale < hop1.first().scale)
        assertTrue(scene.edges.any { it.kind == FractalEdgeKind.CONCEPTUAL_BRIDGE })

        // No NaN or infinite coordinates
        assertFalse(scene.placements.any { it.x.isNaN() || it.y.isNaN() || it.x.isInfinite() || it.y.isInfinite() })
    }
}
