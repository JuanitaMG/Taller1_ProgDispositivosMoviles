package com.example.matricesapp

object Ejercicio1 {

    // Función para ejecutar el ejercicio y devolver el resultado como texto
    fun run(): String {
        // Crear una matriz 3x3
        val matriz = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9)
        )

        // Construir un string con la matriz
        val sb = StringBuilder("Matriz:\n")
        for (fila in matriz) {
            sb.append(fila.joinToString(" ")).append("\n")
        }

        // Calcular suma de todos los elementos
        var suma = 0
        for (fila in matriz) {
            for (elemento in fila) {
                suma += elemento
            }
        }

        sb.append("\nLa suma de los elementos es: $suma")

        // Devolver el resultado
        return sb.toString()
    }
}
