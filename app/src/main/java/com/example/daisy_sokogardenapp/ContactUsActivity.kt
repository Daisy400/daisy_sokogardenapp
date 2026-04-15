package com.example.daisy_sokogardenapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val callBtn : Button = findViewById(R.id.call)
        callBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0759432080"))
            startActivity(intent)
        }
        // end call btn

        val smsBtn : Button = findViewById(R.id.sms)
        smsBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto: =0712345678")
                putExtra("sms_body", "Hello, this is a test message")
            }
            startActivity(intent)
        }
        // end of sms btn

        val whatsappBtn : Button = findViewById(R.id.whatsapp)
        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/254712411348"))
            startActivity(intent)
        }

    }
    }
