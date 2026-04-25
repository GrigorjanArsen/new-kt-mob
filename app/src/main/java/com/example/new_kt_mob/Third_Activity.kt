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

class Third_Activity : AppCompatActivity() {
    private lateinit var buttonBackToSecond: Button
    private lateinit var buttonToFourth: Button

    private lateinit var buttonChangeMonth: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_third)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        buttonBackToSecond = findViewById(R.id.buttonBackToSecond)
        buttonToFourth = findViewById(R.id.buttonToFourth)
        buttonBackToSecond.setOnClickListener {
            val intent = Intent(this@Third_Activity, Second_Activity::class.java)
            startActivity(intent)
        }

        buttonToFourth.setOnClickListener {
            val intent = Intent(this@Third_Activity, Fourth_Activity::class.java)
            startActivity(intent)
        }

        buttonChangeMonth = findViewById(R.id.buttonChangeMonth)

        buttonChangeMonth.setOnClickListener {
            showMonthList()
        }
    }
    private fun showMonthList() {
        val months = arrayOf("Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
            "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь")

        AlertDialog.Builder(this)
            .setTitle("Выберите месяц")
            .setItems(months) {_, which ->
                Toast.makeText(this, "Вы выбрали: ${months[which]}", Toast.LENGTH_SHORT).show()
            }
            .show()
    }


}