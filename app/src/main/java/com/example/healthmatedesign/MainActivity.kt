package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load your login screen layout
        setContentView(R.layout.activity_login)

        // Create account button (formerly SSO)
        val btnSso = findViewById<MaterialButton>(R.id.btnSso)
        btnSso.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }

        // Log in button
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        btnLogin.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }

        // Biometric card
        val cardBiometric = findViewById<MaterialCardView>(R.id.cardBiometric)
        cardBiometric.setOnClickListener {
            Toast.makeText(this, "Biometric login coming soon", Toast.LENGTH_SHORT).show()
        }
    }
}
