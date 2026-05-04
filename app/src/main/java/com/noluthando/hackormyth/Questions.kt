// 🌌 Questions.kt - All 15 Life Hack questions for HackOrMyth
// 👩‍💻 Created by Noluthando Zondi ST10531705 🩷💜
// ⚡ This object holds all the flashcard data for the game

package com.noluthando.hackormyth

// 💜 Data class to store each flashcard question
data class HackQuestion(
    val question: String,      // 📝 The statement shown to the user
    val isHack: Boolean,       // ✅ True = Hack, False = Myth
    val explanation: String    // 💡 Fun fact explanation shown after answer
)

// 🌌 Object that stores all 15 questions
object Questions {

    // 📋 The full list of 15 Life Hack vs Myth questions
    val questionList = listOf(

        // 🌟 Question 1
        HackQuestion(
            question = "Putting your phone in rice fixes water damage. 🍚",
            isHack = false,
            explanation = "❌ MYTH! Rice doesn't actually absorb moisture fast enough. Silica gel packets work way better! 💡"
        ),

        // 🌟 Question 2
        HackQuestion(
            question = "Drinking coffee before a nap makes you wake up more refreshed. ☕",
            isHack = true,
            explanation = "✅ HACK! It takes 20 mins for caffeine to kick in — perfect timing for a power nap! 💡"
        ),

        // 🌟 Question 3
        HackQuestion(
            question = "You only use 10% of your brain at any time. 🧠",
            isHack = false,
            explanation = "❌ MYTH! Brain scans show we use virtually all parts of our brain every single day! 💡"
        ),

        // 🌟 Question 4
        HackQuestion(
            question = "Chewing gum while cutting onions stops your eyes from watering. 🧅",
            isHack = true,
            explanation = "✅ HACK! Chewing gum makes you breathe through your mouth, reducing the gas reaching your eyes! 💡"
        ),

        // 🌟 Question 5
        HackQuestion(
            question = "Reading in dim light permanently damages your eyesight. 👁️",
            isHack = false,
            explanation = "❌ MYTH! It causes eye strain but no permanent damage. Your eyes recover fully! 💡"
        ),

        // 🌟 Question 6
        HackQuestion(
            question = "Putting a wooden spoon over a boiling pot stops it from overflowing. 🥄",
            isHack = true,
            explanation = "✅ HACK! The spoon pops the bubbles and stops the pot from boiling over! 💡"
        ),

        // 🌟 Question 7
        HackQuestion(
            question = "Humans swallow 8 spiders in their sleep every year. 🕷️",
            isHack = false,
            explanation = "❌ MYTH! Spiders avoid humans. This was actually invented as an example of fake facts people believe! 💡"
        ),

        // 🌟 Question 8
        HackQuestion(
            question = "Freezing a new pair of jeans kills bacteria instead of washing them. 👖",
            isHack = false,
            explanation = "❌ MYTH! Freezing doesn't kill bacteria — it just temporarily stops them. Washing is still needed! 💡"
        ),

        // 🌟 Question 9
        HackQuestion(
            question = "Applying toothpaste to a pimple overnight reduces its size. 🦷",
            isHack = false,
            explanation = "❌ MYTH! Toothpaste can irritate skin and make it worse. Use proper spot treatment instead! 💡"
        ),

        // 🌟 Question 10
        HackQuestion(
            question = "Keeping bread in the fridge makes it last longer. 🍞",
            isHack = false,
            explanation = "❌ MYTH! Fridge air actually dries bread out faster. Keep it at room temperature or freeze it! 💡"
        ),

        // 🌟 Question 11
        HackQuestion(
            question = "Using your phone's airplane mode charges it faster. ✈️",
            isHack = true,
            explanation = "✅ HACK! Airplane mode stops background apps and signals, so your battery charges noticeably faster! 💡"
        ),

        // 🌟 Question 12
        HackQuestion(
            question = "Eating carrots improves your night vision. 🥕",
            isHack = false,
            explanation = "❌ MYTH! Carrots help if you have a Vitamin A deficiency, but won't give normal eyes super vision! 💡"
        ),

        // 🌟 Question 13
        HackQuestion(
            question = "A rubber band around an open paint can prevents drips. 🎨",
            isHack = true,
            explanation = "✅ HACK! Stretch a rubber band across the opening and wipe your brush on it — no drips at all! 💡"
        ),

        // 🌟 Question 14
        HackQuestion(
            question = "You can charge your phone faster by putting it in the freezer. 🧊",
            isHack = false,
            explanation = "❌ MYTH! Extreme cold actually damages batteries and slows charging! Never do this! 💡"
        ),

        // 🌟 Question 15
        HackQuestion(
            question = "Writing something down helps you remember it better than typing it. ✍️",
            isHack = true,
            explanation = "✅ HACK! Studies show handwriting engages more of your brain and boosts memory retention! 💡"
        )
    )
}