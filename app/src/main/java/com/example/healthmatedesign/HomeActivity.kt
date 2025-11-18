package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Calendar

class HomeActivity : AppCompatActivity() {

    private val TAG = "HomeActivity"

    // Firebase
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    // Views
    private lateinit var tvGreeting: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Init Firebase
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Find greeting TextView (make sure your layout includes this id)
        tvGreeting = findViewById(R.id.tvGreeting)

        // Load & show personalized greeting
        showPersonalGreeting()

        // Bottom navigation (keeps your existing navigation behaviour)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.tab_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.tab_home -> true
                R.id.tab_log -> {
                    startActivity(Intent(this, ReportsActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                R.id.tab_goals -> {
                    startActivity(Intent(this, WorkoutActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                R.id.tab_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun showPersonalGreeting() {
        val user = auth.currentUser
        if (user == null) {
            // No user signed in - show generic greeting
            tvGreeting.text = "${timeOfDayGreeting()}, there!"
            return
        }

        // Try to read name from Firestore (collection "users", doc = uid)
        val uid = user.uid
        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { doc ->
                if (doc != null && doc.exists()) {
                    val nameFromDoc = doc.getString("name")
                    if (!nameFromDoc.isNullOrBlank()) {
                        tvGreeting.text = "${timeOfDayGreeting()}, $nameFromDoc!"
                        return@addOnSuccessListener
                    }
                }

                // Firestore doc didn't have name -> fallback to displayName or email prefix
                val fallback = when {
                    !user.displayName.isNullOrBlank() -> user.displayName!!
                    !user.email.isNullOrBlank() -> user.email!!.substringBefore("@")
                    else -> "there"
                }
                tvGreeting.text = "${timeOfDayGreeting()}, $fallback!"
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Failed to fetch user doc: ${e.message}", e)
                Toast.makeText(this, "Could not load profile info.", Toast.LENGTH_SHORT).show()

                val fallback = when {
                    !user.displayName.isNullOrBlank() -> user.displayName!!
                    !user.email.isNullOrBlank() -> user.email!!.substringBefore("@")
                    else -> "there"
                }
                tvGreeting.text = "${timeOfDayGreeting()}, $fallback!"
            }
    }

    private fun timeOfDayGreeting(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 5..11 -> "Good morning"
            in 12..16 -> "Good afternoon"
            in 17..20 -> "Good evening"
            else -> "Hello"
        }
    }
}
