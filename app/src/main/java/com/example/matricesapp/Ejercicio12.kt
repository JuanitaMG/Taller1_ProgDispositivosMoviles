package com.example.matricesapp

object Ejercicio12 {

    fun generarMatriz(N: Int): Array<IntArray> {
        require(N % 2 == 1 && N > 3) { "N debe ser impar y mayor que 3" }

        val matriz = Array(N) { IntArray(N) { 4 } }

        // Primera fila y última fila
        for (j in 1 until N - 1) {
            matriz[0][j] = 1
            matriz[N - 1][j] = 1
        }

        return matriz
    }

    fun run(N: Int = 5): String {
        val matriz = generarMatriz(N)
        val sb = StringBuilder()
        sb.append("Matriz generada (N=$N):\n\n")

        for (fila in matriz) {
            sb.append(fila.joinToString(" ")).append("\n")
        }

        return sb.toString()
    }
}
