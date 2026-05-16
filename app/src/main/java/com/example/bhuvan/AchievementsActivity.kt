package com.example.bhuvan

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class AchievementsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_achievements)

        val etStudentName = findViewById<EditText>(R.id.etStudentName)
        val etAchievement = findViewById<EditText>(R.id.etAchievement)
        val btnAddAchievement = findViewById<Button>(R.id.btnAddAchievement)

        btnAddAchievement.setOnClickListener {
            val name = etStudentName.text.toString()
            val achievement = etAchievement.text.toString()
            
            if (name.isNotEmpty() && achievement.isNotEmpty()) {
                // In a real app, save to JSON
                Toast.makeText(this, "Achievement saved for $name", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
