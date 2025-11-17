package com.example.healthmatedesign

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class ChangePasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        findViewById<MaterialToolbar>(R.id.topAppBar).setNavigationOnClickListener { finish() }

        val etCurrent = findViewById<TextInputEditText>(R.id.etCurrent)
        val etNew = findViewById<TextInputEditText>(R.id.etNew)
        val etConfirm = findViewById<TextInputEditText>(R.id.etConfirm)
        findViewById<MaterialButton>(R.id.btnUpdatePassword).setOnClickListener {
            val n = etNew.text?.toString().orEmpty()
            val c = etConfirm.text?.toString().orEmpty()

            if (n.length < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (n != c) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // TODO: verify current, update in your auth backend
            Toast.makeText(this, "Password updated", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
