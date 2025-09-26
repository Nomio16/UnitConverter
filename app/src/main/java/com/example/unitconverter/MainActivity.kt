package com.example.unitconverter

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupCategoryCards()
    }

    private fun setupCategoryCards() {
        // Урт
        findViewById<LinearLayout>(R.id.layoutLength).setOnClickListener {
            openConverter("Урт")
        }

        // Масс
        findViewById<LinearLayout>(R.id.layoutMass).setOnClickListener {
            openConverter("Масс")
        }

        // Хугацаа
        findViewById<LinearLayout>(R.id.layoutTime).setOnClickListener {
            openConverter("Хугацаа")
        }

        // Температур
        findViewById<LinearLayout>(R.id.layoutTemperature).setOnClickListener {
            openConverter("Температур")
        }

        // Цахилгаан гүйдэл
        findViewById<LinearLayout>(R.id.layoutCurrent).setOnClickListener {
            openConverter("Цахилгаан гүйдэл")
        }

        // Гэрлийн хүч
        findViewById<LinearLayout>(R.id.layoutLight).setOnClickListener {
            openConverter("Гэрлийн хүч")
        }

        // Бодисын хэмжээ
        findViewById<LinearLayout>(R.id.layoutSubstance).setOnClickListener {
            openConverter("Бодисын хэмжээ")
        }
    }

    private fun openConverter(category: String) {
        val intent = Intent(this, ConverterActivity::class.java)
        intent.putExtra("CATEGORY", category)
        startActivity(intent)
    }
}
