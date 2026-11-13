package com.example.aplicacionlista.modelo


data class Personaje(
    val nombre: String,
    val descripcion: String,
    val opinion: Int,
    val ocupacion: String,
    val posicion: String,
    val categoria: Categoria,
    val dificultad: Int     // de 1 (fácil) a 3 (difícil)
)
