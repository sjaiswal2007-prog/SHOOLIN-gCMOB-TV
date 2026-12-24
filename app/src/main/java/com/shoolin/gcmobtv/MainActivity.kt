
package com.shoolin.gcmobtv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 30, 40, 30)
            setBackgroundColor(Color.rgb(12, 17, 28))
        }

        val title = TextView(this).apply {
            text = "SHOOLIN gCMOB TV"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "CP PLUS SURVEILLANCE SYSTEM"
            textSize = 16f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)

        fun addButton(label: String, action: () -> Unit) {
            val button = Button(this).apply {
                text = label
                textSize = 18f
                isFocusable = true
                setOnClickListener { action() }
            }
            root.addView(button)
        }

        addButton("LIVE VIEW") {
            showMessage("Live View - Connection required")
        }

        addButton("PLAYBACK") {
            showMessage("Playback - NVR connection required")
        }

        addButton("ADD DEVICE") {
            showMessage("Device setup coming soon")
        }

        addButton("SETTINGS") {
            showMessage("Settings coming soon")
        }

        setContentView(root)
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
