package com.physicsmap.app.ai

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import kotlin.math.max

object ImageEncoder {
    suspend fun encodeUriToBase64Jpeg(
        context: Context,
        uri: Uri,
        maxDimension: Int = 1280,
        quality: Int = 82,
    ): String? = withContext(Dispatchers.IO) {
        runCatching {
            val resolver = context.contentResolver
            val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, options) }
            if (options.outWidth <= 0 || options.outHeight <= 0) return@withContext null
            options.inJustDecodeBounds = false
            options.inSampleSize = 1
            val edge = max(options.outWidth, options.outHeight)
            while (edge / options.inSampleSize >= 2 * maxDimension) options.inSampleSize *= 2
            val original = resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, options) }
                ?: return@withContext null

            val longest = max(original.width, original.height)
            val bitmap = if (longest > maxDimension) {
                val scale = maxDimension.toFloat() / longest.toFloat()
                val w = (original.width * scale).toInt().coerceAtLeast(1)
                val h = (original.height * scale).toInt().coerceAtLeast(1)
                Bitmap.createScaledBitmap(original, w, h, true).also {
                    if (it !== original) original.recycle()
                }
            } else {
                original
            }

            val output = ByteArrayOutputStream()
            try {
                check(bitmap.compress(Bitmap.CompressFormat.JPEG, quality, output))
            } finally {
                bitmap.recycle()
            }
            Base64.encodeToString(output.toByteArray(), Base64.NO_WRAP)
        }.getOrNull()
    }
}
