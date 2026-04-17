package za.ac.iie.funquiz

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Quiz : AppCompatActivity() {

    val facts = arrayOf(
        "An octopus has three hearts.",
        "This Great wall of china is visible from space.",
        "Bananas are berries"
    )

    val answers = arrayOf( true, false , true)

    val explanations = arrayOf(
        "True Two pump blood to the gills , one to the body.",
        "False! It is not visible to the naked eye from space ",
        "True! Botanically bananas qualify as berries ",
    )
    var currentIndex = 0
    var score = 0

    lateinit var tvQuestion : TextView
    lateinit var tvfeedback : TextView
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvQuestion = findViewById(R.id.tvQuestion)
        tvfeedback = findViewById(R.id.tvfeedback)


        val btnTrue = findViewById<Button>(R.id.btnTrue)
        val btnFalse = findViewById<Button>(R.id.btnFlase)
        val btnNext = findViewById<Button>(R.id.btnNext)

        showQuestion()

        btnTrue.setOnClickListener {
            checkAnswer(true)
        }
        btnFalse.setOnClickListener {
            checkAnswer(false)
        }
        btnNext.setOnClickListener {
            currentIndex++
            if (currentIndex < facts.size) {
                showQuestion()
                tvfeedback.txet = ""
            } else {
                goToResult()
            }
        }
    }
        fun showQuestion() {
            tvQuestion.text = facts[currentIndex]
        }
        fun checkAnswer(userAnswer : Boolean) {
            if (userAnswer == answers[currentIndex]) {
                tvfeedback.text = "Correct!"
                score++
            } else {
                tvfeedback.text = "Wrong"

            }
        }
        fun goToResult() {

            var reviewText =""
            var counter = 0
            // while loop
            while( counter < facts.count()) {
                reviewText += "Q${counter +1} : $ {facts[counter]} \n"
                reviewText += "${explanations[counter]}\n\n"
                counter++

            }

            val intent = Intent(this , Results::class.java)
            intent.putExtra("score ", score)
            intent.putExtra("total ", facts.size)
            intent.putExtra("review", reviewText)
            startActivity(intent)

        }

    }



