package com.example.aplicacionlista

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LucesActivity : AppCompatActivity() {

    // true = encendida, false = apagada. Una por casilla (0 a 8)
    val luces = mutableListOf(false, false, false, false, false, false, false, false, false)
    // los ids de las casillas, en el mismo orden
    val ids = listOf(R.id.b0, R.id.b1, R.id.b2, R.id.b3, R.id.b4, R.id.b5, R.id.b6, R.id.b7, R.id.b8)
    // las casillas que cambia cada boton (las mismas que en los setOnClickListener)
    val vecinas = listOf(
        listOf(0, 1, 3), listOf(0, 1, 2, 4), listOf(1, 2, 5),
        listOf(0, 3, 4, 6), listOf(1, 3, 4, 5, 7), listOf(2, 4, 5, 8),
        listOf(3, 6, 7), listOf(4, 6, 7, 8), listOf(5, 7, 8)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_luces)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Cada boton dice que casillas cambia. Las de él mismo y las de al lado
        // Las casillas van:  0 1 2 / 3 4 5 / 6 7 8
        findViewById<Button>(R.id.b0).setOnClickListener { pulsar(listOf(0, 1, 3)) }
        findViewById<Button>(R.id.b1).setOnClickListener { pulsar(listOf(0, 1, 2, 4)) }
        findViewById<Button>(R.id.b2).setOnClickListener { pulsar(listOf(1, 2, 5)) }
        findViewById<Button>(R.id.b3).setOnClickListener { pulsar(listOf(0, 3, 4, 6)) }
        findViewById<Button>(R.id.b4).setOnClickListener { pulsar(listOf(1, 3, 4, 5, 7)) }
        findViewById<Button>(R.id.b5).setOnClickListener { pulsar(listOf(2, 4, 5, 8)) }
        findViewById<Button>(R.id.b6).setOnClickListener { pulsar(listOf(3, 6, 7)) }
        findViewById<Button>(R.id.b7).setOnClickListener { pulsar(listOf(4, 6, 7, 8)) }
        findViewById<Button>(R.id.b8).setOnClickListener { pulsar(listOf(5, 7, 8)) }

        findViewById<Button>(R.id.bReiniciar).setOnClickListener { nuevaPartida() }

        nuevaPartida()
    }

    fun pulsar(casillas: List<Int>) {
        for (c in casillas) {
            luces[c] = !luces[c]   // le da la vuelta true pasa a false y al reves
        }
        pintar()
        if (!luces.contains(true)) {
            findViewById<TextView>(R.id.textEstado).text = "Has ganado!"
        }
    }

    fun nuevaPartida() {
        // empieza todo apagado
        for (i in 0..8) {
            luces[i] = false
        }
        // y hace 3 pulsaciones al azar, asi se puede resolver en 3 toques
        while (!luces.contains(true)) {
            for (vez in 1..3) {
                val casilla = (0..8).random()
                for (c in vecinas[casilla]) {
                    luces[c] = !luces[c]
                }
            }
        }
        findViewById<TextView>(R.id.textEstado).text = "Apaga todas las luces"
        pintar()
    }

    fun pintar() {
        for (i in 0..8) {
            if (luces[i]) {
                findViewById<Button>(ids[i]).setBackgroundColor(Color.YELLOW)
            } else {
                findViewById<Button>(ids[i]).setBackgroundColor(Color.DKGRAY)
            }
        }
    }
}
