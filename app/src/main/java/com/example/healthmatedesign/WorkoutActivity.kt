package com.example.healthmatedesign

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class WorkoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workout)

        // Wire bottom nav: current = "goals"
        wireBottomNav(current = "goals")
    }

    private fun wireBottomNav(current: String) {
        fun attach(vararg idNames: String, onClick: () -> Unit) {
            idNames.forEach { name ->
                val id = resources.getIdentifier(name, "id", packageName)
                if (id != 0) {
                    findViewById<View?>(id)?.setOnClickListener { onClick() }
                }
            }
        }

        // Home
        attach("navHome", "btnHome", "itemHome", "home") {
            if (current != "home") {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
                overridePendingTransition(0, 0)
            }
        }

        // Log → ReportsActivity
        attach("navLog", "btnLog", "itemLog", "log") {
            if (current != "log") {
                startActivity(Intent(this, ReportsActivity::class.java))
                finish()
                overridePendingTransition(0, 0)
            }
        }

        // Goals (this page)
        attach("navGoals", "btnGoals", "itemGoals", "goals") {
            /* already here, no-op */
        }

        // Settings → SettingsActivity
        attach("navSettings", "btnSettings", "itemSettings", "settings") {
            if (current != "settings") {
                startActivity(Intent(this, SettingsActivity::class.java))
                finish()
                overridePendingTransition(0, 0)
            }
        }
    }
}
