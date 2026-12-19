package com.physicsmap.app.data.repository

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import com.physicsmap.app.ai.ImageEncoder
import java.io.File
import java.util.Base64

/** Never resolve paths or URIs supplied by a backup. Only locally generated files can be removed. */
internal class ExamImages(private val context: Context) {
    private val directory = File(context.filesDir, "exam-images")

    private fun ownedFile(uri: Uri): File? {
        if (uri.scheme != "file") return null
        val file = File(uri.path ?: return null)
        return file.takeIf { it.parentFile == directory && it.name.startsWith("exam-") && it.extension == "jpg" }
    }

    suspend fun read(storedUri: String): String? {
        val uri = Uri.parse(storedUri)
        if (uri.scheme == "content") return ImageEncoder.encodeUriToBase64Jpeg(context, uri)
        val file = ownedFile(uri) ?: return null
        return runCatching { Base64.getEncoder().encodeToString(file.readBytes()) }.getOrNull()
    }

    fun validate(encoded: String) {
        require(encoded.length in 4..MAX_ENCODED_LENGTH) { "备份中的图片过大或为空" }
        val data = Base64.getDecoder().decode(encoded)
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(data, 0, data.size, bounds)
        require(bounds.outMimeType == "image/jpeg" && bounds.outWidth in 1..1280 && bounds.outHeight in 1..1280 &&
            data.size > 4 && data[data.lastIndex - 1] == 0xff.toByte() && data.last() == 0xd9.toByte()
        ) { "备份中的图片无效" }
    }

    fun save(encoded: String): String {
        val data = Base64.getDecoder().decode(encoded)
        directory.mkdirs()
        val file = File.createTempFile("exam-", ".jpg", directory)
        try {
            file.writeBytes(data)
            return Uri.fromFile(file).toString()
        } catch (e: Exception) {
            file.delete()
            throw e
        }
    }

    fun remove(storedUri: String) {
        ownedFile(Uri.parse(storedUri))?.delete()
    }

    private companion object {
        const val MAX_ENCODED_LENGTH = 4 * 1024 * 1024
    }
}
