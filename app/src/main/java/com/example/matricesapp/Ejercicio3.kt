package com.example.matricesapp

object Ejercicio3 {

    fun run(): String {
        // Creamos la matriz 3x3
        val matriz = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9)
        )

        // Suma de la diagonal principal
        var sumaDiagonal = 0
        for (i in matriz.indices) {
            sumaDiagonal += matriz[i][i]
        }

        return """
            Matriz 3x3:
            ${matriz.joinToString("\n") { it.joinToString(" ") }}
            
            La suma de la diagonal principal es: $sumaDiagonal
        """.trimIndent()
    }
}
