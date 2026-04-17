package za.ac.iie.multipi

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Number : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_number)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvResult = findViewById<TextView>(R.id.tvResult)


        val bundle: Bundle? = intent.extras
        val number = bundle?.getString("number")
        val numberValue = number!!.toInt()

        var counter = 1 // Controller outside of the loop

        var evenCounter = 0
        var oddCounter = 0

        while (counter <= numberValue) { //Condition

            //Logic

            if (counter % ? 2 == 0) {
                evenCounter++

            }else{
                oddCounter++
            }

            counter++ //Controller inside of the loop
        }

        tvResult.text ="Even numbers count = $evenCounter" + "\nOdd Numbers count = $oddCounter"
    }
}
