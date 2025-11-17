package com.example.ecotrack

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUs : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)

        val nextButton: ImageButton = findViewById(R.id.imageButton5)
        nextButton.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }
        val CnextButton: ImageButton = findViewById(R.id.imageButton8)
        CnextButton.setOnClickListener {
            val intent = Intent(this, Notification::class.java)
            startActivity(intent)
        }
        val CCnextButton: ImageButton = findViewById(R.id.imageButton6)
        CCnextButton.setOnClickListener {
            val intent = Intent(this, Resavation::class.java)
            startActivity(intent)
        }


        val facebookButton: ImageButton = findViewById(R.id.imageButton7) // Replace with your actual ImageButton ID
        facebookButton.setOnClickListener {
            val facebookPageUrl = "https://www.facebook.com/share/1Fgc3bghYd/"  // Replace with your page link
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(facebookPageUrl))
            startActivity(intent)
        }

        val googleButton: ImageButton = findViewById(R.id.imageButton10) // Replace with your actual ImageButton ID
        googleButton.setOnClickListener {
            val googleUrl = "https://ecotrackfleetmanagement.com/"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(googleUrl))
            startActivity(intent)
        }


    }
}