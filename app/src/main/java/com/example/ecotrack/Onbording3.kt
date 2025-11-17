package com.example.ecotrack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onbording3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onbording3)

        val nextButton: Button = findViewById(R.id.button3)
        nextButton.setOnClickListener {
            val intent = Intent(this, Onbording4::class.java)
            startActivity(intent)
        }

        val backButton: Button = findViewById(R.id.button5)
        backButton.setOnClickListener {
            val intent = Intent(this, Onbording2::class.java)
            startActivity(intent)
        }

    }
}