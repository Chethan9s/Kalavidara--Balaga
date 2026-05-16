package com.kalavidara.balaga.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import com.kalavidara.balaga.ui.theme.Divider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

// Simple in-memory LRU cache
private val imageCache = object : LinkedHashMap<String, ImageBitmap>(20, 0.75f, true) {
    override fun removeEldestEntry(eldest: Map.Entry<String, ImageBitmap>) = size > 20
}

@Composable
fun NetworkImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val bitmap by produceState<ImageBitmap?>(initialValue = null, key1 = url) {
        // Check cache first
        imageCache[url]?.let { value = it; return@produceState }

        value = withContext(Dispatchers.IO) {
            try {
                val connection = (URL(url).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 5000
                    readTimeout    = 10000
                    doInput        = true
                    connect()
                }
                if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                    val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
                    BitmapFactory.decodeStream(connection.inputStream, null, opts)
                        ?.asImageBitmap()
                        ?.also { imageCache[url] = it }
                } else null
            } catch (e: Exception) { null }
        }
    }

    if (bitmap != null) {
        Image(
            bitmap           = bitmap!!,
            contentDescription = contentDescription,
            modifier         = modifier,
            contentScale     = contentScale
        )
    } else {
        // Placeholder
        androidx.compose.foundation.layout.Box(
            modifier = modifier.background(Divider)
        )
    }
}
