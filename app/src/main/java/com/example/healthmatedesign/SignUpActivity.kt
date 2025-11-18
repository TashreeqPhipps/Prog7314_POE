package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SignUpActivity : AppCompatActivity() {

    private val TAG = "SignUpActivity"

    // Views (IDs must match activity_sign_up.xml)
    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var btnCreateAccount: MaterialButton

    // Firebase
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        // Bind views
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnCreateAccount = findViewById(R.id.btnCreateAccount)

        // Init Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Preferred label from resources if present
        try { btnCreateAccount.text = getString(R.string.su_create_account) } catch (_: Exception) {}

        btnCreateAccount.setOnClickListener {
            createAccount()
        }
    }

    private fun createAccount() {
        val name = etName.text?.toString()?.trim() ?: ""
        val email = etEmail.text?.toString()?.trim() ?: ""
        val password = etPassword.text?.toString() ?: ""
        val confirm = etConfirmPassword.text?.toString() ?: ""

        // Validation
        if (name.isEmpty()) {
            etName.error = "Enter full name"
            etName.requestFocus()
            return
        }
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Enter a valid email"
            etEmail.requestFocus()
            return
        }
        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            etPassword.requestFocus()
            return
        }
        if (password != confirm) {
            etConfirmPassword.error = "Passwords do not match"
            etConfirmPassword.requestFocus()
            return
        }

        // UI state
        btnCreateAccount.isEnabled = false
        val originalText = btnCreateAccount.text.toString()
        btnCreateAccount.text = "Creating..."

        Log.d(TAG, "Attempting registration for email=$email")

        // Create user
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                btnCreateAccount.isEnabled = true
                btnCreateAccount.text = originalText

                if (task.isSuccessful) {
                    val user = auth.currentUser
                    val uid = user?.uid
                    Log.i(TAG, "createUserWithEmail success uid=$uid email=${user?.email}")

                    // Send verification (optional)
                    user?.sendEmailVerification()?.addOnCompleteListener { vt ->
                        if (vt.isSuccessful) {
                            Log.d(TAG, "Verification email sent to ${user.email}")
                        } else {
                            Log.w(TAG, "Failed to send verification email: ${vt.exception?.message}")
                        }
                    }

                    // NAVIGATE to Home immediately so user isn't stuck
                    goToHome()

                    // Save profile to Firestore asynchronously (fire-and-forget)
                    if (!uid.isNullOrBlank()) {
                        val userDoc = hashMapOf(
                            "uid" to uid,
                            "name" to name,
                            "email" to email,
                            "provider" to "password",
                            "createdAt" to Timestamp.now()
                        )
                        db.collection("users").document(uid)
                            .set(userDoc)
                            .addOnSuccessListener {
                                Log.d(TAG, "User profile saved to Firestore for uid=$uid")
                            }
                            .addOnFailureListener { e ->
                                Log.w(TAG, "Failed to save user profile to Firestore: ${e.message}")
                            }
                    } else {
                        Log.w(TAG, "UID is null after registration")
                    }
                } else {
                    val message = task.exception?.message ?: "Registration failed"
                    Log.w(TAG, "createUserWithEmail failed: $message")
                    Toast.makeText(this, "Registration failed: $message", Toast.LENGTH_LONG).show()
                }
            }
            .addOnFailureListener { e ->
                btnCreateAccount.isEnabled = true
                btnCreateAccount.text = originalText
                Log.e(TAG, "createUserWithEmail error: ${e.message}", e)
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }

    private fun goToHome() {
        try {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
            Log.d(TAG, "Navigated to HomeActivity")
        } catch (e: Exception) {
            Log.e(TAG, "goToHome failed: ${e.message}")
            Toast.makeText(this, "Could not open Home screen.", Toast.LENGTH_SHORT).show()
        }
    }
}
