package com.example.aplicacionlista.modelo

enum class Divisa(val nombre: String, val simbolo: String, val valorEnEuros: Double) {
    EURO("Euro", "€", 1.0),
    DOLAR("Dólar", "$", 0.93),
    LIBRA("Libra", "£", 1.17),
    YEN("Yen", "¥", 0.0062);

    // Lo que se ve en el desplegable
    override fun toString() = nombre
}