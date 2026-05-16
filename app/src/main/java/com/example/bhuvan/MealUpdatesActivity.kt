package com.example.bhuvan

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class MealUpdatesActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meal_updates)

        val etMealDetails = findViewById<EditText>(R.id.etMealDetails)
        val btnUploadMeal = findViewById<Button>(R.id.btnUploadMeal)

        btnUploadMeal.setOnClickListener {
            val details = etMealDetails.text.toString()
            if (details.isNotEmpty()) {
                // In a real app, save to JSON or Server
                Toast.makeText(this, "Meal update uploaded successfully!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please enter meal details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
