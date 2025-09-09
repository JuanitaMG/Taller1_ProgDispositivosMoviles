package com.example.matricesapp

object Ejercicio4 {

    fun run(): String {
        // Definimos una matriz
        val N = 3
        val M = 4
        val matriz = arrayOf(
            intArrayOf(1, 2, 3, 4),
            intArrayOf(5, 6, 7, 8),
            intArrayOf(9, 10, 11, 12)
        )

        val builder = StringBuilder()

        // a) Verificar si la matriz es cuadrada
        val esCuadrada = if (N == M) "Sí es cuadrada" else "No es cuadrada"
        builder.append("a) $esCuadrada\n\n")

        // b) Promedio general
        var sumaTotal = 0
        var cantidad = 0
        for (fila in matriz) {
            for (elemento in fila) {
                sumaTotal += elemento
                cantidad++
            }
        }
        val promedioGeneral = sumaTotal.toDouble() / cantidad
        builder.append("b) Promedio general = $promedioGeneral\n\n")

        // c) Promedio por fila
        builder.append("c) Promedio por fila:\n")
        for (i in matriz.indices) {
            val sumaFila = matriz[i].sum()
            val promedioFila = sumaFila.toDouble() / M
            builder.append("   Fila ${i + 1} -> $promedioFila\n")
        }
        builder.append("\n")

        // d) Promedio por columna
        builder.append("d) Promedio por columna:\n")
        for (j in 0 until M) {
            var sumaCol = 0
            for (i in 0 until N) {
                sumaCol += matriz[i][j]
            }
            val promedioCol = sumaCol.toDouble() / N
            builder.append("   Columna ${j + 1} -> $promedioCol\n")
        }

        return builder.toString()
    }
}
