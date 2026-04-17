package za.ac.iie.funquiz

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Results : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_results)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
    val score = intent.getIntExtra("score", 0)
    val total = intent.getIntExtra("total", 0)
    val review = intent.getStringExtra("review")

    // Views
    val tvScore = findViewById<TextView>(R.id.tvScore)
    val tvRev = findViewById<TextView>(R.id.tvRev)
    val tvMessage = findViewById<TextView>(R.id.tvMessage)
    val btnRev = findViewById<Button>(R.id.btnRev)
    val btnRestart = findViewById<Button>(R.id.btnRestart)

    // Display score
    tvScore.text = "You scored $score out of $total"

    // Personalised feedback
    if (score == 3) {
        tvMessage.text = "Amazing! You know your facts!"
    } else if (score == 2) {
        tvMessage.text = "Not bad! Almost there."
    } else {
        tvMessage.text = "Keep learning! Try again."
    }

    // Hide review initially
    tvRev.visibility = View.GONE

    // Review button (toggle show/hide)
    btnRev.setOnClickListener {
        if (tvRev.visibility == View.GONE) {
            tvRev.text = review
            tvRev.visibility = View.VISIBLE
        } else {
            tvRev.visibility = View.GONE
        }
    }

    // Play Again button
    btnRestart.setOnClickListener {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
}
}