package com.example.bhuvan

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.ComponentActivity
import com.bumptech.glide.Glide

class GalleryActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        val ivSampleImage = findViewById<ImageView>(R.id.ivSampleImage)

        // Load a sample image to showcase Glide
        Glide.with(this)
            .load("https://images.unsplash.com/photo-1509062522246-3755977927d7?ixlib=rb-1.2.1&auto=format&fit=crop&w=800&q=80")
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(ivSampleImage)
    }
}
