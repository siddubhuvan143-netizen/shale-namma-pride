package com.example.bhuvan

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class FeedbackActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feedback)

        val etFeedback = findViewById<EditText>(R.id.etFeedback)
        val cbAnonymous = findViewById<CheckBox>(R.id.cbAnonymous)
        val btnSubmitFeedback = findViewById<Button>(R.id.btnSubmitFeedback)

        btnSubmitFeedback.setOnClickListener {
            val feedback = etFeedback.text.toString()
            val isAnonymous = cbAnonymous.isChecked

            if (feedback.isNotEmpty()) {
                val message = if (isAnonymous) "Anonymous feedback submitted!" else "Feedback submitted!"
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please enter some feedback", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
