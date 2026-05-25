package com.example.androidlab1

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var wagaInput: EditText
    private lateinit var wzrostInput: EditText
    private lateinit var obliczButton: Button
    private lateinit var wynikTextView: TextView
    private lateinit var progressBar3: ProgressBar
    private lateinit var progressBar4: ProgressBar
    private lateinit var greenImage: ImageView
    private lateinit var orangeImage: ImageView
    private lateinit var redImage: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        wagaInput = findViewById(R.id.waga)
        wzrostInput = findViewById(R.id.wzrost)
        obliczButton = findViewById(R.id.oblicz)
        wynikTextView = findViewById(R.id.wynik)
        progressBar3 = findViewById(R.id.progressBar3)
        progressBar4 = findViewById(R.id.progressBar4)
        greenImage = findViewById(R.id.green)
        orangeImage = findViewById(R.id.orange)
        redImage = findViewById(R.id.red)

        obliczButton.setOnClickListener {
            obliczBMI()
        }
    }

    private fun obliczBMI() {
        val wagaStr = wagaInput.text.toString()
        val wzrostStr = wzrostInput.text.toString()

        if (wagaStr.isEmpty() || wzrostStr.isEmpty()) {
            wynikTextView.text = "Wprowadź wagę i wzrost!"
            return
        }

        val waga = wagaStr.toFloatOrNull()
        val wzrostCm = wzrostStr.toFloatOrNull()

        if (waga == null || wzrostCm == null || waga <= 0 || wzrostCm <= 0) {
            wynikTextView.text = "Nieprawidłowe dane!"
            return
        }

        // Obliczenie BMI
        val wzrostM = wzrostCm / 100
        val bmi = waga / (wzrostM * wzrostM)
        val bmiRounded = String.format("%.2f", bmi).toFloat()

        greenImage.visibility = View.GONE
        orangeImage.visibility = View.GONE
        redImage.visibility = View.GONE

        progressBar3.visibility = View.VISIBLE
        progressBar4.visibility = View.VISIBLE

        wynikTextView.text = "Obliczanie..."


        Handler(Looper.getMainLooper()).postDelayed({

            progressBar3.visibility = View.GONE
            progressBar4.visibility = View.GONE


            val obrazekDoPokazania = when {
                bmiRounded < 18.5 -> orangeImage  // Niedowaga - pomarańczowy
                bmiRounded < 25 -> greenImage     // Prawidłowa waga - zielony
                else -> redImage                  // Nadwaga - czerwony
            }

            obrazekDoPokazania.visibility = View.VISIBLE


            val kategoria = when {
                bmiRounded < 18.5 -> "Niedowaga"
                bmiRounded < 25 -> "Prawidłowa waga"
                else -> "Nadwaga"
            }

            wynikTextView.text = "BMI: $bmiRounded ($kategoria)"

        }, 5000)
    }
}