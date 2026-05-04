// 🌌 ScoreActivity.kt - Score Screen for HackOrMyth
// 👩‍💻 Created by Noluthando Zondi ST10531705 🩷💜
package com.noluthando.hackormyth

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

// 🌌 ScoreActivity controls the final Score Screen
class ScoreActivity : AppCompatActivity() {

    // 💜 Declaring all variables here bestie
    private lateinit var tvStars: TextView
    private lateinit var tvScoreTitle: TextView
    private lateinit var tvScoreNumber: TextView
    private lateinit var tvScoreMessage: TextView
    private lateinit var btnReview: Button
    private lateinit var btnPlayAgain: Button

    // ⚡ onCreate called when Score Screen loads
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        // 💜 Connect variables to views
        tvStars = findViewById(R.id.tvStars)
        tvScoreTitle = findViewById(R.id.tvScoreTitle)
        tvScoreNumber = findViewById(R.id.tvScoreNumber)
        tvScoreMessage = findViewById(R.id.tvScoreMessage)
        btnReview = findViewById(R.id.btnReview)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)

        // 🌟 Get score passed from FlashcardActivity
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 15)

        android.util.Log.d("HackOrMyth", "Score Screen loaded! Score: $score/$total 🏆")

        // 💜 Show personalised feedback making it fun bestie
        displayScoreFeedback(score)

        // 🎬 Animated score counting up from 0!
        animateScoreCount(score, total)

        // 🌌 Review button clicked
        btnReview.setOnClickListener {
            android.util.Log.d("HackOrMyth", "Review clicked 🌌")
            // 💜 Pass score and total to ReviewActivity
            val intent = Intent(this, ReviewActivity::class.java)
            intent.putExtra("SCORE", score)
            intent.putExtra("TOTAL", total)
            startActivity(intent)
        }

        // 🚀 Play Again button clicked
        btnPlayAgain.setOnClickListener {
            android.util.Log.d("HackOrMyth", "Play Again clicked! 🚀")
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }

    // 🎬 This function animates the score counting up from 0 to final score
    private fun animateScoreCount(finalScore: Int, total: Int) {
        android.util.Log.d("HackOrMyth", "Animating score count to $finalScore 🎬")

        // 💜 Start from 0 and count up
        var currentCount = 0
        val handler = Handler(Looper.getMainLooper())

        // ⚡ Update every 100ms until we reach final score
        val runnable = object : Runnable {
            override fun run() {
                // 🌌 Show current count
                tvScoreNumber.text = "$currentCount / $total"

                // 💜 If not at final score yet keep counting
                if (currentCount < finalScore) {
                    currentCount++
                    handler.postDelayed(this, 150)
                } else {
                    // ✨ Final score reached - bounce animation
                    tvScoreNumber.animate()
                        .scaleX(1.2f).scaleY(1.2f).setDuration(200)
                        .withEndAction {
                            tvScoreNumber.animate()
                                .scaleX(1f).scaleY(1f).setDuration(200).start()
                        }.start()
                    android.util.Log.d("HackOrMyth", "Score animation complete! 🎉")
                }
            }
        }
        // 🚀 Start the animation after short delay
        handler.postDelayed(runnable, 500)
    }

    // 👑 Show stars and message based on score
    private fun displayScoreFeedback(score: Int) {
        if (score in 13..15) {
            // 👑 Galaxy Queen!
            tvStars.text = "⭐⭐⭐"
            tvScoreTitle.text = "Galaxy Queen 👑"
            tvScoreMessage.text = "Absolutely flawless! You know your hacks from your myths like a true Galaxy Queen! The universe bows to you! 🌌💜"
            android.util.Log.d("HackOrMyth", "Galaxy Queen! 👑")
            launchConfetti()

        } else if (score in 7..12) {
            // 🚀 Shooting Star!
            tvStars.text = "⭐⭐"
            tvScoreTitle.text = "Shooting Star 🚀"
            tvScoreMessage.text = "Not bad at all! You're shooting through the galaxy with some great knowledge! Keep practising to reach Queen status! ✨"
            android.util.Log.d("HackOrMyth", "Shooting Star! 🚀")

        } else {
            // 🌙 Moonwalker!
            tvStars.text = "⭐"
            tvScoreTitle.text = "Moonwalker 🌙"
            tvScoreMessage.text = "You're just getting started on your galaxy journey! Play again and show those myths who's boss! 💜"
            android.util.Log.d("HackOrMyth", "Moonwalker! 🌙")
        }
    }

    // 🎉 Confetti explosion for Galaxy Queen!
    private fun launchConfetti() {
        val rootLayout = findViewById<ViewGroup>(android.R.id.content)
        val confettiSymbols = listOf("⭐", "✨", "💜", "🌟", "💫", "🎉", "👑", "💛")

        // 🌌 Create 30 confetti pieces
        for (i in 0..30) {
            val confetti = TextView(this)
            confetti.text = confettiSymbols[Random.nextInt(confettiSymbols.size)]
            confetti.textSize = Random.nextFloat() * 16f + 12f

            val params = ViewGroup.MarginLayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.leftMargin = Random.nextInt(900)
            params.topMargin = Random.nextInt(1800)
            confetti.layoutParams = params
            rootLayout.addView(confetti)

            // ⚡ Animate confetti falling
            confetti.animate()
                .translationY(Random.nextFloat() * 400f + 200f)
                .translationX(Random.nextFloat() * 200f - 100f)
                .alpha(0f)
                .setDuration(Random.nextLong(2000, 4000))
                .setStartDelay(Random.nextLong(0, 1500))
                .withEndAction { rootLayout.removeView(confetti) }
                .start()
        }
        android.util.Log.d("HackOrMyth", "Confetti launched! 🎉👑")
    }
}