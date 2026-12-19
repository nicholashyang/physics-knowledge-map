package com.physicsmap.app

import com.physicsmap.app.data.repository.GraphParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class KnowledgeGraphParserTest {

    @Test
    fun parsesBundled340NodeKnowledgeGraph() {
        val assetFile = File("src/main/assets/knowledge_graph.json")
        assertTrue("knowledge_graph.json should exist at ${assetFile.absolutePath}", assetFile.exists())

        val graph = GraphParser.parse(assetFile.readText(Charsets.UTF_8))

        assertEquals(7, graph.domains.size)
        assertEquals(50, graph.modules.size)
        assertEquals(340, graph.nodes.size)
        assertEquals(7, graph.bridges.size)
        assertEquals(176, graph.nodes.count { it.tier == "core" })
        assertEquals(130, graph.nodes.count { it.tier == "branch" })
        assertEquals(34, graph.nodes.count { it.tier == "interface" })

        val f14 = graph.nodes.firstOrNull { it.id == "F1.4" }
        assertNotNull("F1.4 must exist", f14)
        assertTrue(f14!!.coreTopics.isNotEmpty())
        assertTrue(f14.checkpoints.l2.isNotBlank())
        assertTrue(f14.checkpoints.l3.isNotBlank())
        assertTrue(f14.falseKnownTraps.isNotEmpty())
        assertTrue(f14.references.isNotEmpty())
    }
}
