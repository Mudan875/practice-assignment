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

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val btnDisplay = findViewById<Button>(R.id.btnDisplay)


        btnDisplay.setOnClickListener {
            if (!etNumber.text.toString().isEmpty()) {

                var screen = Intent(this, Number::class.java)

                screen.putExtra("number", etNumber.text.toString())
                startActivity(screen)
            }
        }
    }
}