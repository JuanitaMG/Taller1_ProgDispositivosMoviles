package com.example.matricesapp

object Ejercicio18 {

    fun run(n: Int): String {
        if (n % 2 == 0 || n <= 3) return "N debe ser impar y mayor que 3"

        val matriz = Array(n) { IntArray(n) { 0 } }
        var num = 1

        // Recorremos la triangular inferior incluyendo diagonal
        for (j in n - 1 downTo 0) {
            for (i in n - 1 downTo j) {
                matriz[i][j] = num++
            }
        }

        return matriz.joinToString("\n") { fila ->
            fila.joinToString(" ") { it.toString().padStart(2, ' ') }
        }
    }
}
