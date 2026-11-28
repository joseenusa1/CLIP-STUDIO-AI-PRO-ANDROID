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
        createButton.text = "CREAR CLIPS"
        createButton.setOnClickListener {
            Toast.makeText(
                this,
                "Próximamente: análisis automático con IA",
                Toast.LENGTH_LONG
            ).show()
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(selectButton)
        layout.addView(createButton)

        setContentView(layout)
    }
}