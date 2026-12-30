package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Base64
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream

data class EncodedPaymentScreenshot(
    val base64: String,
    val fileName: String,
    val byteSize: Int,
)

object PaymentImageUtils {
    private const val MAX_DIMENSION_PX = 960
    private const val MAX_BASE64_LENGTH = 220_000
    private const val HARD_MAX_BASE64_LENGTH = 650_000
    private const val MAX_INPUT_BYTES = 16 * 1024 * 1024

    fun encodeUriToBase64(context: Context, uri: Uri): Result<EncodedPaymentScreenshot> = runCatching {
        val resolver = context.contentResolver
        val fileName = resolveDisplayName(context, uri)?.takeIf { it.isNotBlank() }?.take(180)
            ?: "payment_proof.jpg"

        // Read the selected stream once so cloud/PhotoPicker providers that disallow reopening never fail.
        val rawBytes = resolver.openInputStream(uri)?.use { stream ->
            readBoundedBytes(stream, MAX_INPUT_BYTES)
        } ?: error("Unable to open selected image.")

        if (rawBytes.isEmpty()) {
            error("Selected file is empty.")
        }

        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            error("Selected file is not a supported image format.")
        }

        val sampleSize = calculateInSampleSize(
            width = bounds.outWidth,
            height = bounds.outHeight,
            reqMax = MAX_DIMENSION_PX,
        )

        val decodeOpts = BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inPreferredConfig = Bitmap.Config.RGB_565
        }
        val decoded = try {
            BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size, decodeOpts)
        } catch (_: OutOfMemoryError) {
            null
        } ?: error("Selected file is too large or not a valid image.")

        val rotated = try {
            applyExifRotation(decoded, rawBytes)
        } catch (_: Throwable) {
            decoded
        }
        if (rotated !== decoded && !decoded.isRecycled) {
            decoded.recycle()
        }

        val encoded = compressToBase64(rotated)
        if (encoded.isBlank()) error("Could not encode selected screenshot image.")
        if (encoded.length > HARD_MAX_BASE64_LENGTH) {
            error("Selected screenshot is still too large after compression. Please crop or choose another image.")
        }

        EncodedPaymentScreenshot(
            base64 = encoded,
            fileName = fileName,
            byteSize = encoded.length,
        )
    }

    private fun compressToBase64(initialBitmap: Bitmap): String {
        val baos = ByteArrayOutputStream()
        var current = scaleDownIfNeeded(initialBitmap, MAX_DIMENSION_PX)
        if (current !== initialBitmap && !initialBitmap.isRecycled) {
            initialBitmap.recycle()
        }

        var encoded = ""
        try {
            val steps = listOf(
                MAX_DIMENSION_PX to intArrayOf(75, 60, 46, 34),
                720 to intArrayOf(58, 42, 30),
                520 to intArrayOf(40, 28),
                360 to intArrayOf(30, 22),
                240 to intArrayOf(22, 18),
            )
            for ((maxDim, qualities) in steps) {
                val resized = scaleDownIfNeeded(current, maxDim)
                if (resized !== current && !current.isRecycled) {
                    current.recycle()
                }
                current = resized
                for (quality in qualities) {
                    baos.reset()
                    current.compress(Bitmap.CompressFormat.JPEG, quality, baos)
                    val candidate = Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP)
                    encoded = candidate
                    if (candidate.length <= MAX_BASE64_LENGTH) {
                        return candidate
                    }
                }
            }
            return encoded
        } finally {
            if (!current.isRecycled) {
                current.recycle()
            }
        }
    }

    private fun readBoundedBytes(input: java.io.InputStream, maxBytes: Int): ByteArray {
        val out = ByteArrayOutputStream()
        val buf = ByteArray(16 * 1024)
        var total = 0
        while (true) {
            val read = input.read(buf)
            if (read <= 0) break
            total += read
            if (total > maxBytes) {
                error("Selected image exceeds the 16 MB upload limit.")
            }
            out.write(buf, 0, read)
        }
        return out.toByteArray()
    }

    private fun applyExifRotation(src: Bitmap, bytes: ByteArray): Bitmap {
        val orientation = runCatching {
            ExifInterface(ByteArrayInputStream(bytes)).getAttributeInt(
                ExifInterface.TAG_ORIENTATION,
                ExifInterface.ORIENTATION_NORMAL,
            )
        }.getOrDefault(ExifInterface.ORIENTATION_NORMAL)
        val matrix = Matrix()
        when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
            ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> matrix.preScale(-1f, 1f)
            ExifInterface.ORIENTATION_FLIP_VERTICAL -> matrix.preScale(1f, -1f)
            else -> return src
        }
        return Bitmap.createBitmap(src, 0, 0, src.width, src.height, matrix, true)
    }

    fun decodeBase64ToImageBitmap(base64: String): ImageBitmap? {
        if (base64.isBlank()) return null
        return runCatching {
            val clean = base64.substringAfter("base64,", base64).replace(Regex("\\s+"), "")
            if (clean.length < 8 || !STRICT_BASE64_REGEX.matches(clean)) return null
            val bytes = Base64.decode(clean, Base64.DEFAULT)
            if (bytes.size < 8) return null
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
            val sampleSize = calculateInSampleSize(bounds.outWidth, bounds.outHeight, MAX_DIMENSION_PX)
            val opts = BitmapFactory.Options().apply {
                inSampleSize = sampleSize
                inPreferredConfig = Bitmap.Config.RGB_565
            }
            try {
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts)?.asImageBitmap()
            } catch (_: OutOfMemoryError) {
                null
            }
        }.getOrNull()
    }

    private val STRICT_BASE64_REGEX = Regex("^[A-Za-z0-9+/=]+$")

    private fun resolveDisplayName(context: Context, uri: Uri): String? = runCatching {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) cursor.getString(0) else null
        }
    }.getOrNull()

    private fun calculateInSampleSize(width: Int, height: Int, reqMax: Int): Int {
        var inSampleSize = 1
        while (width / inSampleSize > reqMax * 2 || height / inSampleSize > reqMax * 2) {
            inSampleSize *= 2
        }
        return inSampleSize.coerceAtLeast(1)
    }

    private fun scaleDownIfNeeded(src: Bitmap, maxDim: Int): Bitmap {
        val w = src.width
        val h = src.height
        val longest = maxOf(w, h)
        if (longest <= maxDim || longest <= 0) return src
        val ratio = maxDim.toFloat() / longest.toFloat()
        val targetW = (w * ratio).toInt().coerceAtLeast(1)
        val targetH = (h * ratio).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(src, targetW, targetH, true)
    }
}
