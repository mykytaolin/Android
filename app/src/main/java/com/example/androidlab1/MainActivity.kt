package com.example.androidlab1

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val pwr_color = ContextCompat.getColor(this, R.color.pwr)
        val button = findViewById<Button>(R.id.button)
        val text_change = findViewById<TextView>(R.id.textView2)
        val visible_img = findViewById<ImageView>(R.id.android)

        button.setOnClickListener {
            ViewCompat.setBackgroundTintList(button, ColorStateList.valueOf(pwr_color))
            text_change.text = "Witam na laboratorium z programowania aplikacji mobilnych - Android"
            visible_img.visibility = View.VISIBLE

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}