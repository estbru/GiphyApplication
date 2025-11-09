package com.example.giphyapplication.domain.usecases

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.OutputStream
import java.net.URL

class DownloadGifUseCase @Inject constructor(private val context: Context) {
    suspend operator fun invoke(gifUrl: String?): Boolean {
        return try {
            gifUrl?.let {
                withContext(Dispatchers.IO) {
                    val url = URL(it)
                    val connection = url.openConnection()
                    connection.connect()

                    val values = ContentValues().apply {
                        put(
                            MediaStore.Images.Media.DISPLAY_NAME,
                            "gif_${System.currentTimeMillis()}.gif"
                        )
                        put(MediaStore.Images.Media.MIME_TYPE, "image/gif")
                        put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES)
                    }

                    val uri: Uri? = context.contentResolver.insert(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        values
                    )

                    uri?.let {
                        val outputStream: OutputStream? =
                            context.contentResolver.openOutputStream(it)
                        outputStream?.use { output ->
                            connection.getInputStream().use { input ->
                                input.copyTo(output)
                            }
                        }
                        true
                    } ?: false
                }
            } ?: false
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
