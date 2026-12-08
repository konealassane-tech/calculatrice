package com.example.calculatrice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Récupération des vues avec findViewById (Consigne 3)
        txtNombre1 = findViewById(R.id.txtNombre1)
        txtNombre2 = findViewById(R.id.txtNombre2)
        txtResultat = findViewById(R.id.txtResultat)
        btnAddition = findViewById(R.id.btnAddition)
        btnSoustraction = findViewById(R.id.btnSoustraction)
        btnMultiplication = findViewById(R.id.btnMultiplication)
        btnDivision = findViewById(R.id.btnDivision)

        // 2. Bouton Addition
        btnAddition.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${a + b}"
        }

        // 3. Bouton Soustraction
        btnSoustraction.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${a - b}"
        }

        // 4. Bouton Multiplication
        btnMultiplication.setOnClickListener {
            val (a, b) = getNombres()
            txtResultat.text = "Résultat : ${a * b}"
        }

        // 5. Bouton Division + Toast si division par zéro (Consigne 6)
        btnDivision.setOnClickListener {
            val (a, b) = getNombres()
            if (b != 0.0) {
                txtResultat.text = "Résultat : ${a / b}"
            } else {
                Toast.makeText(this, "Erreur : division par zéro", Toast.LENGTH_SHORT).show()
                txtResultat.text = "Erreur : division par zéro"
            }
        }
    }

    // Fonction pour récupérer les valeurs saisies (Consigne 4 et 5)
    private fun getNombres(): Pair<Double, Double> {
        val s1 = txtNombre1.text.toString()
        val s2 = txtNombre2.text.toString()
        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer les deux nombres", Toast.LENGTH_SHORT).show()
            return Pair(0.0, 0.0)
        }
        return Pair(s1.toDouble(), s2.toDouble())
    }
}