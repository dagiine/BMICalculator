package com.example.bmicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val bmiText = findViewById<TextView>(R.id.tvBMI)
        val categoryText = findViewById<TextView>(R.id.tvCategory)
        val messageText = findViewById<TextView>(R.id.tvMessage)
        val backBtn = findViewById<Button>(R.id.btnBack)

        // BMI utga
        val bmi = intent.getDoubleExtra("BMI_VALUE", 0.0)
        bmiText.text = String.format("%.1f", bmi)

        if (bmi < 18.5) {
            categoryText.text = "Underweight"
            messageText.text  = "You are underweight."
        } else if (bmi < 25.0) {
            categoryText.text = "Normal"
            messageText.text  = "You have a normal body weight."
        } else if (bmi < 30.0) {
            categoryText.text = "Overweight"
            messageText.text  = "You are overweight."
        } else {
            categoryText.text = "Obese"
            messageText.text  = "You are obese."
        }

        backBtn.setOnClickListener {
            finish()
        }
    }
}