package com.example.autocool

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGetStarted: Button = findViewById(R.id.btnGetStarted)

        btnGetStarted.setOnClickListener {
            // ✅ Fixed: Go to LoginActivity instead of HomeActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // optional: prevents going back to landing page
        }
    }
}
