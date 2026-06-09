/*
 * Name: Bryson
 * Date: June 9, 2026
 * Description: Temperature Conversion Application
 */

package com.example.temperature_conversion_app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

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

        val tempInput = findViewById<EditText>(R.id.tempInput)
        val conversionType = findViewById<RadioGroup>(R.id.conversionType)
        val convertBtn = findViewById<Button>(R.id.convertBtn)
        val resultView = findViewById<TextView>(R.id.resultView)

        convertBtn.setOnClickListener {
            val inputText = tempInput.text.toString()
            if (inputText.isNotEmpty()) {
                val inputVal = inputText.toDoubleOrNull()
                if (inputVal != null) {
                    val isToCelsius = conversionType.checkedRadioButtonId == R.id.toCelsius
                    performConversion(inputVal, isToCelsius, resultView)
                } else {
                    Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter a temperature", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun performConversion(value: Double, toCelsius: Boolean, resultView: TextView) {
        if (toCelsius) {
            // Fahrenheit to Celsius: (°F − 32) * 5/9
            // Bounds: °F Min: -100, Max: 250
            if (value < -100 || value > 250) {
                Toast.makeText(this, getString(R.string.out_of_range), Toast.LENGTH_SHORT).show()
            } else {
                val result = (value - 32) * 5 / 9
                resultView.text = String.format(Locale.getDefault(), "%s %.2f °C", getString(R.string.result_label), result)
            }
        } else {
            // Celsius to Fahrenheit: (°C × 9/5) + 32
            // Bounds: °C Min: -75, Max: 125
            if (value < -75 || value > 125) {
                Toast.makeText(this, getString(R.string.out_of_range), Toast.LENGTH_SHORT).show()
            } else {
                val result = (value * 9 / 5) + 32
                resultView.text = String.format(Locale.getDefault(), "%s %.2f °F", getString(R.string.result_label), result)
            }
        }
    }
}
