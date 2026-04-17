package za.ac.iie.multipi

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AssignmentPractice : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_assignment_practice)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val etName=findViewById<EditText>(R.id.etName)
        val etAge = findViewById<EditText>(R.id.etAge)
         val btnShow=findViewById<Button>(R.id.btnShow)

        btnShow.setOnClickListener {
            val name =etName.text.toString()
            val age = etAge.text.toString().toInt()

            val intent = Intent(this,AboutMe::class.java)
            intent.putExtra("Name", name)
            intent.putExtra("Age", age)

            startActivity(intent)

        }

    }
}