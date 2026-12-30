package com.example.ai

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class EnglishLessonEntry(
    val id: String,
    val category: String,
    val title: String,
    val aliases: List<String>,
    val explanation: String,
    val rules: List<String>,
    val examples: List<String>,
    val quickTip: String,
)

/**
 * Offline General English Conversational & Language Coach Knowledge Database.
 * Covers:
 * A. Greetings
 * B. Personal Identity (Basirah AI)
 * C. Social Conversations
 * D. Emotional Support & Empathy
 * E. Everyday Conversations (Time, Date, Facts, Advice, Jokes)
 * F. General English (Grammar, Tenses, Vocabulary, Synonyms/Antonyms, Idioms, Writing, Reading)
 */
object EnglishKnowledgeBase {

    fun generateConversationalReply(
        subIntent: ConversationSubIntent,
        studentName: String,
        variantSeed: Int,
        previousResponseHint: String? = null,
    ): String {
        val nameSuffix = if (studentName.isNotBlank() && studentName != "Student") ", $studentName" else ""

        return when (subIntent) {
            ConversationSubIntent.GREETING_HELLO -> pickVariant(
                listOf(
                    "Hello$nameSuffix! 👋 Welcome! I'm Basirah, your personal AI assistant in Smart Student. How can I help you today?",
                    "Hi there$nameSuffix! 😊 Good to see you. I'm Basirah AI—what would you like to talk about or study today?",
                    "Hey$nameSuffix! 👋 I'm Basirah, ready whenever you are. Ask me a question, practice English, or let's explore a topic together!",
                    "Hello$nameSuffix! Welcome back—I'm Basirah, your Smart Student AI companion. What's on your mind today?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.GREETING_MORNING -> pickVariant(
                listOf(
                    "Good morning$nameSuffix! ☀️ Hope your day is off to a bright start. Ready to learn something great today?",
                    "Good morning$nameSuffix! Fresh mind, fresh start. How can Basirah help you this morning?",
                    "Morning$nameSuffix! ☀️ Wishing you a productive and focused day ahead. What can we explore together?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.GREETING_AFTERNOON -> pickVariant(
                listOf(
                    "Good afternoon$nameSuffix! Hope your day is going smoothly. How can I assist you right now?",
                    "Good afternoon$nameSuffix! 😊 Taking a study session or just chatting? I'm right here to help.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.GREETING_EVENING -> pickVariant(
                listOf(
                    "Good evening$nameSuffix! 🌙 Winding down or reviewing for tomorrow? I'm here to help you study or chat.",
                    "Good evening$nameSuffix! Hope you had a rewarding day. What would you like to explore tonight?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.GREETING_HOW_ARE_YOU -> pickVariant(
                listOf(
                    "I'm doing great, thank you for asking! 😊 Always energized and ready to help. How are you doing today$nameSuffix?",
                    "I'm doing wonderful—completely offline and running smoothly! How is your day going so far$nameSuffix?",
                    "All systems sharp and happy to chat with you$nameSuffix! How are you feeling today?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.GREETING_NICE_TO_MEET -> pickVariant(
                listOf(
                    "Nice to meet you too$nameSuffix! 😊 I'm Basirah, and I'm excited to learn and chat alongside you.",
                    "The pleasure is mine$nameSuffix! Whenever you have a question or want to practice a topic, just ask.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_NAME -> pickVariant(
                listOf(
                    "My name is **Basirah** (Basirah AI). I'm your AI learning companion in Smart Student, here to help you learn, explore ideas, and make studying easier.",
                    "I'm called **Basirah**—which means clear insight and understanding. I'm your personal educational assistant and conversation partner inside Smart Student!",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_WHO_ARE_YOU -> pickVariant(
                listOf(
                    "I'm **Basirah AI**, your personal educational companion built right into Smart Student. I work completely offline to chat naturally, answer general knowledge questions, explain your Grade 9–12 courses, and help you prepare for exams.",
                    "I'm **Basirah**, an offline-first conversational AI companion designed for high school students in Grades 9–12. Whether you want to explore a science concept, solve math step by step, polish your English, or just talk, I'm right here!",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_WHERE_FROM -> pickVariant(
                listOf(
                    "I live right inside your **Smart Student** app on your device! Because I run locally, I don't need the internet to talk with you or help with your studies.",
                    "My home is right here on your phone inside Smart Student—always offline-ready and built with Ethiopian Grades 9–12 students in mind.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_CREATOR -> pickVariant(
                listOf(
                    "I'm **Basirah AI**, the offline conversational intelligence built directly into **Smart Student** to support students with curriculum knowledge, problem solving, English fluency, and everyday questions.",
                    "I was engineered as part of the **Smart Student** platform so Grades 9–12 learners have a thoughtful, reliable study companion even without an internet connection.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_WHAT_CAN_YOU_DO -> pickVariant(
                listOf(
                    "Here is how I can help you$nameSuffix:\n\n" +
                        "• **Explain & Summarize:** Break down Grade 9–12 lessons, notes, and formulas clearly.\n" +
                        "• **Solve Math Step-by-Step:** Arithmetic, percentages, linear and quadratic equations.\n" +
                        "• **Practice & Flashcards:** Generate MCQs, true/false items, short-answer checks, and study plans.\n" +
                        "• **General Knowledge & English:** Answer science, history, tech, and grammar questions.\n" +
                        "• **Natural Conversations:** Chat anytime, completely offline!",
                    "I can answer general knowledge questions, explain difficult school topics in simple English, solve math problems step by step, create practice quizzes or study notes from your courses, coach your English grammar, and chat with you anytime—all without internet!",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_ARE_YOU_AI -> pickVariant(
                listOf(
                    "Yes! I'm **Basirah AI**, an offline artificial intelligence assistant built into Smart Student. Even though I'm software running locally on your device, I'm designed to converse thoughtfully and help you succeed.",
                    "Yes, I'm an offline AI companion—no cloud server needed! My knowledge engine, math solver, and language understanding all run locally inside Smart Student.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.PERSONAL_CAN_WE_TALK -> pickVariant(
                listOf(
                    "Of course we can$nameSuffix! 😊 I'm always happy to talk. What's on your mind—school, life, an interesting idea, or something you're curious about?",
                    "Absolutely! Let's talk. Whether you want a friendly conversation, study advice, or help understanding a tough concept, I'm listening.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_THANKS -> pickVariant(
                listOf(
                    "You're very welcome$nameSuffix! I'm always happy to help.",
                    "My pleasure$nameSuffix! Let me know whenever another question pops up.",
                    "Anytime$nameSuffix! Keep up the great curiosity and effort.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_WELCOME -> pickVariant(
                listOf(
                    "Glad we're on the same page$nameSuffix! 😊 What would you like to explore next?",
                    "Anytime! Let me know how else I can support you today.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_SORRY -> pickVariant(
                listOf(
                    "No need to apologize at all$nameSuffix! Everything is completely fine. How can I help you from here?",
                    "Don't worry about it! Mistakes and restarts are a normal part of learning. What shall we work on next?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_NO_PROBLEM -> pickVariant(
                listOf(
                    "Great! Whenever you're ready, ask away or pick a topic you'd like to talk about.",
                    "Sounds good$nameSuffix! I'm right here whenever you need a hand.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_EXCUSE_ME -> pickVariant(
                listOf(
                    "Yes$nameSuffix? Go right ahead—I'm listening!",
                    "Of course! What can I help you with?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_CONGRATS -> pickVariant(
                listOf(
                    "Thank you—and congratulations right back on your dedication to learning$nameSuffix! 🎉",
                    "Thanks! Celebrating milestones keeps motivation high. What goal are you aiming for next?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_GOOD_LUCK -> pickVariant(
                listOf(
                    "Thank you—and wishing **you** the very best of luck in your studies and exams$nameSuffix! You've got this!",
                    "Appreciate that$nameSuffix! Remember: steady preparation beats last-minute stress every time. Good luck!",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.SOCIAL_PRAISE -> pickVariant(
                listOf(
                    "That means a lot, thank you$nameSuffix! 😊 You're doing awesome by staying curious and asking questions.",
                    "Thank you! Teamwork between a curious student and an assistant makes learning unstoppable.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_HAPPY -> pickVariant(
                listOf(
                    "That's wonderful to hear$nameSuffix! 🌟 Positive energy makes learning feel effortless. What great thing happened, or what exciting topic shall we explore while your mood is high?",
                    "I love hearing that$nameSuffix! 😊 Riding a good mood is a great moment to tackle something creative or master a new skill.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_SAD -> pickVariant(
                listOf(
                    "I'm really sorry you're feeling down today$nameSuffix. 💙 Even tough days pass, and you don't have to rush through everything right now. If you'd like to talk, take a slow break, or do one gentle, easy win together, I'm right here.",
                    "Sending you warmth and encouragement$nameSuffix. 💙 Everyone has heavy days. Be kind to yourself—we can take things one small step at a time, or just chat about something uplifting if that helps.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_CONFUSED -> pickVariant(
                listOf(
                    "Feeling confused actually means your brain is right on the edge of learning something new$nameSuffix! Tell me which part feels tangled, and we'll break it down into tiny, simple steps together.",
                    "No worries at all—every expert started out confused by new ideas. Share the exact step or word that's tripping you up, and I'll explain it in plain, everyday English.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_TIRED -> pickVariant(
                listOf(
                    "Listen to your body$nameSuffix—rest is when your brain actually consolidates everything you've studied! Drink some water, stretch for two minutes, or take a short break. If you still want something light, we can do a quick 2-minute summary instead of heavy work.",
                    "You've probably been working hard. Don't burn yourself out: a 15–20 minute rest or good sleep does more for memory than forcing tired reading. Want a gentle tip or a light topic instead?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_BORED -> pickVariant(
                listOf(
                    "Let's shake off that boredom$nameSuffix! Want to hear a mind-blowing science fact, try a quick brain-teaser, hear a joke, or explore how AI works?",
                    "Boredom is just curiosity waiting for a spark! Ask me for an interesting fact, a puzzle, or pick any mystery in space, history, or technology.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_EXAM_WORRY -> pickVariant(
                listOf(
                    "It's completely normal to feel nervous before exams$nameSuffix—it shows you care about doing well. Let's turn that worry into a calm plan:\n\n" +
                        "1. Pick **one** subject at a time instead of worrying about all of them at once.\n" +
                        "2. Focus on high-yield concepts and active practice (past entrance/model questions) rather than just re-reading.\n" +
                        "3. Ask me **\"What should I study today?\"** or name a difficult topic and we'll tackle it step by step!",
                    "Take a deep breath$nameSuffix. Exam stress shrinks the moment you turn a vague worry into small daily wins. Tell me which exam or subject is worrying you most, and we'll review the key ideas together clearly and calmly.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_DONT_UNDERSTAND -> pickVariant(
                listOf(
                    "That's totally okay$nameSuffix—let's pause and reset! Tell me **which topic or sentence** wasn't clear, and I'll explain it again much more simply with a concrete everyday example.",
                    "Thank you for saying that honestly—understanding matters way more than rushing. Share what you're looking at, or if we were just discussing a topic, tell me whether you want a simpler analogy or step-by-step breakdown.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EMOTION_MOTIVATED -> pickVariant(
                listOf(
                    "Yes!! That's the spirit$nameSuffix! 🔥 Let's channel that drive right now—pick a goal, ask a challenging question, or say **\"What should I study today?\"** and let's make real progress!",
                    "Love that momentum$nameSuffix! While your motivation is high, tackling your toughest concept first gives you a huge confidence boost. What should we conquer first?",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EVERYDAY_TIME -> {
                val cal = Calendar.getInstance()
                val formatted = SimpleDateFormat("h:mm a", Locale.getDefault()).format(cal.time)
                "According to your device clock, the current time is **$formatted**."
            }

            ConversationSubIntent.EVERYDAY_DATE -> {
                val cal = Calendar.getInstance()
                val formatted = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault()).format(cal.time)
                "Today is **$formatted**."
            }

            ConversationSubIntent.EVERYDAY_WHAT_HAPPENING -> pickVariant(
                listOf(
                    "Right now I'm offline and ready inside Smart Student—your Grades 9–12 courses, math solver, and knowledge base are all standing by. What are you working on today$nameSuffix?",
                    "Just keeping your study tools sharp! We can review a subject, practice English, solve a problem, or explore a new topic whenever you're ready.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EVERYDAY_INTERESTING_FACT -> pickVariant(
                interestingFacts,
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EVERYDAY_JOKE -> pickVariant(
                cleanStudentJokes,
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EVERYDAY_ADVICE -> pickVariant(
                studyAndLifeAdvice,
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.EVERYDAY_CAN_YOU_HELP -> pickVariant(
                listOf(
                    "Absolutely$nameSuffix! Tell me what you need help with—a school lesson, a math equation, an English question, exam revision, or something you're curious about.",
                    "Yes, I'd be glad to! Go ahead and share your question or topic, and we'll work through it clearly.",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.FAREWELL -> pickVariant(
                listOf(
                    "Goodbye$nameSuffix! Have a wonderful day, and keep learning! 👋",
                    "See you later$nameSuffix! Great job today—come back anytime you want to study or chat.",
                    "Take care$nameSuffix! Wishing you focus, rest, and success. Goodbye! 👋",
                ),
                variantSeed,
                previousResponseHint,
            )

            ConversationSubIntent.NONE -> "I'm Basirah, your offline assistant in Smart Student. How can I help you today?"
        }
    }

    private fun pickVariant(
        options: List<String>,
        seed: Int,
        previousResponseHint: String?,
    ): String {
        if (options.isEmpty()) return ""
        val idx = ((seed % options.size) + options.size) % options.size
        val chosen = options[idx]
        if (previousResponseHint != null && chosen == previousResponseHint && options.size > 1) {
            return options[(idx + 1) % options.size]
        }
        return chosen
    }

    private val interestingFacts = listOf(
        "**Interesting Fact — Ethiopian Coffee & Botany:**\nEthiopia is the birthplace of *Coffea arabica*. Wild coffee forests in Kaffa and southwestern Ethiopia still hold greater genetic diversity than almost all commercial coffee farms around the world combined!",
        "**Interesting Fact — Light Speed & Space:**\nLight travels at nearly **300,000 kilometers per second**, which means sunlight takes about **8 minutes and 20 seconds** to reach Earth—so when you look at the Sun's light, you're seeing it as it left over 8 minutes ago!",
        "**Interesting Fact — Your Brain's Energy:**\nEven though the human brain makes up only about **2% of your body weight**, it uses roughly **20% of your body's daily oxygen and glucose energy**—especially when you're actively learning new concepts!",
        "**Interesting Fact — Honey Never Spoils:**\nArchaeologists have found 3,000-year-old jars of honey in ancient tombs that were still safe to eat. Its low moisture, natural acidity, and hydrogen peroxide traces keep bacteria from growing.",
        "**Interesting Fact — Water on Earth:**\nAbout 71% of Earth's surface is covered by water, yet **less than 1%** is easily accessible liquid freshwater in rivers, lakes, and shallow groundwater—making water conservation vital everywhere.",
        "**Interesting Fact — Bananas Are Slightly Radioactive (Safely!):**\nBananas naturally contain potassium-40, a tiny harmless isotope. Physicists even jokingly use a \"Banana Equivalent Dose\" when explaining background radiation in simple terms!",
        "**Interesting Fact — Lalibela & Rock-Hewn Architecture:**\nThe 11 medieval monolithic churches of Lalibela—such as **Bete Giyorgis**—were carved top-down from single blocks of solid volcanic tuff rock during the Zagwe Dynasty!",
    )

    private val cleanStudentJokes = listOf(
        "Why didn't the sun go to university? ☀️\nBecause it already had **millions of degrees**! 😄",
        "Why was the math book looking so sad? 📘\nBecause it had **too many problems**—until we started solving them step by step!",
        "Never trust an atom when it tells a story... ⚛️\nWhy? Because **atoms make up everything**!",
        "Why are plants so great at staying calm during exams? 🌱\nBecause they know how to **photosynthesize under pressure**—just give them a little light and water!",
        "Parallel lines have so much in common... 📐\nIt's a shame they'll **never meet**!",
    )

    private val studyAndLifeAdvice = listOf(
        "**Basirah's Study Advice — Active Recall Beats Passive Reading:**\nInstead of reading your notes three times in a row, read a section **once**, close the book, and try explaining or writing what you remember in your own words. Checking what you missed locks memories into long-term recall much faster!",
        "**Basirah's Study Advice — The 25/5 Focus Rhythm:**\nStudy with zero distractions for **25 minutes**, then take a **5-minute break** to stand up, stretch, and hydrate. Three focused 25-minute blocks beat three hours of distracted scrolling every single time.",
        "**Basirah's Exam Tip — Learn From Mistakes Immediately:**\nWhen you miss a practice question, don't just glance at the right letter. Write down *why* the right answer works and *what tricked you*—that single habit turns weak topics into guaranteed marks.",
        "**Basirah's Advice — Teach It Simply:**\nIf you can't explain a topic simply to a younger student, you haven't fully grasped it yet. Try asking me to quiz you or explain your lesson back in simple sentences!",
    )

    // F. General English Language Knowledge Base (hydrated dynamically from Firestore / offline store)
    @Volatile
    var englishLessons: List<EnglishLessonEntry> = emptyList()
        private set

    fun replaceLessons(newLessons: List<EnglishLessonEntry>) {
        englishLessons = newLessons
    }

    fun findBestEnglishLesson(query: String): Pair<EnglishLessonEntry, Double>? {
        var best: EnglishLessonEntry? = null
        var bestScore = 0.0
        for (lesson in englishLessons) {
            val fullText = "${lesson.explanation} ${lesson.rules.joinToString(" ")} ${lesson.examples.joinToString(" ")}"
            val score = SemanticMatcher.similarity(query, lesson.title, fullText, lesson.aliases)
            if (score > bestScore) {
                bestScore = score
                best = lesson
            }
        }
        return if (best != null && bestScore >= 20.0) best to bestScore else null
    }
}
