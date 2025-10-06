package com.example.szamkitalalo

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.szamkitalalo.R
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var editTextGuess: EditText
    private lateinit var buttonGuess: Button
    private lateinit var textViewResult: TextView
    private lateinit var textViewLives: TextView
    private lateinit var buttonRestart: Button

    private var randomNumber = 0
    private var lives = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextGuess = findViewById(R.id.editTextGuess)
        buttonGuess = findViewById(R.id.buttonGuess)
        textViewResult = findViewById(R.id.textViewResult)
        textViewLives = findViewById(R.id.textViewLives)
        buttonRestart = findViewById(R.id.buttonRestart)

        startNewGame()

        buttonGuess.setOnClickListener {
            val guessText = editTextGuess.text.toString()
            if (guessText.isEmpty()) {
                Toast.makeText(this, "Írj be egy számot!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val guess = guessText.toIntOrNull()
            if (guess == null || guess !in 1..100) {
                Toast.makeText(this, "1 és 100 közötti számot írj be!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            checkGuess(guess)
        }

        buttonRestart.setOnClickListener {
            startNewGame()
        }
    }

    private fun startNewGame() {
        randomNumber = Random.nextInt(1, 101)
        lives = 5
        textViewLives.text = "Életek: $lives"
        textViewResult.text = ""
        editTextGuess.text.clear()
        buttonGuess.isEnabled = true
    }

    private fun checkGuess(guess: Int) {
        if (guess == randomNumber) {
            textViewResult.text = "Eltaláltad, nyertél!"
            buttonGuess.isEnabled = false
        } else {
            lives--
            textViewLives.text = "Életek: $lives"
            if (lives == 0) {
                textViewResult.text = "Vesztettél! A szám: $randomNumber"
                buttonGuess.isEnabled = false
                return
            }
            if (guess < randomNumber) {
                textViewResult.text = "Nagyobb számra gondoltam!"
            } else {
                textViewResult.text = "Kisebb számra gondoltam!"
            }
        }
        editTextGuess.text.clear()
    }
}
