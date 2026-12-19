package com.physicsmap.app

import com.physicsmap.app.data.repository.GraphFiles
import com.physicsmap.app.data.repository.GraphParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.File

class KnowledgeGraphParserTest {

    @Test fun rejectsInvalidNumbersDependenciesAndEmptyGoals() {
        val g = GraphParser.parse(File("src/main/assets/knowledge_graph.json").readText())
        val first = g.nodes.first()
        val rest = g.nodes.drop(1)
        val selfLoop = first.copy(prerequisites = first.prerequisites + first.id, unlocks = first.unlocks + first.id)
        for (bad in listOf(
            g.copy(nodes = rest + rest.first()),
            g.copy(nodes = rest + first.copy(checkpoints = first.checkpoints.copy(l4 = " "))),
            g.copy(nodes = rest + selfLoop),
            g.copy(nodes = rest + first.copy(unlocks = first.unlocks + "unknown")),
            g.copy(stats = g.stats.copy(coreCount = 0)),
            g.copy(bridges = g.bridges.drop(1) + g.bridges.last()),
        )) assertThrows(IllegalArgumentException::class.java) { GraphFiles.validate(bad) }
    }

    @Test
    fun parsesBundled340NodeKnowledgeGraph() {
        val assetFile = File("src/main/assets/knowledge_graph.json")
        assertTrue("knowledge_graph.json should exist at ${assetFile.absolutePath}", assetFile.exists())

        val graph = GraphParser.parse(assetFile.readText(Charsets.UTF_8))

        GraphFiles.validate(graph)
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
