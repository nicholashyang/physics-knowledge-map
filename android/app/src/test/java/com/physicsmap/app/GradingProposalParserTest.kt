package com.physicsmap.app

import com.physicsmap.app.ai.GradingProposalParser
import com.physicsmap.app.data.model.MasteryLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GradingProposalParserTest {

    @Test
    fun extractsValidGradingProposalAndStripsBlock() {
        val text = """
            你的单圈计算方向正确，但混淆了 UV 与 IR 极点。
            ```grading_json
            {"proposedLevel":"L3","isBlockingGap":false,"isFalseKnown":true,"falseKnownNote":"混用 UV/IR","blockingGapNote":"","summary":"掌握主干推导"}
            ```
        """.trimIndent()

        val proposal = GradingProposalParser.extract(text)
        assertNotNull(proposal)
        assertEquals(MasteryLevel.L3, proposal!!.proposedLevel)
        assertTrue(proposal.isFalseKnown)
        assertFalse(proposal.isBlockingGap)
        assertEquals("混用 UV/IR", proposal.falseKnownNote)

        val stripped = GradingProposalParser.stripGradingBlock(text)
        assertFalse(stripped.contains("grading_json"))
        assertTrue(stripped.contains("混淆了 UV 与 IR"))
    }

    @Test
    fun returnsNullOnMalformedOrUntestedPayload() {
        assertNull(GradingProposalParser.parse("{}"))
        assertNull(GradingProposalParser.extract("普通文本没有评定块"))
        assertNull(GradingProposalParser.extract("```grading_json\n{bad json}\n```"))
        assertNull(GradingProposalParser.extract("```grading_json\n{\"proposedLevel\":\"待测\"}\n```"))
    }
}
