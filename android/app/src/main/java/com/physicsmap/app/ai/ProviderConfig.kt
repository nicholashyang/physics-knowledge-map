package com.physicsmap.app.ai

import com.physicsmap.app.data.model.AiProviderProfile
import com.physicsmap.app.data.model.AiProviderProtocol
import com.physicsmap.app.data.model.AiProviderProtocol.ANTHROPIC_CLAUDE
import com.physicsmap.app.data.model.AiProviderProtocol.GOOGLE_GEMINI
import com.physicsmap.app.data.model.AiProviderProtocol.OPENAI
import com.physicsmap.app.data.model.AiProviderProtocol.OPENAI_COMPATIBLE
import com.physicsmap.app.data.model.OpenAiEndpoint
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import java.util.UUID

val AiProviderProtocol.usesOpenAiFormat get() = this == OPENAI || this == OPENAI_COMPATIBLE

/** Only the official tab can use api.openai.com, and it cannot be redirected to a custom host. */
object ProviderConfig {
    private val localHosts = setOf("localhost", "127.0.0.1", "::1")
    private val deepSeekModels = listOf("deepseek-flash", "deepseek-v4-pro")

    private fun profile(protocol: AiProviderProtocol, id: String) =
        AiProviderProfile(id, protocol.displayName, protocol, protocol.defaultBaseUrl, protocol.defaultModel)

    fun defaults() = listOf(
        profile(OPENAI, "default_openai"),
        profile(GOOGLE_GEMINI, "default_gemini"),
        profile(ANTHROPIC_CLAUDE, "default_claude"),
        AiProviderProfile("default_deepseek", "DeepSeek", OPENAI_COMPATIBLE, "https://api.deepseek.com", deepSeekModels.first()),
    )

    fun newProfile(protocol: AiProviderProtocol) = profile(protocol, "profile_${UUID.randomUUID()}")
        .copy(name = "${protocol.shortCode} 新配置")

    fun migrate(saved: AiProviderProfile): AiProviderProfile {
        // Legacy settings sometimes include the entire route. Preserve the origin and gateway prefix.
        val raw = saved.baseUrl.trim().trimEnd('/')
        val url = raw.toHttpUrlOrNull() ?: return saved
        val endpoint = OpenAiEndpoint.entries.firstOrNull { url.encodedPath.endsWith("/${it.path}") }
        val old = if (saved.protocol == OPENAI_COMPATIBLE && endpoint != null && url.isHttps &&
            url.query == null && url.fragment == null && raw.endsWith("/${endpoint.path}")
        ) saved.copy(baseUrl = raw.removeSuffix("/${endpoint.path}"), endpoint = endpoint) else saved
        val base = old.baseUrl.trim().trimEnd('/')
        if (old.protocol.usesOpenAiFormat && url.host == "api.openai.com" && url.isHttps &&
            url.port == 443 && url.username.isEmpty() && url.password.isEmpty() &&
            url.query == null && url.fragment == null &&
            url.encodedPath in setOf("/", "/v1", "/v1/chat/completions", "/v1/responses")
        ) {
            val model = old.model.trim()
            return old.copy(
                name = when (old.name) {
                    "OpenAI 兼容", "Gemini 主力", "Claude 深度推导", "DeepSeek" -> OPENAI.displayName
                    else -> old.name
                },
                protocol = OPENAI,
                baseUrl = OPENAI.defaultBaseUrl,
                model = if (model.isBlank() || wrongOpenAiModel(model) ||
                    (old.protocol == OPENAI_COMPATIBLE && model == "gpt-4.1")
                ) OPENAI.defaultModel else model,
                endpoint = endpoint ?: old.endpoint,
            )
        }
        if (old.protocol == ANTHROPIC_CLAUDE && base == ANTHROPIC_CLAUDE.defaultBaseUrl) {
            return old.copy(model = when (old.model) {
                "claude-sonnet-4-5", "claude-sonnet-4-5-20250929" -> ANTHROPIC_CLAUDE.defaultModel
                "claude-opus-4-1", "claude-opus-4-1-20250805" -> "claude-opus-5-5"
                else -> old.model
            })
        }
        if (old.protocol == OPENAI_COMPATIBLE && url.host == "api.deepseek.com" &&
            old.model in setOf("deepseek-reasoner", "deepseek-chat")
        ) return old.copy(model = deepSeekModels.first())
        return old
    }

