package com.physicsmap.app

import com.physicsmap.app.data.model.MasteryLevel
import com.physicsmap.app.data.model.NodeProgress
import com.physicsmap.app.data.model.PhysicsDomain
import com.physicsmap.app.data.model.PhysicsNode
import com.physicsmap.app.data.model.KnowledgeGraph
import com.physicsmap.app.data.repository.GraphParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExportFormatterTest {

    @Test
    fun backupJsonRoundTripsAndMarkdownContainsSections() {
        val progress = mapOf(
            "F1.4" to NodeProgress(
                nodeId = "F1.4",
                mastery = MasteryLevel.L3,
                isBlockingGap = true,
                isFalseKnown = true,
                blockingGapNote = "需补齐复分析留数",
                falseKnownNote = "混淆 UV/IR",
                lastCalibratedAt = 1766000000000L,
                lastSummary = "完成单圈自检",
            ),
        )
        val raw = GraphParser.formatBackupJson("4.0", progress, 1766000000000L)
        val parsed = GraphParser.parseBackupJson(raw)
        assertEquals(1, parsed.nodes.size)
        assertEquals(MasteryLevel.L3, parsed.nodes.first().mastery)
        assertTrue(parsed.nodes.first().isFalseKnown)

        val graph = KnowledgeGraph(
            version = "4.0",
            domains = listOf(PhysicsDomain("01_Foundations", "公共数学物理与高阶底座", "Foundations", "F", 1)),
            nodes = listOf(PhysicsNode("F1.4", "01_Foundations", "F1", "维数正规化与紫外重整化")),
        )
        val md = GraphParser.formatCalibrationLogMarkdown(graph, progress, 1766000000000L)
        assertTrue(md.contains("# 现代理论物理知识边界校准日志"))
        assertTrue(md.contains("P0 阻塞盲区"))
        assertTrue(md.contains("伪熟练档案"))
        assertTrue(md.contains("F1.4"))
        assertTrue(md.contains("混淆 UV/IR"))
    }
}
