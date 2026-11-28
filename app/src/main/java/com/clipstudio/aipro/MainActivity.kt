
package com.clipstudio.aipro

import android.os.Bundle
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var videoUri: Uri? = null
    private lateinit var status: TextView
    private lateinit var processor: VideoProcessor

    private val videoPicker =
        registerForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri ->
            if (uri != null) {
                videoUri = uri
                status.text = "Video seleccionado correctamente"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        processor = VideoProcessor(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 60, 32, 32)

        val title = TextView(this)
        title.text = "CLIP STUDIO AI PRO"
        title.textSize = 28f

        status = TextView(this)
        status.text = "Selecciona un video para comenzar."
        status.textSize = 18f

        val selectButton = Button(this)
        selectButton.text = "SELECCIONAR VIDEO"

        selectButton.setOnClickListener {
            videoPicker.launch("video/*")
        }

        val createButton = Button(this)
        createButton.text = "ANALIZAR VIDEO"

        createButton.setOnClickListener {
            val selectedVideo = videoUri

            if (selectedVideo == null) {
                Toast.makeText(
                    this,
                    "Primero selecciona un video",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Thread {
                    val duration =
                        processor.getVideoDuration(selectedVideo)

                    runOnUiThread {
                        if (duration > 0) {
                            val seconds = duration / 1000
                            status.text =
                                "Video listo. Duración: ${seconds} segundos"
                        } else {
                            status.text =
                                "No se pudo leer la duración del video"
                        }
                    }
                }.start()
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(selectButton)
        layout.addView(createButton)

        setContentView(layout)
    }
}
