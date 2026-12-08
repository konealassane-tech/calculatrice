package com.example.calculatrice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var txtNombre1: EditText
    private lateinit var txtNombre2: EditText
    private lateinit var txtResultat: TextView
    private lateinit var btnAddition: Button
    private lateinit var btnSoustraction: Button
    private lateinit var btnMultiplication: Button
    private lateinit var btnDivision: Button
    private lateinit var btnPuissance: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtNombre1 = findViewById(R.id.txtNombre1)
        txtNombre2 = findViewById(R.id.txtNombre2)
        txtResultat = findViewById(R.id.txtResultat)
        btnAddition = findViewById(R.id.btnAddition)
        btnSoustraction = findViewById(R.id.btnSoustraction)
        btnMultiplication = findViewById(R.id.btnMultiplication)
        btnDivision = findViewById(R.id.btnDivision)
        btnPuissance = findViewById(R.id.btnPuissance)

        btnAddition.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${a + b}"
        }

        btnSoustraction.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${a - b}"
        }

        btnMultiplication.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${a * b}"
        }

        // QUESTION 3 : BOGUE VOLONTAIRE - DIVISION PAR ZERO NON GEREE
        btnDivision.setOnClickListener {
            val (a, b) = getNombres()
            // BOGUE VOLONTAIRE : pas de verification si b == 0
            val resultat = a / b
            txtResultat.text = "Résultat : $resultat"
        }

        btnPuissance.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${puissance(a, b)}"
        }
    }

    private fun getNombres(): Pair<Double, Double> {
        val s1 = txtNombre1.text.toString()
        val s2 = txtNombre2.text.toString()
        if (s1.isEmpty() || s2.isEmpty()) {
            txtResultat.text = "Veuillez entrer les deux nombres"
            return Pair(0.0, 0.0)
        }
        return Pair(s1.toDouble(), s2.toDouble())
    }

    // QUESTION 2 : FONCTION PUISSANCE
    fun puissance(a: Double, b: Double): Double {
        return Math.pow(a, b)
    }
}