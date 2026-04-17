package za.ac.iie.gradecalculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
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

        val etMark = findViewById<EditText>(R.id.etMark)
        val btnCheck =findViewById<Button>(R.id.btnCheck)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val swLang = findViewById<Switch>(R.id.swLang)

        btnCheck.setOnClickListener {

            val mark = etMark.text.toString().toInt()

            var grade = ""
            var feedback =""

            // if Statement
            if(mark >= 75) {

                if (mark == 100) {
                    feedback = if (swLang.isChecked)

                        "Perfekte score"
                    else
                        "Perfect Score"
                } else {
                    grade = "Distinction"
                    feedback = if (swLang.isChecked)
                        "Uitstekende werk"
                    else
                        "Outstanding work"
                }
            }else if(mark >= 60) {
                grade = "Merit"
                feedback = if (swLang.isChecked)
                    "Mooi so"
                else
                    "Well done"
            }else if ( mark >=50) {
                grade = "pass"
                feedback = if (swLang.isChecked)
                    "Jy het geslaag"
                else
                    "You made it"
            }else{
                grade = "Fail"
                feedback = if (swLang.isChecked)
                    "Hou aan oefen !"
                else
                    "Keep practicing "


            }
            tvResult.text= "$grade\n$feedback"

        }
    }
}