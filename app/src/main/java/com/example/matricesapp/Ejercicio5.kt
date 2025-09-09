package com.example.matricesapp

object Ejercicio5 {
    fun run(): String {

        val matriz = arrayOf(
            intArrayOf(1, 0, 0),
            intArrayOf(0, 1, 0),
            intArrayOf(0, 0, 1)
        )

        val n = matriz.size
        val m = matriz[0].size

        // Verificamos condición de "rala"
        var esRala = true

        // Validar filas
        for (i in 0 until n) {
            val unosEnFila = matriz[i].count { it == 1 }
            val cerosEnFila = matriz[i].count { it == 0 }
            if (unosEnFila != 1 || cerosEnFila != m - 1) {
                esRala = false
                break
            }
        }

        // Validar columnas (si todavía es posible)
        if (esRala) {
            for (j in 0 until m) {
                var unosEnCol = 0
                var cerosEnCol = 0
                for (i in 0 until n) {
                    if (matriz[i][j] == 1) unosEnCol++
                    if (matriz[i][j] == 0) cerosEnCol++
                }
                if (unosEnCol != 1 || cerosEnCol != n - 1) {
                    esRala = false
                    break
                }
            }
        }

        // Construimos salida
        val sb = StringBuilder()
        sb.append("Matriz:\n")
        for (fila in matriz) {
            sb.append(fila.joinToString(" ")).append("\n")
        }

        sb.append("\n¿Es rala?: ${if (esRala) "Sí, la matríz es rala" else "La matríz no es rala"}")

        return sb.toString()
    }
}
