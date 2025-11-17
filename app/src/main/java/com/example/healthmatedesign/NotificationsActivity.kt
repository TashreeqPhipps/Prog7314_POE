package com.example.healthmatedesign

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.materialswitch.MaterialSwitch

class NotificationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        findViewById<MaterialToolbar>(R.id.topAppBar).setNavigationOnClickListener { finish() }

        // Stub wiring
        val swPush = findViewById<MaterialSwitch>(R.id.swPush)
        val swEmail = findViewById<MaterialSwitch>(R.id.swEmail)
        val swReminders = findViewById<MaterialSwitch>(R.id.swReminders)

        val onToggle: (Boolean) -> Unit = {
            Toast.makeText(this, "Notification preferences updated", Toast.LENGTH_SHORT).show()
        }
        swPush.setOnCheckedChangeListener { _, _ -> onToggle(true) }
        swEmail.setOnCheckedChangeListener { _, _ -> onToggle(true) }
        swReminders.setOnCheckedChangeListener { _, _ -> onToggle(true) }
    }
}
