package com.example.aplicacionlista

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacionlista.vista.AdaptadorLista

class ListaActivity : AppCompatActivity() {

    lateinit var adaptador: AdaptadorLista

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        setSupportActionBar(findViewById(R.id.barraLista))
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recycler = findViewById<RecyclerView>(R.id.recyclerLista)
        recycler.layoutManager = LinearLayoutManager(this)
        adaptador = AdaptadorLista(this)
        recycler.adapter = adaptador


    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_lista, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.accionAnadir -> {
                startActivity(
                    Intent(
                        this,
                        EditarActivity::class.java
                    )
                )   // ← lo que hace "Añadir"
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }


    // Se ejecuta cada vez que vuelves a esta pantalla (por ejemplo, despues de guardar).
    // Avisa al adaptador de que la lista ha cambiado para que repinte las tarjetas.
    override fun onResume() {
        super.onResume()
        adaptador.notifyDataSetChanged()
    }
}
