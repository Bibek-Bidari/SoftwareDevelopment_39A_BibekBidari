package com.example.myapplication.repository


import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.OpenableColumns
import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import java.util.concurrent.Executors

class ImageRepoImpl : ImageRepo {
    private val cloudinary = Cloudinary(
        mapOf(
            "cloud_name" to "kdalm1vo",
            "api_key" to "241514449481262",
            "api_secret" to "iPuEZoEsRHaECYIt5Prvyh-hs7s",
            "secure" to true
        )
    )
    override fun uploadImage(context: Context, imageUri: Uri, callback: (String?) -> Unit) {
        val executor = Executors.newSingleThreadExecutor()
        executor.execute {
            try {
                val bytes = context.contentResolver.openInputStream(imageUri)?.use { it.readBytes() }
                if (bytes == null) {
                    Handler(Looper.getMainLooper()).post {
                        callback(null)
                    }
                    return@execute
                }

                val response = cloudinary.uploader().upload(
                    bytes, ObjectUtils.asMap(
                        "resource_type", "image"
                    )
                )

                val imageUrl = (response["secure_url"] ?: response["url"]) as? String

                Handler(Looper.getMainLooper()).post {
                    callback(imageUrl)
                }

            } catch (e: Exception) {
                e.printStackTrace()
                Handler(Looper.getMainLooper()).post {
                    callback(null)
                }
            }
        }
    }

    override fun getFileNameFromUri(context: Context, uri: Uri): String? {
        var fileName: String? = null
        val cursor: Cursor? = context.contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            if (it.moveToFirst()) {
                val nameIndex = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (nameIndex != -1) {
                    fileName = it.getString(nameIndex)
                }
            }
        }
        return fileName
    }
}