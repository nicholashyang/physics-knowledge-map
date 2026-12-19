package com.physicsmap.app.update

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.TimeUnit

private const val REPOSITORY = "nicholashyang/physics-knowledge-map"
internal const val RELEASES_URL = "https://github.com/$REPOSITORY/releases/latest"
private val versionPattern = Regex("""(0|[1-9]\d{0,8})\.(0|[1-9]\d{0,8})\.(0|[1-9]\d{0,8})""")
private val json = Json { ignoreUnknownKeys = true }

internal fun isNewer(candidate: String, installed: String): Boolean {
    require(versionPattern.matches(candidate) && versionPattern.matches(installed)) { "版本号格式不正确" }
    for ((a, b) in candidate.split('.').zip(installed.split('.'))) {
        if (a != b) return a.toInt() > b.toInt()
    }
    return false
}

@Serializable
private data class GitHubRelease(
    val tag_name: String,
    val draft: Boolean,
    val prerelease: Boolean,
    val assets: List<Asset>,
) {
    @Serializable
    data class Asset(val name: String, val state: String)
}

internal fun parseRelease(body: String, installed: String): String? {
    val release = json.decodeFromString<GitHubRelease>(body)
    if (release.draft || release.prerelease) return null
    val tag = release.tag_name
    require(tag.startsWith("v")) { "无法识别发布版本" }
    val version = tag.drop(1)
    if (!isNewer(version, installed)) return null
    check(release.assets.any {
        it.name == "physics-knowledge-map-$tag-release.apk" && it.state == "uploaded"
    }) { "新版尚未提供正式安装包" }
    return version
}

internal class ReleaseFeed(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .followRedirects(false)
        .callTimeout(20, TimeUnit.SECONDS)
        .build(),
) {
    fun latest(installed: String): String? {
        val request = Request.Builder()
            .url("https://api.github.com/repos/$REPOSITORY/releases/latest")
            .header("Accept", "application/vnd.github+json")
            .build()
        return client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw IOException("无法检查更新（${response.code}）")
            val data = response.body!!.source()
            if (data.request(2L * 1024 * 1024 + 1)) throw IOException("版本信息过大")
            parseRelease(data.readUtf8(), installed)
        }
    }
}
