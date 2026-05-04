// 🌌 FlashcardActivity.kt - Flashcard Game Screen for HackOrMyth
// 👩‍💻 Created by Noluthando Zondi 🩷💜
package com.noluthando.hackormyth

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class FlashcardActivity : AppCompatActivity() {

    // 💜 Here I am Declaring all variables
    private lateinit var tvQuestion: TextView
    private lateinit var tvFeedback: TextView
    private lateinit var tvQuestionCounter: TextView
    private lateinit var tvCurrentScore: TextView
    private lateinit var btnHack: Button
    private lateinit var btnMyth: Button
    private lateinit var btnNext: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var flashCard: CardView
    private lateinit var layoutAnswerButtons: View

    // 🌟 Game tracking variables over here
    private var currentQuestionIndex = 0
    private var score = 0
    private val questions = Questions.questionList.shuffled()

    // ⚡ onCreate called when screen loads
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flashcard)

        // 💜 Connect variables to views
        tvQuestion = findViewById(R.id.tvQuestion)
        tvFeedback = findViewById(R.id.tvFeedback)
        tvQuestionCounter = findViewById(R.id.tvQuestionCounter)
        tvCurrentScore = findViewById(R.id.tvCurrentScore)
        btnHack = findViewById(R.id.btnHack)
        btnMyth = findViewById(R.id.btnMyth)
        btnNext = findViewById(R.id.btnNext)
        progressBar = findViewById(R.id.progressBar)
        flashCard = findViewById(R.id.flashCard)
        layoutAnswerButtons = findViewById(R.id.layoutAnswerButtons)

        android.util.Log.d("HackOrMyth", "Flashcard Screen loaded 🌌")

        // 💡 Show popup first then load question just to show you how to play
        showHackMythPopup()

        // ✅ Hack button clicked
        btnHack.setOnClickListener {
            android.util.Log.d("HackOrMyth", "Hack clicked 💜")
            btnHack.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100)
                .withEndAction {
                    btnHack.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                }.start()
            checkAnswer(true)
        }

        // ❌ Myth button clicked
        btnMyth.setOnClickListener {
            android.util.Log.d("HackOrMyth", "Myth clicked 💜")
            btnMyth.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100)
                .withEndAction {
                    btnMyth.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                }.start()
            checkAnswer(false)
        }

        // ⚡ Next button clicked
        btnNext.setOnClickListener {
            currentQuestionIndex++
            if (currentQuestionIndex >= questions.size) {
                goToScoreScreen()
            } else {
                loadQuestion()
            }
        }
    }

    // 💡 Popup explaining Hack = True and Myth = False
    private fun showHackMythPopup() {
        android.util.Log.d("HackOrMyth", "Showing Hack/Myth popup 💡")

        val dialog = AlertDialog.Builder(this)
            .setTitle("⚡ How To Play!")
            .setMessage(
                "✅ HACK = TRUE\n" +
                        "The statement is a real life hack!\n\n" +
                        "❌ MYTH = FALSE\n" +
                        "The statement is just an urban myth!\n\n" +
                        "💜 Good luck Galaxy Queen! 👑"
            )
            .setPositiveButton("LET'S GO! 🚀") { dialog, _ ->
                // 💜 Dismiss popup then load first question
                dialog.dismiss()
                loadQuestion()
            }
            .setCancelable(false)
            .create()

        dialog.show()

        // 💜 Style the button purple
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            ?.setTextColor(getColor(R.color.galaxy_purple))
    }

    // 🌌 Load current question
    private fun loadQuestion() {
        val currentQuestion = questions[currentQuestionIndex]

        // 📊 Update progress
        progressBar.progress = currentQuestionIndex + 1
        tvQuestionCounter.text = "${currentQuestionIndex + 1} of ${questions.size}"
        tvCurrentScore.text = "⭐ Score: $score"

        // ⚡ Card flip animation
        val flipOut = AnimationUtils.loadAnimation(this, android.R.anim.slide_out_right)
        val flipIn = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left)

        flashCard.startAnimation(flipOut)
        Handler(Looper.getMainLooper()).postDelayed({
            tvQuestion.text = currentQuestion.question
            tvFeedback.visibility = View.GONE
            btnNext.visibility = View.GONE
            layoutAnswerButtons.visibility = View.VISIBLE
            btnHack.backgroundTintList = getColorStateList(R.color.galaxy_purple)
            btnMyth.backgroundTintList = getColorStateList(R.color.cosmic_blue)
            flashCard.startAnimation(flipIn)
        }, 300)

        android.util.Log.d("HackOrMyth", "Loaded Q${currentQuestionIndex + 1} 🌌")
    }

    // ⚡ Check if answer is correct
    private fun checkAnswer(userSaidHack: Boolean) {
        val currentQuestion = questions[currentQuestionIndex]
        val isCorrect = userSaidHack == currentQuestion.isHack

        if (isCorrect) {
            score++
            tvFeedback.text = "✅ Correct! ${currentQuestion.explanation}"
            tvFeedback.setTextColor(getColor(R.color.soft_purple))
            android.util.Log.d("HackOrMyth", "Correct! Score: $score 🌟")
        } else {
            tvFeedback.text = "❌ Wrong! ${currentQuestion.explanation}"
            tvFeedback.setTextColor(getColor(R.color.neon_pink))
            android.util.Log.d("HackOrMyth", "Wrong! Score: $score 💔")
        }

        tvFeedback.visibility = View.VISIBLE

        if (currentQuestion.isHack) {
            btnHack.backgroundTintList = getColorStateList(android.R.color.holo_green_dark)
        } else {
            btnMyth.backgroundTintList = getColorStateList(android.R.color.holo_red_dark)
        }

        layoutAnswerButtons.visibility = View.GONE
        btnNext.visibility = View.VISIBLE
        tvCurrentScore.text = "⭐ Score: $score"
    }

    // 🏆 Go to Score Screen
    private fun goToScoreScreen() {
        android.util.Log.d("HackOrMyth", "Game over! Score: $score 🏆")
        val intent = Intent(this, ScoreActivity::class.java)
        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questions.size)
        startActivity(intent)
        finish()
    }
}