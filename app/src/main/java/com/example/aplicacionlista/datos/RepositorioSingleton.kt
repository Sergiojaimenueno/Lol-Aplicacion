package com.example.aplicacionlista.datos

class RepositorioSingleton private constructor() {
    val listaPersonajes: RepositorioPersonajes = ListaPersonajes()

    init {
        listaPersonajes.poblar()
    }

    companion object {
        val instance: RepositorioSingleton by lazy { RepositorioSingleton() }
    }
}
