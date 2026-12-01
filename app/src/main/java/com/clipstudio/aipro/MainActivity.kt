
package com.clipstudio.aipro

import android.os.Bundle
import android.net.Uri
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var status: TextView
    private lateinit var liveLink: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 60, 32, 32)

        val title = TextView(this)
        title.text = "CLIP STUDIO AI PRO"
        title.textSize = 26f

        liveLink = EditText(this)
        liveLink.hint = "Pega aquí el enlace de YouTube Live"

        status = TextView(this)
        status.text = "Listo para recibir una transmisión."
        status.textSize = 17f

        val analyzeButton = Button(this)
        analyzeButton.text = "ANALIZAR TRANSMISIÓN EN VIVO"

        analyzeButton.setOnClickListener {
            val url = liveLink.text.toString().trim()

            val uri = Uri.parse(url)
            val host = uri.host?.lowercase() ?: ""

            val validHost =
                host == "youtube.com" ||
                host.endsWith(".youtube.com") ||
                host == "youtu.be"

            if (!url.startsWith("https://") ||
                !validHost ||
                (uri.path?.contains("live") != true &&
                 uri.path != "/watch" &&
                 host != "youtu.be")) {

                Toast.makeText(
                    this,
                    "Introduce un enlace válido de YouTube Live",
                    Toast.LENGTH_LONG
                ).show()

            } else {
                status.text =
                    "Enlace recibido. Preparando conexión de análisis..."
            }
        }

        layout.addView(title)
        layout.addView(liveLink)
        layout.addView(analyzeButton)
        layout.addView(status)

        setContentView(layout)
    }
}
