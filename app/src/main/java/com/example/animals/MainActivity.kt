package com.example.animals

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var soundText: TextView
    private lateinit var timerText: TextView
    private lateinit var option1: ImageView
    private lateinit var option2: ImageView
    private lateinit var option3: ImageView
    private lateinit var scoreText: TextView
    private lateinit var bonusText: TextView
    private lateinit var menuButton: Button
    private var score = 0
    private var correctAnswers = 0
    private var correctAnimal: Animal? = null
    private var timer: CountDownTimer? = null
    private var isBonusRound = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        soundText = findViewById(R.id.soundText)
        timerText = findViewById(R.id.timerText)
        option1 = findViewById(R.id.option1)
        option2 = findViewById(R.id.option2)
        option3 = findViewById(R.id.option3)
        scoreText = findViewById(R.id.scoreText)
        bonusText = findViewById(R.id.bonusText)
        menuButton = findViewById(R.id.menuButton)

        setupClickListeners()
        startNewRound()
    }

    private fun setupClickListeners() {
        option1.setOnClickListener { checkAnswer(option1) }
        option2.setOnClickListener { checkAnswer(option2) }
        option3.setOnClickListener { checkAnswer(option3) }
        menuButton.setOnClickListener {
            val intent = Intent(this, MainMenuActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun startNewRound() {
        timer?.cancel()
        isBonusRound = correctAnswers > 0 && correctAnswers % 5 == 0
        val timeLimit = if (isBonusRound) 5L else 10L
        startTimer(timeLimit)

        val shuffledAnimals = animals.shuffled()
        correctAnimal = shuffledAnimals[0]
        val wrong1 = shuffledAnimals[1]
        val wrong2 = shuffledAnimals[2]

        soundText.text = correctAnimal?.sound

        val options = listOf(correctAnimal, wrong1, wrong2).shuffled()
        option1.setImageResource(options[0]!!.imageRes)
        option1.tag = options[0]
        option2.setImageResource(options[1]!!.imageRes)
        option2.tag = options[1]
        option3.setImageResource(options[2]!!.imageRes)
        option3.tag = options[2]

        if (Random.nextBoolean()) {
            option1.rotation = if (Random.nextBoolean()) 90f else 270f
            option2.rotation = if (Random.nextBoolean()) 90f else 270f
            option3.rotation = if (Random.nextBoolean()) 90f else 270f
        } else {
            option1.rotation = 0f
            option2.rotation = 0f
            option3.rotation = 0f
        }

        scoreText.text = "Правильные ответы: $score"
        bonusText.text = if (isBonusRound) "Бонусный раунд! x2 очков" else ""
    }

    private fun startTimer(timeLimit: Long) {
        timer = object : CountDownTimer(timeLimit * 1000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timerText.text = "Время: ${millisUntilFinished / 1000}"
            }
            override fun onFinish() {
                checkAnswer(null)
            }
        }.start()
    }

    private fun checkAnswer(selected: ImageView?) {
        timer?.cancel()
        if (selected != null) {
            val selectedAnimal = selected.tag as Animal
            if (selectedAnimal == correctAnimal) {
                correctAnswers++
                score += if (isBonusRound) 2 else 1 // Удваиваем очки в бонусном раунде
                startNewRound()
            } else {
                saveHighScore(score)
                val intent = Intent(this, GameOverActivity::class.java)
                intent.putExtra("score", score)
                startActivity(intent)
                finish()
            }
        } else {
            saveHighScore(score)
            val intent = Intent(this, GameOverActivity::class.java)
            intent.putExtra("score", score)
            startActivity(intent)
            finish()
        }
    }

    private fun saveHighScore(score: Int) {
        val sharedPref = getSharedPreferences("GamePrefs", Context.MODE_PRIVATE)
        val highScore = sharedPref.getInt("highScore", 0)
        if (score > highScore) {
            sharedPref.edit().putInt("highScore", score).apply()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}