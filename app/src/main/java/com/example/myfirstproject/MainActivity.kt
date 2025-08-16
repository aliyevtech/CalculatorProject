package com.example.myfirstproject

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myfirstproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }

    fun plus(view: View) {
        val firstEditText = binding.editTextNumber.text
        val secondEditText = binding.editTextNumber2.text
        if (firstEditText.isEmpty() || firstEditText.isBlank() || secondEditText.isEmpty() || secondEditText.isBlank()) {
            binding.textView3.text = "Please fill all fields..."
            return
        }
        val firstNumber = binding.editTextNumber.text.toString().toInt()
        val secondNumber = binding.editTextNumber2.text.toString().toInt()
        val result = firstNumber + secondNumber
        println("Result: $result")
        binding.textView3.text = "Result: $result"

    }

    fun minus(view: View) {
        val firstEditText = binding.editTextNumber.text
        val secondEditText = binding.editTextNumber2.text
        if (firstEditText.isEmpty() || firstEditText.isBlank() || secondEditText.isEmpty() || secondEditText.isBlank()) {
            binding.textView3.text = "Please fill all fields..."
            return
        }
        val firstNumber = binding.editTextNumber.text.toString().toInt()
        val secondNumber = binding.editTextNumber2.text.toString().toInt()
        val result = firstNumber - secondNumber
        println("Result: $result")
        binding.textView3.text = "Result: $result"

    }

    fun multipy(view: View) {
        val firstEditText = binding.editTextNumber.text
        val secondEditText = binding.editTextNumber2.text
        if (firstEditText.isEmpty() || firstEditText.isBlank() || secondEditText.isEmpty() || secondEditText.isBlank()) {
            binding.textView3.text = "Please fill all fields..."
            return
        }
        val firstNumber = binding.editTextNumber.text.toString().toInt()
        val secondNumber = binding.editTextNumber2.text.toString().toInt()
        val result = firstNumber * secondNumber
        println("Result: $result")
        binding.textView3.text = "Result: $result"

    }

    fun divide(view: View) {
        var result = 0.toDouble()
        val firstEditText = binding.editTextNumber.text
        val secondEditText = binding.editTextNumber2.text
        val resultText = binding.textView3
        if (firstEditText.isEmpty() || firstEditText.isBlank() || secondEditText.isEmpty() || secondEditText.isBlank()) {
            resultText.text = "Please fill all fields..."
            return
        }
        val firstNumber = firstEditText.toString().toInt()
        val secondNumber = secondEditText.toString().toInt()

        if (secondNumber.toDouble() == 0.toDouble()) {
            resultText.text = "Cannot divide by zero..."
            return
        }
        if (firstNumber % secondNumber != 0) {
            result = firstNumber.toDouble() / secondNumber.toDouble()
            resultText.text = "Result: $result"
        } else {
            result = firstNumber.toDouble() / secondNumber.toDouble()
            resultText.text = "Result: ${result.toInt()}"
        }

    }

}