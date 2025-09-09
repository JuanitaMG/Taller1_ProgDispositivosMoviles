package com.example.matricesapp

object Ejercicio9 {

    fun run(): String {
        // Matriz N x 12 de ventas (N sucursales, 12 meses)
        val ventas = listOf(
            listOf(1200, 1300, 1100, 1500, 1600, 1700, 1400, 1350, 1450, 1500, 1550, 1600),
            listOf(1000, 950, 1200, 1250, 1300, 1100, 1400, 1450, 1500, 1550, 1600, 1650),
            listOf(2000, 2100, 1900, 2200, 2300, 2400, 2500, 2450, 2550, 2600, 2650, 2700)
        )

        val n = ventas.size
        val meses = 12

        // a) Total de ventas de la compañía
        val totalCompania = ventas.flatten().sum()

        // b) Total de ventas por sucursal
        val totalesSucursales = ventas.map { it.sum() }

        // c) Sucursal que más vendió
        val maxSucursal = totalesSucursales.maxOrNull()
        val sucursalGanadora = totalesSucursales.indexOf(maxSucursal) + 1

        // d) Mes que menos vendió la compañía
        val totalPorMes = (0 until meses).map { j -> ventas.sumOf { it[j] } }
        val minMes = totalPorMes.minOrNull()
        val mesMenor = totalPorMes.indexOf(minMes) + 1

        // 🔹 Construcción del resultado
        val builder = StringBuilder()
        builder.appendLine("Matriz de ventas (sucursales x meses):")
        ventas.forEachIndexed { i, fila ->
            builder.appendLine("Sucursal ${i + 1}: ${fila.joinToString(" ")}")
        }
        builder.appendLine()
        builder.appendLine("a) Total de ventas de la compañía: $totalCompania")
        builder.appendLine("b) Total de ventas por sucursal:")
        totalesSucursales.forEachIndexed { i, total ->
            builder.appendLine("   Sucursal ${i + 1}: $total")
        }
        builder.appendLine("c) La sucursal que más vendió fue la $sucursalGanadora con $maxSucursal")
        builder.appendLine("d) El mes que menos vendió la compañía fue el mes $mesMenor con $minMes")

        return builder.toString()
    }
}
