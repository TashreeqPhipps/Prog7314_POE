package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load the login screen you designed earlier
        setContentView(R.layout.activity_login)

        // "Continue with SSO" button -> goes to SignInActivity
        val btnSso = findViewById<MaterialButton>(R.id.btnSso)
        btnSso.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }
    }
}
