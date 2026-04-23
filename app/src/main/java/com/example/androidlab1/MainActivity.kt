package com.example.androidlab1

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val licznik = findViewById<TextView>(R.id.licznik)
        val incr = findViewById<Button>(R.id.incr)
        var count = 0

        val mnozenie = findViewById<Button>(R.id.mnozenie)
        val pierwsza_liczba = findViewById<TextInputEditText>(R.id.firstnum)
        val druga_liczba = findViewById<TextInputEditText>(R.id.secondnum)
        val wynik = findViewById<TextView>(R.id.wynik)
        var obliczenia = 0



        incr.setOnClickListener{
            count += 1
            licznik.text = "Licznik wciśnień przycisku: $count"
        }

        mnozenie.setOnClickListener{

            var pierwsza_liczba_string = pierwsza_liczba.text.toString()
            var pierwsza_liczba_int = pierwsza_liczba_string.toIntOrNull()

            var druga_liczba_string = druga_liczba.text.toString()
            var druga_liczba_int = druga_liczba_string.toIntOrNull()
            wynik.text = if(pierwsza_liczba_int != null && druga_liczba_int != null){
                (pierwsza_liczba_int * druga_liczba_int).toString()
            }
            else{
                "Wpisz poprawne liczby"
            }
        }



        }
    }