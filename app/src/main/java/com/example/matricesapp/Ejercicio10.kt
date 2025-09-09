package com.example.matricesapp

object Ejercicio10 {
    fun run(): String {
        // Simulación de matriz: M estudiantes x 6 materias
        val notas = listOf(
            listOf(3.5, 4.0, 2.8, 5.0, 3.0, 4.5),
            listOf(2.0, 3.5, 4.0, 2.5, 3.8, 4.2),
            listOf(4.5, 4.8, 5.0, 4.2, 3.9, 4.0),
            listOf(3.0, 2.5, 3.5, 3.8, 4.0, 2.8)
        )

        val M = notas.size
        val materias = notas[0].size

        // a) Promedio de cada estudiante
        val promediosEstudiantes = notas.map { fila ->
            fila.average()
        }

        // b) Estudiantes que aprobaron cada materia (>= 3.0)
        val aprobadosPorMateria = IntArray(materias) { j ->
            notas.count { it[j] >= 3.0 }
        }

        // c) Estudiantes que reprobaron cada materia (< 3.0)
        val reprobadosPorMateria = IntArray(materias) { j ->
            notas.count { it[j] < 3.0 }
        }

        // d) Promedio de cada materia
        val promediosMaterias = List(materias) { j ->
            notas.map { it[j] }.average()
        }

        // ---- Formatear resultados ----
        val sb = StringBuilder()
        sb.append("Matriz de notas (M x 6):\n")
        notas.forEach { fila ->
            sb.append(fila.joinToString("  ") { String.format("%.1f", it) }).append("\n")
        }

        sb.append("\nPromedio de cada estudiante:\n")
        promediosEstudiantes.forEachIndexed { i, prom ->
            sb.append("Estudiante ${i + 1}: ${String.format("%.2f", prom)}\n")
        }

        sb.append("\nEstudiantes que aprobaron cada materia:\n")
        aprobadosPorMateria.forEachIndexed { j, cant ->
            sb.append("Materia ${j + 1}: $cant\n")
        }

        sb.append("\nEstudiantes que reprobaron cada materia:\n")
        reprobadosPorMateria.forEachIndexed { j, cant ->
            sb.append("Materia ${j + 1}: $cant\n")
        }

        sb.append("\nPromedio de cada materia:\n")
        promediosMaterias.forEachIndexed { j, prom ->
            sb.append("Materia ${j + 1}: ${String.format("%.2f", prom)}\n")
        }

        return sb.toString()
    }
}
