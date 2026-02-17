package com.example.task_roll_dice_depi

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var totalScore = 0
    private var rollCount = 0
    private val maxRolls = 3

    private lateinit var diceImage: ImageView
    private lateinit var scoreText: TextView
    private lateinit var totalScoreText: TextView
    private lateinit var rollButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        diceImage = findViewById(R.id.diceImage)
        scoreText = findViewById(R.id.score)
        totalScoreText = findViewById(R.id.total)
        rollButton = findViewById(R.id.btnroll)

        rollButton.setOnClickListener {
            if (rollCount < maxRolls) {
                rollDice()
            } else {
                totalScoreText.text = "Game Over! Total: $totalScore"
            }
        }
    }

  fun rollDice() {
        val diceRoll = Random.nextInt(1, 7) // رقم من 1 إلى 6
        val score = diceRoll * 10
        totalScore += score
        rollCount++


        scoreText.text = "Roll $rollCount: $score points"
        totalScoreText.text = "Total: $totalScore"


        val drawableResource = when(diceRoll) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            6 -> R.drawable.dice_6
            else -> R.drawable.dice_1
        }

        diceImage.setImageResource(drawableResource)
    }
}