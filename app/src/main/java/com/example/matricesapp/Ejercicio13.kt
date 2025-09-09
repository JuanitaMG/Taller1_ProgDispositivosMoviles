package com.example.matricesapp

object Ejercicio13 {
    fun run(n: Int = 5): String {
        // Validar que N sea impar y mayor que 3
        if (n <= 3 || n % 2 == 0) {
            return "N debe ser mayor que 3 e impar"
        }

        val matriz = Array(n) { IntArray(n) }

        // Construir matriz
        for (i in 0 until n) {
            for (j in 0 until n) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    matriz[i][j] = 1
                } else {
                    matriz[i][j] = 0
                }
            }
        }

        // Convertir la matriz a string para mostrar
        val builder = StringBuilder()
        matriz.forEach { fila ->
            builder.append(fila.joinToString(" ")).append("\n")
        }

        return builder.toString()
    }
}
