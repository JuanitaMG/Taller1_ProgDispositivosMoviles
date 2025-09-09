package com.example.matricesapp

object Ejercicio8 {

    fun run(): String {
        val matriz = mutableListOf(
            mutableListOf(-1, 2, -3),
            mutableListOf(4, -5, 6),
            mutableListOf(-7, 8, 9)
        )

        val sb = StringBuilder()
        sb.append("Matriz Original:\n")
        matriz.forEach { fila ->
            sb.append(fila.joinToString(" ")).append("\n")
        }

        // Reemplazar valores en la misma matriz (sin auxiliar)
        for (i in matriz.indices) {
            for (j in matriz[i].indices) {
                matriz[i][j] = if (matriz[i][j] < 0) 0 else 9
            }
        }

        sb.append("\nMatriz Transformada:\n")
        matriz.forEach { fila ->
            sb.append(fila.joinToString(" ")).append("\n")
        }

        return sb.toString()
    }
}
