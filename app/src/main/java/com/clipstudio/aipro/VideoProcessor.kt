package com.clipstudio.aipro

import android.content.Context
import android.net.Uri
import android.media.MediaMetadataRetriever
import android.media.MediaExtractor
import android.media.MediaMuxer
import android.media.MediaFormat
import java.io.File

class VideoProcessor(private val context: Context) {

    fun getVideoDuration(uri: Uri): Long {
        val retriever = MediaMetadataRetriever()

        return try {
            retriever.setDataSource(context, uri)
            retriever.extractMetadata(
                MediaMetadataRetriever.METADATA_KEY_DURATION
            )?.toLongOrNull() ?: 0L
        } finally {
            retriever.release()
        }
    }

    fun getOutputDirectory(): File {
        val directory = File(
            context.getExternalFilesDir(null),
            "CLIP_STUDIO_AI_PRO"
        )

        if (!directory.exists()) {
            directory.mkdirs()
        }

        return directory
    }
}