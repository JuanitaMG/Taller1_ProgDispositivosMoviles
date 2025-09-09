package com.example.matricesapp

object Ejercicio2 {

    fun run(): String {
        val matriz = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9)
        )
        val n = matriz.size

        // Diagonal principal
        val diagonalPrincipal = mutableListOf<Int>()
        for (i in 0 until n) {
            diagonalPrincipal.add(matriz[i][i])
        }

        // Diagonal secundaria
        val diagonalSecundaria = mutableListOf<Int>()
        for (i in 0 until n) {
            diagonalSecundaria.add(matriz[i][n - i - 1])
        }

        // Triangular superior
        val triangularSuperior = mutableListOf<Int>()
        for (i in 0 until n) {
            for (j in i until n) {
                triangularSuperior.add(matriz[i][j])
            }
        }

        // Triangular inferior
        val triangularInferior = mutableListOf<Int>()
        for (i in 0 until n) {
            for (j in 0..i) {
                triangularInferior.add(matriz[i][j])
            }
        }

        return """
            Matriz:
            ${matriz.joinToString("\n") { it.joinToString(" ") }}
            
            Diagonal Principal: $diagonalPrincipal
            Diagonal Secundaria: $diagonalSecundaria
            Triangular Superior: $triangularSuperior
            Triangular Inferior: $triangularInferior
        """.trimIndent()
    }
}
