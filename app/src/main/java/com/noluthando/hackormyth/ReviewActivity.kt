// 🌌 ReviewActivity.kt - Review Screen for HackOrMyth
// 👩‍💻 Created by Noluthando Zondi 🩷💜
// 📋 Shows all questions with red/green bands for wrong/correct answers

package com.noluthando.hackormyth

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// 🌌 ReviewActivity shows full question list with red/green results
class ReviewActivity : AppCompatActivity() {

    // 💜 Declaring variables
    private lateinit var layoutReviewList: LinearLayout
    private lateinit var btnBackToScore: Button

    // ⚡ onCreate called when Review Screen loads
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        // 💜 Connect variables to views
        layoutReviewList = findViewById(R.id.layoutReviewList)
        btnBackToScore = findViewById(R.id.btnBackToScore)

        // 🌟 Get score passed from ScoreActivity
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 15)

        android.util.Log.d("HackOrMyth", "Review Screen loaded 📋")

        // 📊 Add summary bar at top
        addSummaryBar(score, total)

        // 🌌 Build the review list
        buildReviewList()

        // 🔙 Back button clicked
        btnBackToScore.setOnClickListener {
            android.util.Log.d("HackOrMyth", "Back to Score clicked 🌌")
            finish()
        }
    }

    // 📊 This function adds the correct/wrong summary bar at the top
    private fun addSummaryBar(score: Int, total: Int) {
        val wrong = total - score

        // 💜 Create horizontal layout for summary bar
        val summaryLayout = LinearLayout(this)
        summaryLayout.orientation = LinearLayout.HORIZONTAL
        val summaryParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        summaryParams.bottomMargin = 24
        summaryLayout.layoutParams = summaryParams

        // ✅ Correct count box
        val correctBox = TextView(this)
        correctBox.text = "✅ $score Correct"
        correctBox.textSize = 14f
        correctBox.setTextColor(Color.parseColor("#22C55E"))
        correctBox.setBackgroundColor(Color.parseColor("#14532D"))
        correctBox.setPadding(16, 16, 16, 16)
        correctBox.gravity = android.view.Gravity.CENTER
        val correctParams = LinearLayout.LayoutParams(0,
            LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        correctParams.marginEnd = 8
        correctBox.layoutParams = correctParams

        // ❌ Wrong count box
        val wrongBox = TextView(this)
        wrongBox.text = "❌ $wrong Wrong"
        wrongBox.textSize = 14f
        wrongBox.setTextColor(Color.parseColor("#EF4444"))
        wrongBox.setBackgroundColor(Color.parseColor("#7F1D1D"))
        wrongBox.setPadding(16, 16, 16, 16)
        wrongBox.gravity = android.view.Gravity.CENTER
        val wrongParams = LinearLayout.LayoutParams(0,
            LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        wrongBox.layoutParams = wrongParams

        // 💜 Add both boxes to summary layout
        summaryLayout.addView(correctBox)
        summaryLayout.addView(wrongBox)
        layoutReviewList.addView(summaryLayout)

        android.util.Log.d("HackOrMyth", "Summary bar added: $score correct, $wrong wrong 📊")
    }

    // 📋 Build the full question review list with red/green bands
    private fun buildReviewList() {

        // 🌌 Loop through every question
        for ((index, question) in Questions.questionList.withIndex()) {

            // 💜 Create container for each question item
            val itemLayout = LinearLayout(this)
            itemLayout.orientation = LinearLayout.VERTICAL
            val itemParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            itemParams.bottomMargin = 12
            itemLayout.layoutParams = itemParams
            itemLayout.setPadding(16, 16, 16, 16)

            // 🌟 If statement to set green or red background
            if (question.isHack) {
                // ✅ Hack question = green band
                itemLayout.setBackgroundColor(Color.parseColor("#14532D"))
            } else {
                // ❌ Myth question = red band
                itemLayout.setBackgroundColor(Color.parseColor("#7F1D1D"))
            }

            // 💜 Question number and text
            val tvQuestion = TextView(this)
            tvQuestion.text = "${index + 1}. ${question.question}"
            tvQuestion.textSize = 15f
            if (question.isHack) {
                tvQuestion.setTextColor(Color.parseColor("#BBF7D0"))
            } else {
                tvQuestion.setTextColor(Color.parseColor("#FECACA"))
            }
            tvQuestion.setPadding(0, 0, 0, 8)

            // ✅ Answer and explanation
            val tvAnswer = TextView(this)
            if (question.isHack) {
                tvAnswer.text = "✅ HACK — ${question.explanation}"
                tvAnswer.setTextColor(Color.parseColor("#86EFAC"))
            } else {
                tvAnswer.text = "❌ MYTH — ${question.explanation}"
                tvAnswer.setTextColor(Color.parseColor("#FCA5A5"))
            }
            tvAnswer.textSize = 13f

            // 💜 Add question and answer to item layout
            itemLayout.addView(tvQuestion)
            itemLayout.addView(tvAnswer)

            // 🌌 Add item to review list
            layoutReviewList.addView(itemLayout)

            android.util.Log.d("HackOrMyth", "Added review item ${index + 1} 💜")
        }
    }
}