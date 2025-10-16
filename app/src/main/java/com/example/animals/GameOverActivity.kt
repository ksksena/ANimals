package com.example.animals

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class GameOverActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.game_over)

        val finalScoreText: TextView = findViewById(R.id.finalScoreText)
        val restartButton: Button = findViewById(R.id.restartButton)
        val menuButton: Button = findViewById(R.id.menuButton)

        val score = intent.getIntExtra("score", 0)
        val highScore = getSharedPreferences("GamePrefs", MODE_PRIVATE).getInt("highScore", 0)
        finalScoreText.text = "Игра окончена! Правильные ответы: $score\nРекорд: $highScore"

        restartButton.setOnClickListener {
            val intent = Intent(this, SilhouetteActivity::class.java) // Для игры по силуэтам
            startActivity(intent)
            finish()
        }

        menuButton.setOnClickListener {
            val intent = Intent(this, MainMenuActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}