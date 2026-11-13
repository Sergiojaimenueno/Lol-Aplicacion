package com.example.aplicacionlista.datos

import com.example.aplicacionlista.modelo.Categoria
import com.example.aplicacionlista.modelo.Personaje

interface RepositorioPersonajes {

    //en java no podriamos rellenar el metodo.

    fun poblar() {
        nuevoPersonaje(Personaje("Ahri", "Vastaya zorro de nueve colas que roba esencias", 9, "Maga", "Mid", Categoria.JONIA, 2))
        nuevoPersonaje(Personaje("Garen", "Soldado de élite de Demacia", 7, "Luchador", "Top", Categoria.DEMACIA, 1))
        nuevoPersonaje(Personaje("Jinx", "Criminal impulsiva obsesionada con explosivos", 10, "Tiradora", "ADC", Categoria.ZAUN, 2))
        nuevoPersonaje(Personaje("Thresh", "Carcelero espectral que colecciona almas", 8, "Soporte", "Soporte", Categoria.ISLAS_DE_LA_SOMBRA, 3))
        nuevoPersonaje(Personaje("Lee Sin", "Monje ciego maestro de las artes marciales", 8, "Luchador", "Jungla", Categoria.JONIA, 3))
        nuevoPersonaje(Personaje("Lux", "Maga de luz de una familia noble", 7, "Maga", "Mid", Categoria.DEMACIA, 2))
        nuevoPersonaje(Personaje("Yasuo", "Espadachín exiliado que domina el viento", 6, "Luchador", "Mid", Categoria.JONIA, 3))
        nuevoPersonaje(Personaje("Teemo", "Explorador yordle con dardos venenosos", 2, "Tirador", "Top", Categoria.CIUDAD_DE_BANDLE, 1))
    }


    //lo de : Peronsaje es para que te devuelva un Peronsaje al buscarlo, los demás atributos no
    //devuelven nada.

    fun nuevoPersonaje(p: Personaje)
    fun actualizar (id: Int, p: Personaje)
    fun borrar(id: Int)
    fun buscar(id: Int): Personaje
    fun longitud(): Int
}