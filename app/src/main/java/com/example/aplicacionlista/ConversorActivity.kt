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
import com.example.aplicacionlista.modelo.Divisa

class ConversorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_conversor)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Busco los elementos del layout
        val editCantidad = findViewById<EditText>(R.id.editCantidad)
        val spinnerOrigen = findViewById<Spinner>(R.id.spinnerOrigen)
        val spinnerDestino = findViewById<Spinner>(R.id.spinnerDestino)
        val textResultado = findViewById<TextView>(R.id.textResultado)
        val botonConvertir = findViewById<Button>(R.id.botonConvertir)

        // Meto las monedas en los desplegables
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, Divisa.values())
        spinnerOrigen.adapter = adaptador
        spinnerDestino.adapter = adaptador

        // Al pulsar Convertir
        botonConvertir.setOnClickListener {
            val cantidad = editCantidad.text.toString().toDoubleOrNull()

            if (cantidad == null) {
                Toast.makeText(this, "Escribe una cantidad", Toast.LENGTH_SHORT).show()
            } else {
                val origen = spinnerOrigen.selectedItem as Divisa
                val destino = spinnerDestino.selectedItem as Divisa

                val resultado = cantidad * origen.valorEnEuros / destino.valorEnEuros

                textResultado.text = "$resultado ${destino.simbolo}"
            }
        }
    }
}