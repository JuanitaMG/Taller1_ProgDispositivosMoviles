package com.example.matricesapp

object Ejercicio6 {

    // a) Suma de dos matrices
    fun sumarMatrices(a: List<List<Int>>, b: List<List<Int>>): List<List<Int>>? {
        // Validamos que tengan la misma dimensión
        if (a.size != b.size || a[0].size != b[0].size) return null

        val filas = a.size
        val columnas = a[0].size

        val resultado = MutableList(filas) { MutableList(columnas) { 0 } }

        for (i in 0 until filas) {
            for (j in 0 until columnas) {
                resultado[i][j] = a[i][j] + b[i][j]
            }
        }
        return resultado
    }

    //  b) Multiplicación de matrices
    fun multiplicarMatrices(a: List<List<Int>>, b: List<List<Int>>): List<List<Int>>? {
        // Para multiplicar: columnas de A == filas de B
        if (a[0].size != b.size) return null

        val filasA = a.size
        val columnasA = a[0].size
        val columnasB = b[0].size

        val resultado = MutableList(filasA) { MutableList(columnasB) { 0 } }

        for (i in 0 until filasA) {
            for (j in 0 until columnasB) {
                var suma = 0
                for (k in 0 until columnasA) {
                    suma += a[i][k] * b[k][j]
                }
                resultado[i][j] = suma
            }
        }
        return resultado
    }
}
