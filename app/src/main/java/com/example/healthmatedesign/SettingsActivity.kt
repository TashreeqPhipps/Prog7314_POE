package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // 🔙 Back arrow -> Home
        findViewById<MaterialToolbar?>(R.id.topAppBar)?.setNavigationOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        // 👉 Make Settings rows clickable
        rowClick(R.id.rowEditProfile) {
            startActivity(Intent(this, EditProfileActivity::class.java))
            overridePendingTransition(0, 0)
        }
        rowClick(R.id.rowChangePassword) {
            startActivity(Intent(this, ChangePasswordActivity::class.java))
            overridePendingTransition(0, 0)
        }
        rowClick(R.id.rowNotifications) {
            startActivity(Intent(this, NotificationsActivity::class.java))
            overridePendingTransition(0, 0)
        }

        // ✅ If a BottomNavigationView exists on this screen, wire it.
        val bottomNav = findViewById<BottomNavigationView?>(R.id.bottomNavigation)
        if (bottomNav != null) {
            bottomNav.selectedItemId = R.id.tab_settings
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.tab_home -> {
                        startActivity(Intent(this, HomeActivity::class.java))
                        overridePendingTransition(0, 0); finish(); true
                    }
                    R.id.tab_log -> {
                        startActivity(Intent(this, ReportsActivity::class.java))
                        overridePendingTransition(0, 0); finish(); true
                    }
                    R.id.tab_goals -> {
                        startActivity(Intent(this, WorkoutActivity::class.java))
                        overridePendingTransition(0, 0); finish(); true
                    }
                    R.id.tab_settings -> true // already here
                    else -> false
                }
            }
        } else {
            // Fallback to custom LinearLayout navs if you’re using them
            wireBottomNav(current = "settings")
        }
    }

    // ---- Helper: attach click to a view if present
    private fun rowClick(id: Int, onClick: () -> Unit) {
        findViewById<View?>(id)?.apply {
            isClickable = true
            isFocusable = true
            setOnClickListener { onClick() }
        }
    }

    // ---- Fallback wiring for custom nav containers (if you don't use BottomNavigationView)
    private fun wireBottomNav(current: String) {
        fun attach(vararg idNames: String, onClick: () -> Unit) {
            idNames.forEach { name ->
                val id = resources.getIdentifier(name, "id", packageName)
                if (id != 0) findViewById<View?>(id)?.setOnClickListener { onClick() }
            }
        }

        attach("navHome", "btnHome", "itemHome", "home") {
            if (current != "home") {
                startActivity(Intent(this, HomeActivity::class.java))
                overridePendingTransition(0, 0)
                finish()
            }
        }
        attach("navLog", "btnLog", "itemLog", "log") {
            if (current != "log") {
                startActivity(Intent(this, ReportsActivity::class.java))
                overridePendingTransition(0, 0)
                finish()
            }
        }
        attach("navGoals", "btnGoals", "itemGoals", "goals") {
            if (current != "goals") {
                startActivity(Intent(this, WorkoutActivity::class.java))
                overridePendingTransition(0, 0)
                finish()
            }
        }
        // Already on Settings
        attach("navSettings", "btnSettings", "itemSettings", "settings") { }
    }
}
