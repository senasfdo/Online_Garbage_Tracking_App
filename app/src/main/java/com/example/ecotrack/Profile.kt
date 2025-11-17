package com.example.ecotrack

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        val nextButton: ImageButton = findViewById(R.id.imageButton2)
        nextButton.setOnClickListener {
            val intent = Intent(this, Settings::class.java)
            startActivity(intent)
        }
        val IRnextButton: ImageButton = findViewById(R.id.imageButton5)
        IRnextButton.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }
        val INnextButton: ImageButton = findViewById(R.id.imageButton8)
        INnextButton.setOnClickListener {
            val intent = Intent(this, Notification::class.java)
            startActivity(intent)
        }
        val IPnextButton: ImageButton = findViewById(R.id.imageButton6)
        IPnextButton.setOnClickListener {
            val intent = Intent(this, Resavation::class.java)
            startActivity(intent)
        }
        val ILnextButton: ImageButton = findViewById(R.id.imageButton3)
        ILnextButton.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        val CILnextButton: ImageButton = findViewById(R.id.imageButton)
        CILnextButton.setOnClickListener {
            val intent = Intent(this, ContactUs::class.java)
            startActivity(intent)
        }



    }
}