// 🌌 MainActivity.kt - Welcome Screen for HackOrMyth
// 👩‍💻 Created by Noluthando Zondi 🩷💜
package com.noluthando.hackormyth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 💜 Declaring the Start button variable
    private lateinit var btnStart: Button

    // ⚡ onCreate called when Welcome Screen loads
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 💜 Connect button to screen
        btnStart = findViewById(R.id.btnStart)

        android.util.Log.d("HackOrMyth", "Welcome Screen loaded 🌌")

        // 🚀 Start button clicked - go to Flashcard Screen
        btnStart.setOnClickListener {
            android.util.Log.d("HackOrMyth", "Start clicked! 🚀")
            val intent = Intent(this, FlashcardActivity::class.java)
            startActivity(intent)
        }
    }
}