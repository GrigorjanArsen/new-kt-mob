package com.example.new_kt_mob

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

//уже были
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class Second_Activity : AppCompatActivity() {
    private lateinit var buttonToFirst: Button
    private lateinit var buttonToThird: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        buttonToFirst = findViewById(R.id.buttonToFirst)

        buttonToFirst.setOnClickListener {
            val intent = Intent(this@Second_Activity, MainActivity::class.java)
            startActivity(intent)
        }

        buttonToThird = findViewById(R.id.buttonToThird)

        buttonToThird.setOnClickListener {
            val intent = Intent(this@Second_Activity, Third_Activity::class.java)
            startActivity(intent)
        }




    }
}