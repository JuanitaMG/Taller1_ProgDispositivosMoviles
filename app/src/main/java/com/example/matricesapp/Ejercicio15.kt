package com.example.matricesapp

object Ejercicio15 {
    fun run(n: Int = 5): String {
        if (n <= 3 || n % 2 == 0) {
            return "N debe ser mayor que 3 e impar"
        }

        val matriz = Array(n) { IntArray(n) }
        var num = 1

        // Recorremos diagonales
        for (suma in 0 until 2 * n - 1) {
            var i = if (suma < n) suma else n - 1
            var j = if (suma < n) 0 else suma - (n - 1)

            while (i >= 0 && j < n) {
                matriz[i][j] = num++
                i--
                j++
            }
        }

        // Convertir la matriz a String
        val builder = StringBuilder()
        for (i in 0 until n) {
            builder.append(matriz[i].joinToString(" ")).append("\n")
        }

        return builder.toString()
    }
}
