package com.example.aplicacionlista.modelo

import com.example.aplicacionlista.R

// Cada categoria (region) guarda su imagen de res/drawable
enum class Categoria(val nombre: String, val imagen: Int) {
    DEMACIA("Demacia", R.drawable.region_demacia),
    JONIA("Jonia", R.drawable.region_jonia),
    ZAUN("Zaun", R.drawable.region_zaun),
    ISLAS_DE_LA_SOMBRA("Islas de la Sombra", R.drawable.region_islas_sombra),
    CIUDAD_DE_BANDLE("Ciudad de Bandle", R.drawable.region_bandle)
}
