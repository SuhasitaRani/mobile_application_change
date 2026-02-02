package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.widget.TextView
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val page = findViewById<LinearLayout>(R.id.main)
        val textView= findViewById<TextView>(R.id.text)
        val csize=findViewById<Button>(R.id.changefont)
        val changec : Button = findViewById<Button>(R.id.changecolor)
        val changebg : Button = findViewById<Button>(R.id.changebg)
        var size = 10f
        csize.setOnClickListener{
            textView.textSize = size
            size+=10f
            textView.setTextColor(Color.BLACK)
        }
        changec.setOnClickListener {
            textView.setTextColor(Color.RED)

        }
        changebg.setOnClickListener {
            page.setBackgroundColor(Color.GREEN)
        }

    }
}