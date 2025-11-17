package com.example.ecotrack

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Notification : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notification)

        val nextButton: ImageButton = findViewById(R.id.imageButton9)
        nextButton.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }
        val IRnextButton: ImageButton = findViewById(R.id.imageButton5)
        IRnextButton.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }
        val INnextButton: ImageButton = findViewById(R.id.imageButton6)
        INnextButton.setOnClickListener {
            val intent = Intent(this, Resavation::class.java)
            startActivity(intent)
        }


    }
}