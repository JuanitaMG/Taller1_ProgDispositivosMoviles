package com.example.matricesapp

object Ejercicio7 {

    fun run(): String {
        // Matriz inicial
        val matriz: MutableList<MutableList<Int>> = mutableListOf(
            mutableListOf(1, 2, 3, 4),
            mutableListOf(5, 6, 7, 8),
            mutableListOf(9, 10, 11, 12),
            mutableListOf(13, 14, 15, 16)
        )

        val sb = StringBuilder()
        sb.append("Matriz inicial:\n")
        matriz.forEach { fila -> sb.append(fila.joinToString(" ")).append("\n") }

        // --- a) Eliminar fila x ---
        val filaX = 2 //   eliminar fila 2 (0 = primera fila)
        if (filaX in matriz.indices) {
            matriz.removeAt(filaX)
            sb.append("\nMatriz después de eliminar fila $filaX:\n")
            matriz.forEach { fila -> sb.append(fila.joinToString(" ")).append("\n") }
        } else {
            sb.append("\nFila $filaX no válida\n")
        }

        // --- b) Eliminar columna y ---
        val columnaY = 1 // eliminar columna 1
        if (matriz.isNotEmpty() && columnaY in matriz[0].indices) {
            for (fila in matriz) fila.removeAt(columnaY)
            sb.append("\nMatriz después de eliminar columna $columnaY:\n")
            matriz.forEach { fila -> sb.append(fila.joinToString(" ")).append("\n") }
        } else {
            sb.append("\nColumna $columnaY no válida\n")
        }

        // --- c) Insertar nueva fila en x ---
        val nuevaFila = mutableListOf(100, 200, 300)
        val posFila = 1
        if (matriz.isEmpty() || nuevaFila.size == matriz[0].size) {
            if (posFila in 0..matriz.size) {
                matriz.add(posFila, nuevaFila)
                sb.append("\nMatriz después de insertar nueva fila en posición $posFila:\n")
                matriz.forEach { fila -> sb.append(fila.joinToString(" ")).append("\n") }
            } else {
                sb.append("\nPosición de fila $posFila no válida\n")
            }
        } else {
            sb.append("\nLa nueva fila no tiene la cantidad correcta de columnas\n")
        }

        // --- d) Insertar nueva columna en y ---
        val nuevaColumna = listOf(111, 222, 333, 444)
        val posColumna = 2
        if (nuevaColumna.size == matriz.size && posColumna in 0..matriz[0].size) {
            for (i in matriz.indices) {
                matriz[i].add(posColumna, nuevaColumna[i])
            }
            sb.append("\nMatriz después de insertar nueva columna en posición $posColumna:\n")
            matriz.forEach { fila -> sb.append(fila.joinToString(" ")).append("\n") }
        } else {
            sb.append("\nColumna inválida o tamaño incorrecto\n")
        }

        return sb.toString()
    }
}
