package com.example.healthmatedesign

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.firestore.ktx.firestore

class SignInActivity : AppCompatActivity() {

    private val TAG = "SignInActivity"

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnSignIn: MaterialButton
    private lateinit var btnGoogleSignIn: MaterialButton

    // Activity result launcher for Google Sign-In Intent
    private val googleSignInLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(ApiException::class.java)
                val idToken = account?.idToken
                if (idToken != null) {
                    firebaseAuthWithGoogle(idToken)
                } else {
                    Log.w(TAG, "No ID token from Google account")
                    Toast.makeText(this, "Google sign-in failed", Toast.LENGTH_SHORT).show()
                }
            } catch (e: ApiException) {
                Log.w(TAG, "Google sign-in failed", e)
                Toast.makeText(this, "Google sign-in failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        } else {
            Log.d(TAG, "Google sign-in canceled or failed resultCode=${result.resultCode}")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        // Init Firebase
        auth = FirebaseAuth.getInstance()
        db = Firebase.firestore

        // Views
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnSignIn = findViewById(R.id.btnSignIn)
        // Make sure you added the google sign-in button in layout with id btnGoogleSignIn
        btnGoogleSignIn = findViewById(R.id.btnGoogleSignIn)

        // Email sign-in (placeholder behavior)
        btnSignIn.setOnClickListener {
            val email = etEmail.text?.toString()?.trim() ?: ""
            val password = etPassword.text?.toString()?.trim() ?: ""
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: implement Firebase email/password sign-in if you want:
            // auth.signInWithEmailAndPassword(email, password)...
            Toast.makeText(this, "Email sign-in: implement Firebase signIn if needed", Toast.LENGTH_SHORT).show()
        }

        // Google Sign-In button
        btnGoogleSignIn.setOnClickListener { startGoogleSignIn() }
    }

    private fun startGoogleSignIn() {
        // Build GoogleSignInOptions; requestIdToken requires the web client id string in strings.xml
        val serverClientId = getString(R.string.default_web_client_id)
        if (serverClientId.isBlank() || serverClientId.contains("YOUR_WEB_CLIENT_ID")) {
            Toast.makeText(this, "Please set default_web_client_id in strings.xml", Toast.LENGTH_LONG).show()
            Log.e(TAG, "default_web_client_id not set in strings.xml")
            return
        }

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(serverClientId)
            .requestEmail()
            .build()

        val googleSignInClient = GoogleSignIn.getClient(this, gso)
        val signInIntent = googleSignInClient.signInIntent
        googleSignInLauncher.launch(signInIntent)
    }

    private fun firebaseAuthWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d(TAG, "signInWithCredential:success")
                    val user = auth.currentUser
                    // Optionally write user to Firestore
                    user?.let { u ->
                        val userDoc = mapOf(
                            "uid" to u.uid,
                            "email" to (u.email ?: ""),
                            "displayName" to (u.displayName ?: "")
                        )
                        db.collection("users").document(u.uid)
                            .set(userDoc)
                            .addOnSuccessListener {
                                Log.d(TAG, "User written to Firestore")
                                goToHome()
                            }
                            .addOnFailureListener { e ->
                                Log.e(TAG, "Error writing user to Firestore", e)
                                // Still proceed to home or show an error depending on your flow
                                goToHome()
                            }
                    } ?: goToHome()
                } else {
                    Log.w(TAG, "signInWithCredential:failure", task.exception)
                    Toast.makeText(this, "Authentication failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun goToHome() {
        val homeIntent = Intent(this, HomeActivity::class.java)
        homeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(homeIntent)
        finish()
    }
}
