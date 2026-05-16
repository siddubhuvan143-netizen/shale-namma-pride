package com.example.bhuvan

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class DashboardActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnMealUpdates = findViewById<Button>(R.id.btnMealUpdates)
        val btnAddAchievements = findViewById<Button>(R.id.btnAddAchievements)

        val btnViewGallery = findViewById<Button>(R.id.btnViewGallery)
        val btnFeedback = findViewById<Button>(R.id.btnFeedback)
        val btnSwitchLanguage = findViewById<Button>(R.id.btnSwitchLanguage)

        val username = intent.getStringExtra("USERNAME") ?: "User"
        val role = intent.getStringExtra("ROLE") ?: "guest"

        tvWelcome.text = "${getString(R.string.welcome)}, $username ($role)"

        btnViewGallery.setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        btnFeedback.setOnClickListener {
            startActivity(Intent(this, FeedbackActivity::class.java))
        }

        btnSwitchLanguage.setOnClickListener {
            toggleLanguage()
        }

        if (role == "admin" || role == "headmaster") {
            btnMealUpdates.visibility = View.VISIBLE
            btnAddAchievements.visibility = View.VISIBLE
            
            btnMealUpdates.setOnClickListener {
                startActivity(Intent(this, MealUpdatesActivity::class.java))
            }

            btnAddAchievements.setOnClickListener {
                startActivity(Intent(this, AchievementsActivity::class.java))
            }
        }
    }

    private fun toggleLanguage() {
        val currentLocale = resources.configuration.locales[0].language
        val newLocale = if (currentLocale == "kn") "en" else "kn"
        
        val locale = java.util.Locale(newLocale)
        java.util.Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        createConfigurationContext(config)
        resources.updateConfiguration(config, resources.displayMetrics)
        
        recreate()
    }
}
