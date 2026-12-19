package com.physicsmap.app.ai

import com.physicsmap.app.data.model.GradingProposal
import com.physicsmap.app.data.model.MasteryLevel
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

object GradingProposalParser {

    private val json = Json { ignoreUnknownKeys = true }
    private val fencedRegex = Regex("```grading_json\\s*(\\{[\\s\\S]*?\\})\\s*```", RegexOption.IGNORE_CASE)

    @Serializable
    private data class RawGradingPayload(
        val proposedLevel: String,
        val isBlockingGap: Boolean = false,
        val isFalseKnown: Boolean = false,
        val falseKnownNote: String = "",
        val blockingGapNote: String = "",
        val summary: String = "",
    )

    fun extract(text: String): GradingProposal? {
        val match = fencedRegex.find(text) ?: return null
        val payloadJson = match.groupValues.getOrNull(1) ?: return null
        return parse(payloadJson)
    }

    fun parse(payloadJson: String): GradingProposal? {
        return runCatching {
            val raw = json.decodeFromString<RawGradingPayload>(payloadJson)
            val level = MasteryLevel.fromCode(raw.proposedLevel)
            if (!level.isCalibrated) return null
            GradingProposal(
                proposedLevel = level,
                falseKnownNote = raw.falseKnownNote.trim(),
                blockingGapNote = raw.blockingGapNote.trim(),
                summary = raw.summary.trim(),
                isBlockingGap = raw.isBlockingGap || raw.blockingGapNote.isNotBlank(),
                isFalseKnown = raw.isFalseKnown || raw.falseKnownNote.isNotBlank(),
            )
        }.getOrNull()
    }

    fun stripGradingBlock(text: String): String {
        return fencedRegex.replace(text, "").trim()
    }
}
