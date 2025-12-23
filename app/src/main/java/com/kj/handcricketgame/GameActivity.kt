package com.kj.handcricketgame

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kj.handcricketgame.databinding.ActivityGameBinding
import java.util.Random
import android.content.Intent

class GameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding

    private var userScore = 0
    private var systemScore = 0
    private var isOut = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Button mapping based on your XML
        binding.button5.setOnClickListener { playGame(1) }
        binding.button3.setOnClickListener { playGame(2) }
        binding.button7.setOnClickListener { playGame(3) }
        binding.button4.setOnClickListener { playGame(4) }
        binding.button2.setOnClickListener { playGame(5) }
        binding.button6.setOnClickListener { playGame(6) }

        updateScore()
    }

    private fun playGame(userNumber: Int) {

        if (isOut) return

        val systemNumber = Random().nextInt(6) + 1

        Toast.makeText(
            this,
            "You: $userNumber | System: $systemNumber",
            Toast.LENGTH_SHORT
        ).show()

        if (userNumber == systemNumber) {
            isOut = true
            decideWinner()
        } else {
            userScore += userNumber
            systemScore += systemNumber
            updateScore()
        }
    }

    private fun updateScore() {
        // Using existing TextView (textView)
        binding.textView.text =
            "Player: $userScore  |  System: $systemScore"
    }

    private fun decideWinner() {

        val resultText = when {
            userScore > systemScore -> "🎉 YOU WIN!"
            userScore < systemScore -> "😢 SYSTEM WINS!"
            else -> "🤝 MATCH DRAW!"
        }

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("RESULT_TEXT", resultText)
        startActivity(intent)

        finish() // close GameActivity
    }


}
