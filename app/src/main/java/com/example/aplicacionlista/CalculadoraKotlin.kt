package com.example.aplicacionlista

import android.util.Log

class CalculadoraKotlin {

    // Se pueden leer desde fuera, pero solo la clase puede cambiarlos
    var num1: String = ""
        private set
    var num2: String = ""
        private set

    // Operación elegida: '+', '-', '*' o '/' (' ' = ninguna todavía)
    private var operacion = ' '

    // Añade una cifra al número que se está escribiendo
    fun meterNumero(num: Int) {
        num2 += num
    }

    // Añade la coma decimal (solo una por número)
    fun meterComa() {
        if (num2.contains(".")) return
        num2 = if (num2.isEmpty()) "0." else "$num2."
    }

    // Guarda el primer número y la operación, y deja num2 listo para el segundo
    fun operacion(op: Char) {
        if (num2.isEmpty()) {
            // Si aún no hay segundo número, solo cambia la operación (ej: pulsas + y luego -)
            if (num1.isNotEmpty()) operacion = op
            return
        }
        // Si ya había una operación pendiente, la resuelve primero (5 + 3 - ... -> 8 - ...)
        if (num1.isNotEmpty() && operacion != ' ') igual()
        operacion = op
        num1 = num2
        num2 = ""
    }

    // Borra todo (botón C)
    fun limpiar() {
        num1 = ""
        num2 = ""
        operacion = ' '
    }

    // Texto que se enseña en pantalla
    fun pantalla(): String {
        return when {
            num2.isNotEmpty() -> num2
            num1.isNotEmpty() -> "$num1 $operacion"
            else -> "0"
        }
    }

    // Calcula el resultado y lo deja en num2
    fun igual() {
        // Si falta algún número, no hace nada (antes la app se cerraba)
        if (num1.isEmpty() || num2.isEmpty()) return

        // Si algo no es un numero (ej: solo "-"), reinicia en vez de cerrarse
        val n1 = num1.toDoubleOrNull()
        val n2 = num2.toDoubleOrNull()
        if (n1 == null || n2 == null) { limpiar(); return }
        // Dividir entre 0: reinicia la calculadora
        if (operacion == '/' && n2 == 0.0) { limpiar(); return }
        Log.d("CLASE CALC", "num1: $n1, num2: $n2")

        val resultado = when (operacion) {
            '+' -> n1 + n2
            '-' -> n1 - n2
            '*' -> n1 * n2
            '/' -> n1 / n2
            else -> return   // no se eligió operación
        }

        Log.d("CLASE CALC", "resultado: $resultado")
        num2 = formatear(resultado)
        num1 = ""
        operacion = ' '
    }

    fun borrarUltimo(){
        num2 = num2.dropLast(1)
    }

    // Quita el ".0" si el resultado es entero: 5.0 -> "5", 2.5 -> "2.5"
    private fun formatear(numero: Double): String {
        return if (numero % 1.0 == 0.0) {
            numero.toLong().toString()
        } else {
            numero.toString()
        }
    }
}
