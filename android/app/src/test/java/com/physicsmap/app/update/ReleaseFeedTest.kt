package com.physicsmap.app.update

import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okio.ByteString.Companion.encodeUtf8
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class ReleaseFeedTest {
    @get:Rule val tmp = TemporaryFolder()
    private val digest = "sha256:${"apk".encodeUtf8().sha256().hex()}"
    private val release = Release("0.10.0", 3, digest)
    private val metadata = """
        {"tag_name":"v0.10.0","draft":false,"prerelease":false,"other":true,"assets":[
          {"name":"notes.txt","state":"uploaded","size":2},
          {"name":"physics-knowledge-map-v0.10.0.apk","state":"uploaded","size":3,
           "digest":"$digest","browser_download_url":"https://example.invalid/not-trusted"}
        ]}
    """.trimIndent()

    @Test fun comparesVersionNumbersNumerically() {
        assertTrue(isNewer("0.10.0", "0.9.9"))
        assertTrue(isNewer("1.0.0", "0.99.99"))
        assertFalse(isNewer("1.0.1", "1.0.1"))
        assertFalse(isNewer("1.2.9", "1.2.10"))
        assertThrows(IllegalArgumentException::class.java) { isNewer("1.0.1-rc1", "1.0.0") }
    }

    @Test fun filtersDraftsPreviewsAndOlderVersions() {
        assertNull(parseRelease(metadata, "0.10.0"))
        assertNull(parseRelease(metadata, "1.0.0"))
        assertNull(parseRelease(metadata.replace("\"draft\":false", "\"draft\":true"), "0.1.0"))
        assertNull(parseRelease(metadata.replace("\"prerelease\":false", "\"prerelease\":true"), "0.1.0"))
    }

    @Test fun automaticChecksAreThrottledAndNeverAutoDownloadOnMeteredNetworks() {
        assertFalse(shouldFetchRelease(manual = false, download = false, ageMillis = 1000))
        assertTrue(shouldFetchRelease(manual = false, download = false, ageMillis = 12 * 3600 * 1000L))
        assertTrue(shouldFetchRelease(manual = false, download = false, ageMillis = -1))
        assertTrue(shouldFetchRelease(manual = true, download = false, ageMillis = 1000))
        assertFalse(shouldFetchRelease(manual = true, download = true, ageMillis = 1000))
        assertFalse(canDownload(explicit = false, automatic = true, metered = true))
        assertFalse(canDownload(explicit = false, automatic = false, metered = false))
        assertTrue(canDownload(explicit = false, automatic = true, metered = false))
        assertTrue(canDownload(explicit = true, automatic = false, metered = true))
    }

    @Test fun requiresOnePublishedApkWithBoundedSizeAndDigest() {
        assertEquals(release, parseRelease(metadata, "0.1.0"))
        for (invalid in listOf(
            metadata.replace(".apk", "-debug.apk"),
            metadata.replace("uploaded", "open"),
            metadata.replace(digest, ""),
            metadata.replace("\"size\":3", "\"size\":999999999"),
            metadata.replace("0.10.0", "../0.10.0"),
        )) {
            assertThrows(Exception::class.java) { parseRelease(invalid, "0.1.0") }
        }
    }

    @Test fun rejectsWrongDigestTruncationAndExcessBytes() {
        for (data in listOf("bad", "ap", "apks")) {
            assertThrows(RuntimeException::class.java) {
                copyVerified(data.byteInputStream(), tmp.newFile(), release) {}
            }
        }
    }

    @Test fun requiresSameApplicationAndSigningCertificateAndIncreasedCode() {
        val current = ApkIdentity("com.physicsmap.app", "0.1.1", 2, setOf("local".encodeUtf8()))
        val next = current.copy(version = "0.10.0", code = 3)
        current.verifyUpgrade(next, release.version)
        for (invalid in listOf(
            next.copy(name = "other.app"),
            next.copy(version = "0.9.0"),
            next.copy(code = 2),
            next.copy(code = 1),
            next.copy(signers = setOf("other".encodeUtf8())),
            next.copy(signers = emptySet()),
        )) {
            assertThrows(IllegalStateException::class.java) { current.verifyUpgrade(invalid, release.version) }
        }
    }

    @Test fun fetchesOnlyFromFixedRepoAndVerifiesDownload() {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody(metadata))
            server.enqueue(MockResponse().setBody("apk"))
            val urls = mutableListOf<String>()
            val client = OkHttpClient.Builder().addInterceptor { chain ->
                urls.add(chain.request().url.toString())
                chain.proceed(chain.request().newBuilder().url(server.url("/")).build())
            }.build()
            val feed = ReleaseFeed(client)
            val next = feed.latest("0.1.1")!!
            val file = tmp.newFile()
            val progress = mutableListOf<Int>()
            feed.download(next, file) { progress.add(it) }
            assertEquals("apk", file.readText())
            file.writeText("bad")
            assertThrows(IllegalStateException::class.java) { next.verifyFile(file) }
            assertEquals(100, progress.last())
            assertEquals(listOf(
                "https://api.github.com/repos/nicholashyang/physics-knowledge-map/releases/latest",
                "https://github.com/nicholashyang/physics-knowledge-map/releases/download/v0.10.0/physics-knowledge-map-v0.10.0.apk",
            ), urls)
        }
    }
}
