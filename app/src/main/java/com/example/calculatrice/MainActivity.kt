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
        val btnPuissance = findViewById<Button>(R.id.btnPuissance)

        btnAddition.setOnClickListener { calculer("addition", etNombre1, etNombre2, tvResultat) }
        btnSoustraction.setOnClickListener { calculer("soustraction", etNombre1, etNombre2, tvResultat) }
        btnMultiplication.setOnClickListener { calculer("multiplication", etNombre1, etNombre2, tvResultat) }
        btnDivision.setOnClickListener { calculer("division", etNombre1, etNombre2, tvResultat) }
        btnPuissance.setOnClickListener { calculer("puissance", etNombre1, etNombre2, tvResultat) }
    }

    private fun calculer(operation: String, etNombre1: EditText, etNombre2: EditText, tvResultat: TextView) {
        val n1 = etNombre1.text.toString().toDoubleOrNull()
        val n2 = etNombre2.text.toString().toDoubleOrNull()

        if (n1 == null || n2 == null) {
            Toast.makeText(this, "Veuillez entrer deux nombres", Toast.LENGTH_SHORT).show()
            return
        }

        val resultat = when (operation) {
            "addition" -> n1 + n2
            "soustraction" -> n1 - n2
            "multiplication" -> n1 * n2
            "division" -> {
                if (n2 == 0.0) {
                    Toast.makeText(this, "Division par zéro impossible", Toast.LENGTH_SHORT).show()
                    return
                } else {
                    n1 / n2
                }
            }
            "puissance" -> Math.pow(n1, n2)
            else -> 0.0
        }

        tvResultat.text = "Résultat : $resultat"
    }
}