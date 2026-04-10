package com.example.myapplication

import android.content.Context
import coil.ImageLoader
import coil.request.ImageRequest
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.tasks.await
import androidx.core.graphics.drawable.toBitmap

class ImageAnalyzer(private val context: Context) {
    private val labeler = ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)

    suspend fun analyzeImage(imageUrl: String): List<String> = coroutineScope {
        try {
            val request = ImageRequest.Builder(context)
                .data(imageUrl)
                .allowHardware(false)
                .build()

            val result = coil.Coil.imageLoader(context).execute(request)
            val bitmap = result.drawable?.toBitmap() ?: return@coroutineScope emptyList()

            val image = InputImage.fromBitmap(bitmap, 0)
            val labels = labeler.process(image).await()

            labels.take(3).map { it.text }
        } catch (e: Exception) {
            emptyList()
        }
    }
}