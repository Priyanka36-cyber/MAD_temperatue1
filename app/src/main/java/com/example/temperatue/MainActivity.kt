package com.example.temperatue

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextTemperature = findViewById<EditText>(R.id.editTextTemperature)
        val radioCelsiusToFahrenheit = findViewById<RadioButton>(R.id.radioCelsiusToFahrenheit)
        val buttonConvert = findViewById<Button>(R.id.buttonConvert)
        val textViewResult = findViewById<TextView>(R.id.textViewResult)

        buttonConvert.setOnClickListener {
            val tempString = editTextTemperature.text.toString()
            if (tempString.isNotEmpty()) {
                val temp = tempString.toDouble()
                val result = if (radioCelsiusToFahrenheit.isChecked) {
                    (temp * 9 / 5) + 32
                } else {
                    (temp - 32) * 5 / 9
                }
                val df = DecimalFormat("#.##")
                textViewResult.text = df.format(result)
            } else {
                textViewResult.text = "Please enter a temperature"
            }
        }
    }
}