package com.example.matricesapp

object Ejercicio14 {
    fun run(n: Int = 5): String {
        if (n <= 3 || n % 2 == 0) {
            return "N debe ser mayor que 3 e impar"
        }

        val matriz = Array(n) { IntArray(n) }
        var num = 1

        // Llenar columnas de izquierda a derecha
        for (j in n - 1 downTo 0) {
            if ((n - 1 - j) % 2 == 0) {
                // columna se llena de arriba hacia abajo
                for (i in 0 until n) {
                    matriz[i][j] = num++
                }
            } else {
                // columna se llena de abajo hacia arriba
                for (i in n - 1 downTo 0) {
                    matriz[i][j] = num++
                }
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
