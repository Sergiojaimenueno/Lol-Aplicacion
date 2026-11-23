package com.example.aplicacionlista

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacionlista.datos.RepositorioSingleton

class MainActivity : AppCompatActivity() {

    val lista = RepositorioSingleton.instance.listaPersonajes

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Boton 1: abre la lista de campeones
        findViewById<Button>(R.id.botonLista).setOnClickListener {
            startActivity(Intent(this, ListaActivity::class.java))
        }

        // Boton 2: pide un numero y abre ese campeon
        findViewById<Button>(R.id.botonPersonaje).setOnClickListener {
            dialogoElegir()
        }
        //Boton 3: la calculadora
        findViewById<Button>(R.id.botonCalculadora).setOnClickListener {
            startActivity(Intent(this, CalculadoraActivity::class.java))
        }
        //Boton 4: el conversor
        findViewById<Button>(R.id.botonConversor).setOnClickListener {
            startActivity(Intent(this, ConversorActivity::class.java))
        }
    }

    fun dialogoElegir() {
        val entrada = EditText(this)
        entrada.inputType = InputType.TYPE_CLASS_NUMBER
        AlertDialog.Builder(this)
            .setTitle("Ir a personaje")
            .setMessage("Introduce un número del 0 al ${lista.longitud() - 1}")
            .setView(entrada)
            .setPositiveButton("Buscar") { _, _ ->
                val num = entrada.text.toString().toIntOrNull()
                if (num == null || num < 0 || num >= lista.longitud()) {
                    Toast.makeText(this, "Número no válido", Toast.LENGTH_SHORT).show()
                } else {
                    val intent = Intent(this, PersonajeActivity::class.java)
                    intent.putExtra(PersonajeActivity.NUMERO_PERS, num)
                    startActivity(intent)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
