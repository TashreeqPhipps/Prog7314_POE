package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class ReportsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reports) // res/layout/activity_reports.xml

        // Back arrow in the top app bar (if present)
        findViewById<MaterialToolbar?>(R.id.topBar)?.setNavigationOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        // Try BottomNavigationView first (preferred wiring)
        val bottomNav = findViewById<BottomNavigationView?>(R.id.bottomNavigation)
        if (bottomNav != null) {
            // Highlight current tab
            bottomNav.selectedItemId = R.id.tab_log

            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.tab_home -> {
                        startActivity(Intent(this, HomeActivity::class.java))
                        overridePendingTransition(0, 0); finish(); true
                    }
                    R.id.tab_log -> true // already here
                    R.id.tab_goals -> {
                        startActivity(Intent(this, WorkoutActivity::class.java))
                        overridePendingTransition(0, 0); finish(); true
                    }
                    R.id.tab_settings -> {
                        startActivity(Intent(this, SettingsActivity::class.java))
                        overridePendingTransition(0, 0); finish(); true
                    }
                    else -> false
                }
            }
        } else {
            // Fallback: your custom linear layout navs (navHome/navLog/navGoals/navSettings)
            wireBottomNav(current = "log")
        }
    }

    // ====== Fallback wiring for custom nav containers ======
    private fun wireBottomNav(current: String) {
        fun attach(vararg idNames: String, onClick: () -> Unit) {
            idNames.forEach { name ->
                val id = resources.getIdentifier(name, "id", packageName)
                if (id != 0) findViewById<View?>(id)?.setOnClickListener { onClick() }
            }
        }

        // Home
        attach("navHome", "btnHome", "itemHome", "home") {
            if (current != "home") {
                startActivity(Intent(this, HomeActivity::class.java))
                overridePendingTransition(0, 0)
                finish()
            }
        }

        // Log (this page)
        attach("navLog", "btnLog", "itemLog", "log") { /* no-op */ }

        // Goals → WorkoutActivity
        attach("navGoals", "btnGoals", "itemGoals", "goals") {
            if (current != "goals") {
                startActivity(Intent(this, WorkoutActivity::class.java))
                overridePendingTransition(0, 0)
                finish()
            }
        }

        // Settings → SettingsActivity
        attach("navSettings", "btnSettings", "itemSettings", "settings") {
            if (current != "settings") {
                startActivity(Intent(this, SettingsActivity::class.java))
                overridePendingTransition(0, 0)
                finish()
            }
        }
    }
}
