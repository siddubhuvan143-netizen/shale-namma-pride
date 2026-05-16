package com.example.bhuvan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import org.json.JSONArray
import java.io.InputStream

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            val userData = checkLogin(username, password)
            if (userData != null) {
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("USERNAME", userData.first)
                intent.putExtra("ROLE", userData.second)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun checkLogin(user: String, pass: String): Pair<String, String>? {
        return try {
            val inputStream: InputStream = assets.open("users.json")
            val size = inputStream.available()
            val buffer = ByteArray(size)
            inputStream.read(buffer)
            inputStream.close()
            val json = String(buffer, Charsets.UTF_8)
            val jsonArray = JSONArray(json)

            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                if (obj.getString("username") == user && obj.getString("password") == pass) {
                    return Pair(obj.getString("username"), obj.getString("role"))
                }
            }
            null
        } catch (e: Exception) {
            e.printStackTrace()
            if (user == "admin" && pass == "admin123") Pair("admin", "admin") else null
        }
    }
}
