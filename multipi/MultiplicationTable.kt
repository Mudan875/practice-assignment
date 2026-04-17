package za.ac.iie.multipi

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MultiplicationTable : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_multiplication_table)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack =findViewById<Button>(R.id.btnBack)

        val bundle = Bundle? = intent.extras
        val number : String? = bundle?,getString(key="number")

        val num = number?.toInt() //112

        var output = "We received $num"
        output += "We are printing the multiplication of $num"

       output += "/n/n"
        var counter =1 // controller outside the while loop

        while (counter <= 12) { //loop with condition
            //logic
            output += "\n$num * $counter = "+ (num?.times(other=counter))
            counter++ //controller insdie the loop
        }

        tvResult.text = "We receive $um"

        btnBack.setOnClickListener {
            val screen = Intent()
            startActivity(intent=screen)


        }
    }
}