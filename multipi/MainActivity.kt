package za.ac.iie.multipi

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Decleration

        val etNumber= findViewById<EditText>(R.id.etnumber)
        val btnGo =findViewById<Button>(R.id.btnGo)
        val tvError =findViewById<TextView>(R.id.tvError)

        btnGo.setOnClickListener {
            if(etNumber.text.toString().isEmpty())
                tvError.text = "Please provide a numeric value"
            val screen = Intent(packageContext= this, cls= MultiplicationTable::class.java
            ) startActivity(intent=screen)


            startActivity(intent=screen)

        }
    }
}