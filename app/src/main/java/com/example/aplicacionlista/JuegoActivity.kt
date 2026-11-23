package com.example.aplicacionlista

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class JuegoActivity : AppCompatActivity() {

    // Marcador: puntos de cada uno
    var puntosJugador = 0
    var puntosMaquina = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_juego)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Cada boton juega con su jugada
        findViewById<ImageButton>(R.id.botonPiedra).setOnClickListener { jugar("Piedra") }
        findViewById<ImageButton>(R.id.botonPapel).setOnClickListener { jugar("Papel") }
        findViewById<ImageButton>(R.id.botonTijera).setOnClickListener { jugar("Tijera") }
    }

    fun jugar(jugador: String) {
        // La maquina elige una al azar
        val maquina = listOf("Piedra", "Papel", "Tijera").random()
        var resultado = ""

        if (jugador == maquina) {
            resultado = "Empate"
        } else if (jugador == "Piedra" && maquina == "Tijera" ||
                   jugador == "Papel" && maquina == "Piedra" ||
                   jugador == "Tijera" && maquina == "Papel") {
            resultado = "Gano yo"
            puntosJugador++
        } else {
            resultado = "Gana la máquina"
            puntosMaquina++
        }

        // Enseño lo que ha pasado
        findViewById<TextView>(R.id.textJugadas).text = "Yo: $jugador  -  Máquina: $maquina"
        findViewById<TextView>(R.id.textResultado).text = resultado
        findViewById<TextView>(R.id.textMarcador).text = "Yo $puntosJugador - $puntosMaquina Máquina"
    }
}
