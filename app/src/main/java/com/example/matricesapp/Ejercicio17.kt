package com.example.matricesapp

object Ejercicio17 {
    fun run(n: Int = 5): String {
        if (n <= 3 || n % 2 == 0) {
            return "N debe ser mayor que 3 e impar"
        }

        val matriz = Array(n) { IntArray(n) }

        // Primera y última fila en 1
        for (j in 0 until n) {
            matriz[0][j] = 1
            matriz[n - 1][j] = 1
        }

        // Primera columna y última columna en 1
        for (i in 0 until n) {
            matriz[i][0] = 1
            matriz[i][n - 1] = 1
        }

        // Colocar el centro en 1
        val centro = n / 2
        matriz[centro][centro] = 1

        val builder = StringBuilder("Ejercicio 17 - Matriz patrón\n")
        for (i in 0 until n) {
            builder.append(matriz[i].joinToString(" ")).append("\n")
        }
        return builder.toString()
    }
}
