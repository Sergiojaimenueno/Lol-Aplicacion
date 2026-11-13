package com.example.aplicacionlista

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacionlista.datos.RepositorioSingleton

class PersonajeActivity : AppCompatActivity() {

    companion object {
        val NUMERO_PERS = "numero personaje"
    }

    var idPersonaje = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_personaje)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        idPersonaje = intent.extras?.getInt(NUMERO_PERS) ?: 0

        setSupportActionBar(findViewById(R.id.barraPersonaje))
    }

    // onResume se ejecuta al abrir la pantalla y tambien al volver del formulario,
    // asi se ven los cambios que acabas de guardar.
    override fun onResume() {
        super.onResume()
        rellenar()
    }

    fun rellenar() {
        val lista = RepositorioSingleton.instance.listaPersonajes
//        val listaJ = RepositorioSingletonJ.getInstance().getRepo()
        val personaje = lista.buscar(idPersonaje)
        supportActionBar?.title = personaje.nombre

        findViewById<TextView>(R.id.textNombre).text = personaje.nombre
        val icono = findViewById<ImageView>(R.id.iconoGrande)
        val draw = AppCompatResources.getDrawable(this, personaje.categoria.imagen)
        icono.setImageDrawable(draw)
        val textoOcupacion = findViewById<TextView>(R.id.textOcupacion)
        val textoDescripcion = findViewById<TextView>(R.id.textDescripcion)
        textoOcupacion.text = personaje.ocupacion
        textoDescripcion.text = personaje.descripcion
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        ratingBar.rating = personaje.opinion.toFloat()
    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_personaje, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.accionEditar -> {
                val intent = Intent(this, EditarActivity::class.java)
                intent.putExtra(NUMERO_PERS, idPersonaje)
                startActivity(intent)
                true
            }
            R.id.accionEliminar -> {
                confirmarBorrado()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    fun confirmarBorrado() {
        val lista = RepositorioSingleton.instance.listaPersonajes
        val nombre = lista.buscar(idPersonaje).nombre
        AlertDialog.Builder(this)
            .setTitle("Eliminar")
            .setMessage("¿Seguro que quieres eliminar a $nombre?")
            .setPositiveButton("Eliminar") { _, _ ->
                lista.borrar(idPersonaje)
                Toast.makeText(this, "$nombre eliminado", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
