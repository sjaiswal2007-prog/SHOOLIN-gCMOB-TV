package com.shoolin.gcmobtv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.text.InputType
import android.widget.*
import android.content.SharedPreferences

class MainActivity : Activity() {

    private lateinit var prefs: SharedPreferences
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("shoolin_devices", MODE_PRIVATE)
        showHome()
    }

    private fun createPage(title: String): ScrollView {
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(35, 25, 35, 25)
            setBackgroundColor(Color.rgb(12, 17, 28))
        }

        val heading = TextView(this).apply {
            text = title
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(10, 15, 10, 20)
        }

        root.addView(heading)
        content = root
        scroll.addView(root)
        return scroll
    }

    private fun addText(text: String, size: Float = 17f) {
        val view = TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.LTGRAY)
            setPadding(8, 12, 8, 5)
        }
        content.addView(view)
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            textSize = 17f
            isFocusable = true
            isFocusableInTouchMode = true
            setOnClickListener { action() }
        }
        content.addView(button)
    }

    private fun addField(
        hintText: String,
        type: Int = InputType.TYPE_CLASS_TEXT
    ): EditText {
        val field = EditText(this).apply {
            hint = hintText
            inputType = type
            textSize = 17f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            isFocusable = true
            isFocusableInTouchMode = true
            setSingleLine(true)
            setPadding(12, 8, 12, 8)
        }

        content.addView(field)
        return field
    }

    private fun showHome() {
        val page = createPage("SHOOLIN gCMOB TV")

        addText("CP PLUS SURVEILLANCE SYSTEM", 16f)
        addText("Device Management")
        addText(
            if (prefs.contains("device_name"))
                "Saved Device: ${prefs.getString("device_name", "")}"
            else "No device added yet."
        )

        addButton("ADD DEVICE") { showAddDevice() }
        addButton("LIVE VIEW") {
            showMessage("Live streaming requires compatible camera SDK.")
        }
        addButton("PLAYBACK") {
            showMessage("Playback connection is not configured yet.")
        }
        addButton("CAMERA LAYOUT") { showLayouts() }
        addButton("SETTINGS") { showSettings() }

        setContentView(page)
    }

    private fun showAddDevice() {
        val page = createPage("ADD NVR / DVR")

        addText("Connection Type")
        val spinner = Spinner(this)
        val options = arrayOf("P2P Serial Number", "IP Address / Domain")
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            options
        )
        content.addView(spinner)

        addText("Device Name")
        val name = addField("Enter device name")

        addText("P2P Serial Number")
        val serial = addField("Enter serial number")

        addText("IP Address / Domain")
        val ip = addField("Example: 192.168.1.100")

        addText("Port")
        val port = addField(
            "Enter port",
            InputType.TYPE_CLASS_NUMBER
        )
        port.setText("37777")

        addText("Username")
        val username = addField("Enter username")

        addText("Password")
        val password = addField(
            "Enter password",
            InputType.TYPE_CLASS_TEXT or
                    InputType.TYPE_TEXT_VARIATION_PASSWORD
        )

        addButton("SAVE DEVICE") {
            val deviceName = name.text.toString().trim()
            val serialValue = serial.text.toString().trim()
            val ipValue = ip.text.toString().trim()
            val selectedType = spinner.selectedItemPosition

            if (deviceName.isEmpty()) {
                showMessage("Please enter device name")
                return@addButton
            }

            if (selectedType == 0 && serialValue.isEmpty()) {
                showMessage("Please enter P2P serial number")
                return@addButton
            }

            if (selectedType == 1 && ipValue.isEmpty()) {
                showMessage("Please enter IP address")
                return@addButton
            }

            prefs.edit()
                .putString("device_name", deviceName)
                .putString("connection_type", options[selectedType])
                .putString("serial", serialValue)
                .putString("ip", ipValue)
                .putString("port", port.text.toString())
                .putString("username", username.text.toString())
                .apply()

            showMessage("Device details saved")
            showHome()
        }

        addButton("BACK") { showHome() }
        setContentView(page)
    }

    private fun showLayouts() {
        val page = createPage("CAMERA LAYOUT")

        addText("Select your preferred layout")

        val layouts = arrayOf("4 Cameras", "9 Cameras", "16 Cameras", "25 Cameras")

        for (layout in layouts) {
            addButton(layout) {
                prefs.edit().putString("camera_layout", layout).apply()
                showMessage("$layout selected")
            }
        }

        addButton("BACK") { showHome() }
        setContentView(page)
    }

    private fun showSettings() {
        val page = createPage("SETTINGS")

        addText("SHOOLIN gCMOB TV")
        addText("Version 1.0")
        addText("Android TV interface")
        addText("Saved connection details are stored on this device.")

        addButton("BACK") { showHome() }
        setContentView(page)
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
