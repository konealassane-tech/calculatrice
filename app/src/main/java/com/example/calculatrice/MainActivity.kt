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
        val tvResultat = findViewById<TextView>(R.id.tvResultat)

        val btnAddition = findViewById<Button>(R.id.btnAddition)
        val btnSoustraction = findViewById<Button>(R.id.btnSoustraction)
        val btnMultiplication = findViewById<Button>(R.id.btnMultiplication)
        val btnDivision = findViewById<Button>(R.id.btnDivision)

        btnAddition.setOnClickListener { calculer("+", etNombre1, etNombre2, tvResultat) }
        btnSoustraction.setOnClickListener { calculer("-", etNombre1, etNombre2, tvResultat) }
        btnMultiplication.setOnClickListener { calculer("*", etNombre1, etNombre2, tvResultat) }
        btnDivision.setOnClickListener { calculer("/", etNombre1, etNombre2, tvResultat) }
    }

    private fun calculer(operation: String, etNombre1: EditText, etNombre2: EditText, tvResultat: TextView) {
        val str1 = etNombre1.text.toString()
        val str2 = etNombre2.text.toString()

        if (str1.isEmpty() || str2.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer les deux nombres", Toast.LENGTH_SHORT).show()
            return
        }

        val n1 = str1.toDouble()
        val n2 = str2.toDouble()

        val resultat = when (operation) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> {
                if (n2 == 0.0) {
                    Toast.makeText(this, "Division par zéro impossible", Toast.LENGTH_SHORT).show()
                    return
                } else {
                    n1 / n2
                }
            }
            else -> 0.0
        }

        tvResultat.text = "Résultat : $resultat"
    }
}