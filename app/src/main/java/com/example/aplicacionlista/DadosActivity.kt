package com.example.aplicacionlista

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DadosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dados)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editNumDados = findViewById<EditText>(R.id.editNumDados)
        val spinnerTipoDados = findViewById<Spinner>(R.id.spinnerTipoDados)
        val botonTirar = findViewById<Button>(R.id.botonTirar)
        val textResultado = findViewById<TextView>(R.id.textResultado)
        val textSuma = findViewById< TextView>(R.id.textSuma)

        val tipos = listOf(4, 6, 8, 10, 12, 20)
        spinnerTipoDados.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tipos)

        botonTirar.setOnClickListener {
            val numDados = editNumDados.text.toString().toIntOrNull()
            if (numDados == null || numDados < 1) {
                Toast.makeText(this, "Escribe cuántos dados", Toast.LENGTH_SHORT).show()
            } else {
                val caras = spinnerTipoDados.selectedItem as Int
                var resultados = ""
                var suma = 0
                for (i in 1..numDados) {
                    val dado = (1..caras).random()
                    resultados = resultados + "$dado  "
                    suma = suma + dado
                }
                textResultado.text = resultados
                textSuma.text = "Suma: $suma"
            }
        }


    }
}
