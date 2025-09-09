package com.example.matricesapp

object Ejercicio16 {
    fun run(n: Int = 5): String {
        if (n <= 3 || n % 2 == 0) {
            return "N debe ser mayor que 3 e impar"
        }

        val matriz = Array(n) { IntArray(n) }
        var num = 1

        // Recorremos diagonales
        for (diag in 0 until n) {
            var i = 0
            var j = diag
            while (i < n && j < n) {
                matriz[i][j] = num++
                i++
                j++
            }
        }

        // Convertir a string
        val builder = StringBuilder()
        for (i in 0 until n) {
            builder.append(matriz[i].joinToString(" ") { it.toString().padStart(2, ' ') })
            builder.append("\n")
        }

        return builder.toString()
    }
}
