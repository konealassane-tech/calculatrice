package com.example.calculatrice

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre1 = findViewById<EditText>(R.id.etNombre1)
        val etNombre2 = findViewById<EditText>(R.id.etNombre2)
        val btnAddition = findViewById<Button>(R.id.btnAddition)
        val btnSoustraction = findViewById<Button>(R.id.btnSoustraction)
        val btnMultiplication = findViewById<Button>(R.id.btnMultiplication)
        val btnDivision = findViewById<Button>(R.id.btnDivision)
        val tvResultat = findViewById<TextView>(R.id.tvResultat)

        fun getNombres(): Pair<Double, Double>? {
            val s1 = etNombre1.text.toString()
            val s2 = etNombre2.text.toString()
            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "Veuillez saisir les deux nombres", Toast.LENGTH_SHORT).show()
                return null
            }
            return Pair(s1.toDouble(), s2.toDouble())
        }

        btnAddition.setOnClickListener {
            val nombres = getNombres() ?: return@setOnClickListener
            val resultat = nombres.first + nombres.second
            tvResultat.text = "Résultat : $resultat"
        }

        btnSoustraction.setOnClickListener {
            val nombres = getNombres() ?: return@setOnClickListener
            val resultat = nombres.first - nombres.second
            tvResultat.text = "Résultat : $resultat"
        }

        btnMultiplication.setOnClickListener {
            val nombres = getNombres() ?: return@setOnClickListener
            val resultat = nombres.first * nombres.second
            tvResultat.text = "Résultat : $resultat"
        }

        btnDivision.setOnClickListener {
            val nombres = getNombres() ?: return@setOnClickListener
            if (nombres.second == 0.0) {
                Toast.makeText(this, "Erreur : Division par zéro impossible !", Toast.LENGTH_LONG).show()
            } else {
                val resultat = nombres.first / nombres.second
                tvResultat.text = "Résultat : $resultat"
            }
        }
    }
}