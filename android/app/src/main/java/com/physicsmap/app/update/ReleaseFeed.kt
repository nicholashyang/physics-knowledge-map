package com.physicsmap.app.update

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import okio.ByteString.Companion.toByteString
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.security.MessageDigest
import java.util.concurrent.TimeUnit

private const val REPOSITORY = "nicholashyang/physics-knowledge-map"
private const val MAX_BYTES = 150L * 1024 * 1024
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
internal data class Release(val version: String, val size: Long, val digest: String) {
    init {
        require(versionPattern.matches(version) && size in 1..MAX_BYTES) { "安装包信息不正确" }
        require(Regex("sha256:[0-9a-f]{64}").matches(digest)) { "缺少有效的安装包校验值" }
    }

    val url get() = "https://github.com/$REPOSITORY/releases/download/v$version/physics-knowledge-map-v$version.apk"

    fun verifyFile(file: File) {
        check(file.length() == size) { "安装包不完整" }
        val sha256 = MessageDigest.getInstance("SHA-256")
        file.forEachBlock(64 * 1024) { bytes, count -> sha256.update(bytes, 0, count) }
        check("sha256:${sha256.digest().toByteString().hex()}" == digest) { "安装包校验失败，请重新下载" }
    }
}

@Serializable
private data class GitHubRelease(
    val tag_name: String,
    val draft: Boolean,
    val prerelease: Boolean,
    val assets: List<Asset>,
) {
    @Serializable
    data class Asset(val name: String, val state: String, val size: Long, val digest: String? = null)
}

internal fun parseRelease(body: String, installed: String): Release? {
    val release = json.decodeFromString<GitHubRelease>(body)
    if (release.draft || release.prerelease) return null
    val tag = release.tag_name
    require(tag.startsWith("v")) { "无法识别发布版本" }
    val version = tag.drop(1)
    if (!isNewer(version, installed)) return null
    val apk = release.assets.singleOrNull {
        it.name == "physics-knowledge-map-$tag.apk" && it.state == "uploaded"
    } ?: error("新版尚未提供正式安装包")
    return Release(version, apk.size, apk.digest.orEmpty())
}

internal class ReleaseFeed(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .followSslRedirects(false)
        .readTimeout(45, TimeUnit.SECONDS)
        .callTimeout(8, TimeUnit.MINUTES)
        .build(),
) {
    fun latest(installed: String): Release? {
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

    fun download(release: Release, target: File, onProgress: (Int) -> Unit) {
        val request = Request.Builder().url(release.url).build()
        client.newCall(request).execute().use { response ->
            if (response.code != 200) throw IOException("下载失败（${response.code}）")
            copyVerified(response.body!!.byteStream(), target, release, onProgress)
        }
    }
}

// Always write to a private staging file. Only a validated package can be promoted for installation.
internal fun copyVerified(input: InputStream, target: File, release: Release, onProgress: (Int) -> Unit) {
    val bytes = ByteArray(64 * 1024)
    var received = 0L
    var lastPercent = -1
    target.outputStream().buffered().use { out ->
        while (true) {
            val count = input.read(bytes)
            if (count < 0) break
            received += count
            require(received <= release.size) { "安装包大小不符" }
            out.write(bytes, 0, count)
            val percent = (100 * received / release.size).toInt()
            if (percent != lastPercent) {
                onProgress(percent)
                lastPercent = percent
            }
        }
    }
    release.verifyFile(target)
}
