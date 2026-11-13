package com.example.aplicacionlista

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aplicacionlista.datos.RepositorioSingleton
import com.example.aplicacionlista.modelo.Categoria
import com.example.aplicacionlista.modelo.Personaje

// Formulario para AÑADIR un campeon nuevo o EDITAR uno que ya existe.
// - Si llega PersonajeActivity.NUMERO_PERS en el Intent -> editar ese campeon.
// - Si no llega nada -> crear uno nuevo.
class EditarActivity : AppCompatActivity() {

    val lista = RepositorioSingleton.instance.listaPersonajes
    var idPersonaje = -1   // -1 significa "nuevo"

    lateinit var editNombre: EditText
    lateinit var editOcupacion: EditText
    lateinit var editPosicion: EditText
    lateinit var editDescripcion: EditText
    lateinit var spinnerCategoria: Spinner
    lateinit var spinnerDificultad: Spinner
    lateinit var seekOpinion: SeekBar
    lateinit var ratingEditar: RatingBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editNombre = findViewById(R.id.editNombre)
        editOcupacion = findViewById(R.id.editOcupacion)
        editPosicion = findViewById(R.id.editPosicion)
        editDescripcion = findViewById(R.id.editDescripcion)
        spinnerCategoria = findViewById(R.id.spinnerCategoria)
        spinnerDificultad = findViewById(R.id.spinnerDificultad)
        seekOpinion = findViewById(R.id.seekOpinion)
        ratingEditar = findViewById(R.id.ratingEditar)

        // Rellenamos los desplegables
        val nombresRegiones = Categoria.entries.map { it.nombre }
        spinnerCategoria.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombresRegiones)
        val dificultades = listOf("1 - Fácil", "2 - Media", "3 - Difícil")
        spinnerDificultad.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, dificultades)

        // La barra y las estrellas de la opinion van sincronizadas
        seekOpinion.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar?, progreso: Int, delUsuario: Boolean) {
                ratingEditar.rating = progreso.toFloat()
            }
            override fun onStartTrackingTouch(s: SeekBar?) {}
            override fun onStopTrackingTouch(s: SeekBar?) {}
        })
        ratingEditar.setOnRatingBarChangeListener { _, valor, delUsuario ->
            if (delUsuario) seekOpinion.progress = valor.toInt()
        }

        // ¿Venimos a editar uno que ya existe?
        idPersonaje = intent.extras?.getInt(PersonajeActivity.NUMERO_PERS, -1) ?: -1
        if (idPersonaje != -1) {
            findViewById<TextView>(R.id.textTituloEditar).text = "Editar campeón"
            val p = lista.buscar(idPersonaje)
            editNombre.setText(p.nombre)
            editOcupacion.setText(p.ocupacion)
            editPosicion.setText(p.posicion)
            editDescripcion.setText(p.descripcion)
            spinnerCategoria.setSelection(p.categoria.ordinal)
            spinnerDificultad.setSelection(p.dificultad - 1)
            seekOpinion.progress = p.opinion
            ratingEditar.rating = p.opinion.toFloat()
        }

        findViewById<Button>(R.id.botonGuardar).setOnClickListener {
            guardar()
        }
    }

    fun guardar() {
        val nombre = editNombre.text.toString().trim()
        if (nombre.isEmpty()) {
            editNombre.error = "Escribe un nombre"
            return
        }

        val personaje = Personaje(
            nombre,
            editDescripcion.text.toString().trim(),
            seekOpinion.progress,
            editOcupacion.text.toString().trim(),
            editPosicion.text.toString().trim(),
            Categoria.entries[spinnerCategoria.selectedItemPosition],
            spinnerDificultad.selectedItemPosition + 1
        )

        if (idPersonaje == -1) {
            lista.nuevoPersonaje(personaje)            // añadir al final
            Toast.makeText(this, "$nombre añadido", Toast.LENGTH_SHORT).show()
        } else {
            lista.actualizar(idPersonaje, personaje)   // sustituir el que habia
            Toast.makeText(this, "$nombre guardado", Toast.LENGTH_SHORT).show()
        }
        finish()   // cierra el formulario y vuelve a la pantalla anterior
    }
}
