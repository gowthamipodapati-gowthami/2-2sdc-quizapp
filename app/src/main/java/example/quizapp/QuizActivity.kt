package example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    data class Question(
        val question: String,
        val options: List<String>,
        val answer: Int
    )

    private lateinit var questionText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var nextButton: Button

    private var currentQuestionIndex = 0
    private var score = 0

    // New Set of Questions: Science and Nature
    private val questions = listOf(
        Question(
            "Which is the largest planet in our solar system?",
            listOf("Earth", "Mars", "Jupiter", "Saturn"),
            2
        ),
        Question(
            "What is the chemical symbol for Gold?",
            listOf("Gd", "Au", "Ag", "Fe"),
            1
        ),
        Question(
            "Which gas do plants absorb from the atmosphere?",
            listOf("Oxygen", "Nitrogen", "Hydrogen", "Carbon Dioxide"),
            3
        ),
        Question(
            "What is the hardest natural substance on Earth?",
            listOf("Gold", "Iron", "Diamond", "Quartz"),
            2
        ),
        Question(
            "How many bones are there in an adult human body?",
            listOf("186", "206", "216", "256"),
            1
        ),
        Question(
            "Which planet is known as the 'Morning Star'?",
            listOf("Venus", "Mars", "Mercury", "Jupiter"),
            0
        ),
        Question(
            "What is the boiling point of water at sea level?",
            listOf("90°C", "120°C", "100°C", "80°C"),
            2
        ),
        Question(
            "Which organ is responsible for pumping blood?",
            listOf("Lungs", "Brain", "Liver", "Heart"),
            3
        ),
        Question(
            "What is the closest star to Earth?",
            listOf("Proxima Centauri", "Sirius", "The Sun", "Betelgeuse"),
            2
        ),
        Question(
            "Which element has the atomic number 1?",
            listOf("Helium", "Oxygen", "Hydrogen", "Carbon"),
            2
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        // Initialize Views
        questionText = findViewById(R.id.questionText)
        radioGroup = findViewById(R.id.radioGroup)
        nextButton = findViewById(R.id.nextButton)

        // Load the first question
        showQuestion()

        nextButton.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId

            if (selectedId != -1) {
                val radioButton = findViewById<RadioButton>(selectedId)
                val answerIndex = radioGroup.indexOfChild(radioButton)

                // Check if the answer is correct
                if (answerIndex == questions[currentQuestionIndex].answer) {
                    score++
                }

                currentQuestionIndex++

                if (currentQuestionIndex < questions.size) {
                    showQuestion()
                } else {
                    // Navigate to Result Activity
                    val intent = Intent(this, ResultActivity::class.java)
                    intent.putExtra("SCORE", score)
                    intent.putExtra("TOTAL", questions.size)
                    startActivity(intent)
                    finish()
                }
            } else {
                // Alert user to select an option
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showQuestion() {
        val question = questions[currentQuestionIndex]

        // Update Question Text
        questionText.text = "Question ${currentQuestionIndex + 1}/${questions.size}\n\n${question.question}"

        // Clear previous options and add new ones
        radioGroup.removeAllViews()
        for (option in question.options) {
            val radioButton = RadioButton(this)
            radioButton.text = option
            radioButton.setPadding(16, 16, 16, 16) // Optional styling
            radioGroup.addView(radioButton)
        }
    }
}