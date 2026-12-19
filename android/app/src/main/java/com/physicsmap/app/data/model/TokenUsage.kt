package com.physicsmap.app.data.model

import kotlinx.serialization.Serializable
import java.math.BigDecimal

/** Reads and writes are part of input. Long writes are part of writes. Reasoning is part of output. */
data class TokenUsage(
    val inputTokens: Long,
    val outputTokens: Long,
    val cachedTokens: Long = 0,
    val writeTokens: Long = 0,
    val longWriteTokens: Long = 0,
    val reasoningTokens: Long = 0,
)

/** Integer nanodollars per token, equivalent to thousandths of a dollar per million tokens. */
@Serializable
data class TokenRates(
    val input: Long,
    val cached: Long,
    val output: Long,
    val write: Long = input,
    val longWrite: Long = write,
) {
    fun estimate(usage: TokenUsage): Long = with(usage) {
        (inputTokens - cachedTokens - writeTokens) * input + cachedTokens * cached +
            (writeTokens - longWriteTokens) * write + longWriteTokens * longWrite + outputTokens * output
    }

    companion object {
        fun parseRate(text: String): Long? {
            val value = text.trim()
            if (!value.matches(Regex("""\d{1,5}(\.\d{1,3})?"""))) return null
            return BigDecimal(value).movePointRight(3).longValueExact()
        }
    }
}
