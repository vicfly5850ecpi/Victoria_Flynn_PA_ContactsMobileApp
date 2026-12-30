package com.example.victoriaflynn_contactsaddressbook

import android.content.Intent
import android.widget.Button
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
//Victoria Flynn
//PA - Contacts Mobile App
//December 29, 2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val alexButton = findViewById<Button>(R.id.btnAlex)
        val ashleyButton = findViewById<Button>(R.id.btnAshley)

        alexButton.setOnClickListener {
            startActivity(Intent(this, AlexActivity::class.java))
        }
        ashleyButton.setOnClickListener {
            startActivity(Intent(this, AshleyActivity::class.java))
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}