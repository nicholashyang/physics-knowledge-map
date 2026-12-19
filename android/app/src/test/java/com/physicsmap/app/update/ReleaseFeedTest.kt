package com.physicsmap.app.update

import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class ReleaseFeedTest {
    private val metadata = """
        {"tag_name":"v0.10.0","draft":false,"prerelease":false,"other":true,"assets":[
          {"name":"physics-knowledge-map-v0.10.0.apk","state":"uploaded"},
          {"name":"physics-knowledge-map-v0.10.0-release.apk","state":"uploaded",
           "browser_download_url":"https://example.invalid/not-trusted"}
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

    @Test fun requiresPublishedReleaseAssetWithValidVersion() {
        assertEquals("0.10.0", parseRelease(metadata, "0.1.0"))
        for (invalid in listOf(
            metadata.replace("-release.apk", "-debug.apk"),
            metadata.replace("uploaded", "open"),
            metadata.replace("0.10.0", "../0.10.0"),
        )) {
            assertThrows(Exception::class.java) { parseRelease(invalid, "0.1.0") }
        }
    }

    @Test fun onlyReadsVersionMetadataAndNeverUsesServerProvidedUrls() {
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setBody(metadata))
            val urls = mutableListOf<String>()
            val client = OkHttpClient.Builder().addInterceptor { chain ->
                urls.add(chain.request().url.toString())
                chain.proceed(chain.request().newBuilder().url(server.url("/")).build())
            }.build()
            assertEquals("0.10.0", ReleaseFeed(client).latest("0.1.1"))
            assertEquals(listOf("https://api.github.com/repos/nicholashyang/physics-knowledge-map/releases/latest"), urls)
            assertEquals("https://github.com/nicholashyang/physics-knowledge-map/releases/latest", RELEASES_URL)
        }
    }
}
