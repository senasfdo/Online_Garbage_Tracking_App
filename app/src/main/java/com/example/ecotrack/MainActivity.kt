package com.example.ecotrack

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Delay 3 seconds before launching SecondActivity
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Onbording2::class.java)
            startActivity(intent)
            finish() // Close FirstActivity
        }, 3000) // 3 seconds delay

    }
}