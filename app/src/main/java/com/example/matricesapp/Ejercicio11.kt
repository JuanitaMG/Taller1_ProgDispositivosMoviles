package com.example.matricesapp

object Ejercicio11 {

    data class Empleado(
        val codigo: Int,
        val horasNormales: Int,
        val horasExtra: Int
    )

    private const val PAGO_NORMAL = 2350
    private const val PAGO_EXTRA = 3500

    fun run(): String {
        // Datos de ejemplo (puedes cambiarlos o pedir entrada al usuario)
        val empleados = listOf(
            Empleado(1, 40, 10),
            Empleado(2, 35, 5),
            Empleado(3, 45, 12)
        )

        val sb = StringBuilder()
        sb.append("Informe de Empleados:\n\n")

        for (empleado in empleados) {
            val pagoNormales = empleado.horasNormales * PAGO_NORMAL
            val pagoExtras = empleado.horasExtra * PAGO_EXTRA
            val total = pagoNormales + pagoExtras

            sb.append("Código: ${empleado.codigo}\n")
            sb.append("Horas Normales: ${empleado.horasNormales} -> \$${pagoNormales}\n")
            sb.append("Horas Extra: ${empleado.horasExtra} -> \$${pagoExtras}\n")
            sb.append("Total: \$${total}\n")
            sb.append("---------------\n")
        }

        return sb.toString()
    }
}
