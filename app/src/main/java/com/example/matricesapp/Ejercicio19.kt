package com.example.matricesapp

object Ejercicio19 {
    fun run(n: Int): String {
        if (n < 3 || n % 2 == 0) {
            return "N debe ser impar y mayor que 3"
        }

        val matriz = Array(n) { IntArray(n) }
        var x = n / 2
        var y = n / 2
        var num = 1

        matriz[x][y] = num
        var paso = 1

        while (num < n * n) {
            // Derecha
            for (i in 0 until paso) {
                if (num >= n * n) break
                y++
                num++
                matriz[x][y] = num
            }
            // Arriba
            for (i in 0 until paso) {
                if (num >= n * n) break
                x--
                num++
                matriz[x][y] = num
            }
            paso++
            // Izquierda
            for (i in 0 until paso) {
                if (num >= n * n) break
                y--
                num++
                matriz[x][y] = num
            }
            // Abajo
            for (i in 0 until paso) {
                if (num >= n * n) break
                x++
                num++
                matriz[x][y] = num
            }
            paso++
        }

        // Convertir matriz a string
        val sb = StringBuilder()
        for (i in 0 until n) {
            for (j in 0 until n) {
                sb.append(String.format("%3d", matriz[i][j]))
            }
            sb.append("\n")
        }
        return sb.toString()
    }
}