    fun isDeepSeek(profile: AiProviderProfile) = profile.protocol == OPENAI_COMPATIBLE &&
        profile.baseUrl.trim().toHttpUrlOrNull()?.host == "api.deepseek.com"

    fun models(profile: AiProviderProfile): List<String> {
        val base = profile.baseUrl.trim().trimEnd('/')
        return when {
            isDeepSeek(profile) -> deepSeekModels
            base == profile.protocol.defaultBaseUrl -> profile.protocol.presetModels
            else -> emptyList()
        }
    }

    fun addressProblem(profile: AiProviderProfile): String? {
        val raw = profile.baseUrl.trim()
        val url = raw.toHttpUrlOrNull() ?: return "请填写完整的服务地址"
        if (!raw.startsWith("${url.scheme}://", ignoreCase = true) || raw.length > 2048 ||
            raw.any { it.isISOControl() } || raw.substringAfter("://").startsWith('/')
        ) return "请填写完整的服务地址"
        if (raw.any(Char::isWhitespace) || '\\' in raw || url.username.isNotEmpty() ||
            url.password.isNotEmpty() || url.query != null || url.fragment != null
        ) return "地址不能包含凭据、空格、查询参数或片段"
        if (profile.protocol == OPENAI && raw.trimEnd('/') != OPENAI.defaultBaseUrl) {
            return "OpenAI 官方地址固定，第三方地址请使用「兼容」"
        }
        if (url.host.trimEnd('.') == "api.openai.com" && profile.protocol != OPENAI) {
            return "请切换到 OpenAI 官方配置"
        }
        if (!url.isHttps && (url.host !in localHosts || profile.protocol != OPENAI_COMPATIBLE)) {
            return "请使用 HTTPS，只有本机无密钥服务可使用 HTTP"
        }
        if (profile.protocol.usesOpenAiFormat && OpenAiEndpoint.entries.any { raw.trimEnd('/').endsWith("/${it.path}") }) {
            return "请只填写基础地址，应用会自动添加接口路径"
        }
        return null
    }

    // Bind a secret to the profile, protocol and canonical base (including port and path).
    fun scope(profile: AiProviderProfile): String? {
        if (addressProblem(profile) != null) return null
        val base = profile.baseUrl.trim().toHttpUrlOrNull() ?: return null
        if (!base.isHttps) return null
        return "${profile.protocol.name}|${base.toString().trimEnd('/')}"
    }

    private fun wrongOpenAiModel(model: String) =
        model.startsWith("deepseek-", true) || model.startsWith("claude-", true) ||
            model.startsWith("gemini-", true) || model == "o3-mini"

    fun modelProblem(profile: AiProviderProfile): String? {
        val model = profile.model.trim()
        if (model.isEmpty() || model.length > 256 || model.any { it.isWhitespace() || it.isISOControl() }) {
            return "请填写有效的模型名称"
        }
        if (profile.protocol == GOOGLE_GEMINI && !Regex("[a-zA-Z0-9_.-]+").matches(model)) {
            return "请填写 Gemini 模型名称，不含 models/ 前缀"
        }
        if (profile.protocol == OPENAI && wrongOpenAiModel(model)) return "此模型不适用于 OpenAI 官方接口，请选择可用模型"
        return null
    }

    fun problem(profile: AiProviderProfile, key: String): String? {
        addressProblem(profile)?.let { return it }
        modelProblem(profile)?.let { return it }
        val host = profile.baseUrl.trim().toHttpUrlOrNull()?.host
        if (key.isBlank() && (profile.protocol != OPENAI_COMPATIBLE || host == "api.deepseek.com")) {
            return "请先填写 ${profile.name} 的 API Key"
        }
        if (key.isNotBlank() && scope(profile) == null) return "此地址不能使用 API Key"
        if (key.trim().any { it.code !in 33..126 } || key.length > 4096) {
            return "请只粘贴密钥本身，去掉 Bearer 前缀和空格"
        }
        return null
    }
}
