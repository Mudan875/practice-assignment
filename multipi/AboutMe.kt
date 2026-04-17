package za.ac.iie.multipi

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutMe : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_me)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val name = intent.getStringExtra("Name")
        val age = intent.getIntExtra("Age",0)
        val tvResults=findViewById<TextView>(R.id.tvResults)
        val tvBirthday=findViewById<TextView>(R.id.tvBirthday)


        tvResults.text ="Hello , $name! Your age is $age "

        val birthday = 2026 -age

        Log.v("Profile_App", "Birth Year : $birthday")

    }
}