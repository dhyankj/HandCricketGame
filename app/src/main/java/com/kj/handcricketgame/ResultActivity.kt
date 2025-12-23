package com.kj.handcricketgame

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kj.handcricketgame.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get result text from GameActivity
        val result = intent.getStringExtra("RESULT_TEXT")
        binding.resultText.text = result

        binding.playAgainBtn.setOnClickListener {
            startActivity(Intent(this, Welcome::class.java))
            finish()
        }
    }
}
