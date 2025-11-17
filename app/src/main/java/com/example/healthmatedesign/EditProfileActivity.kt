package com.example.healthmatedesign

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        findViewById<MaterialToolbar>(R.id.topAppBar).setNavigationOnClickListener {
            finish() // back to Settings
        }

        val btnSave = findViewById<MaterialButton>(R.id.btnSaveProfile)
        btnSave.setOnClickListener {
            // (Stub) Persist to your ViewModel/DB as needed
            Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
