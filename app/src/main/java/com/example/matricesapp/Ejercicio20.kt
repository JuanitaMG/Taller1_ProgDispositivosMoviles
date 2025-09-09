package com.example.matricesapp

object Ejercicio20 {
    fun run(n: Int): String {
        if (n < 3 || n % 2 == 0) {
            return "El valor de N debe ser impar y mayor que 3"
        }

        val matriz = Array(n) { IntArray(n) }
        var valor = 1
        var filaInicio = 0
        var filaFin = n - 1
        var colInicio = 0
        var colFin = n - 1

        while (filaInicio <= filaFin && colInicio <= colFin) {
            // 👉 izquierda a derecha
            for (c in colInicio..colFin) {
                matriz[filaInicio][c] = valor++
            }
            filaInicio++

            // 👉 arriba hacia abajo
            for (f in filaInicio..filaFin) {
                matriz[f][colFin] = valor++
            }
            colFin--

            // 👉 derecha a izquierda
            if (filaInicio <= filaFin) {
                for (c in colFin downTo colInicio) {
                    matriz[filaFin][c] = valor++
                }
                filaFin--
            }

            // 👉 abajo hacia arriba
            if (colInicio <= colFin) {
                for (f in filaFin downTo filaInicio) {
                    matriz[f][colInicio] = valor++
                }
                colInicio++
            }
        }

        // Convertimos a String bonito
        return matriz.joinToString("\n") { fila ->
            fila.joinToString("\t")
        }
    }
}
