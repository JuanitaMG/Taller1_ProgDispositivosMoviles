package com.example.matricesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.matricesapp.ui.theme.MatricesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MatricesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        MatrixScreen()    // Ejercicio 1
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen2()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen3()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen4()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen5()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen6()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen7()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen8()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen9()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen10()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen11()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen12()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen13()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen14()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen15()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen16()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen17()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen18()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen19()
                        Spacer(modifier = Modifier.height(32.dp))
                        MatrixScreen20()
                    }
                }
            }
        }
    }
}

// ---------------- COMPOSABLES ----------------

@Composable fun MatrixScreen(modifier: Modifier = Modifier) { val resultado = Ejercicio1.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Ejercicio 1: Matriz 3x3", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Resultado:\n${resultado}", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen2(modifier: Modifier = Modifier) { val resultado = Ejercicio2.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 2: Diagonales y Triangulares", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen3(modifier: Modifier = Modifier) { val resultado = Ejercicio3.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 3: Transpuesta de Matriz", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen4(modifier: Modifier = Modifier) { val resultado = Ejercicio4.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 4: Matriz N x M y Promedios", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen5(modifier: Modifier = Modifier) { val resultado = Ejercicio5.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 5: Matriz Rala", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen6(modifier: Modifier = Modifier) {
    val matrizA = listOf(listOf(1, 2, 3), listOf(4, 5, 6))
    val matrizB = listOf(listOf(7, 8, 9), listOf(10, 11, 12))
    val matrizC = listOf(listOf(1, 2), listOf(3, 4), listOf(5, 6))
    val suma = Ejercicio6.sumarMatrices(matrizA, matrizB)
    val multiplicacion = Ejercicio6.multiplicarMatrices(matrizA, matrizC)

    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 6: Suma y Multiplicación de Matrices", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Matriz A:"); matrizA.forEach { fila -> Text(fila.joinToString(" ")) }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Matriz B:"); matrizB.forEach { fila -> Text(fila.joinToString(" ")) }
        Spacer(modifier = Modifier.height(8.dp))
        if (suma != null) { Text("Resultado A + B:"); suma.forEach { fila -> Text(fila.joinToString(" ")) } }
        else Text("No se pueden sumar: dimensiones distintas")
        Spacer(modifier = Modifier.height(16.dp))
        Text("Matriz C:"); matrizC.forEach { fila -> Text(fila.joinToString(" ")) }
        Spacer(modifier = Modifier.height(8.dp))
        if (multiplicacion != null) { Text("Resultado A x C:"); multiplicacion.forEach { fila -> Text(fila.joinToString(" ")) } }
        else Text("No se pueden multiplicar: dimensiones incompatibles")
    }
}

@Composable fun MatrixScreen7(modifier: Modifier = Modifier) { val resultado = Ejercicio7.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 7: Eliminar e Insertar Filas y Columnas", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen8(modifier: Modifier = Modifier) { val resultado = Ejercicio8.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 8: Reemplazo Negativos y Positivos", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen9(modifier: Modifier = Modifier) { val resultado = Ejercicio9.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 9: Ventas por Sucursal y Mes", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen10(modifier: Modifier = Modifier) { val resultado = Ejercicio10.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 10: Notas de Estudiantes y Materias", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen11(modifier: Modifier = Modifier) { val resultado = Ejercicio11.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 11: Nómina de Empleados", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen12(modifier: Modifier = Modifier) { val resultado = Ejercicio12.run()
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 12: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen13(modifier: Modifier = Modifier) { val resultado = Ejercicio13.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 13: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen14(modifier: Modifier = Modifier) { val resultado = Ejercicio14.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 14: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen15(modifier: Modifier = Modifier) { val resultado = Ejercicio15.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 15: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen16(modifier: Modifier = Modifier) { val resultado = Ejercicio16.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 16: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen17(modifier: Modifier = Modifier) { val resultado = Ejercicio17.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 17: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen18(modifier: Modifier = Modifier) { val resultado = Ejercicio18.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 18: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3).", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable fun MatrixScreen19(modifier: Modifier = Modifier) { val resultado = Ejercicio19.run(5)
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
        Text("Ejercicio 19: Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3)", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}


@Composable
fun MatrixScreen20(modifier: Modifier = Modifier) {
    val resultado = Ejercicio20.run(5)
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Text("Ejercicio 20:Generar la siguiente matriz de orden N x N (sólo para valores impares de N\n" +
                "y mayores que 3).", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado, style = MaterialTheme.typography.bodyLarge)
    }
}
// ---------------- PREVIEW ----------------

@Preview(showBackground = true)
@Composable
fun MatrixScreenPreview() {
    MatricesAppTheme {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            MatrixScreen()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen2()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen3()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen4()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen5()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen6()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen7()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen8()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen9()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen10()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen11()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen12()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen13()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen14()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen15()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen16()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen17()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen18()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen19()
            Spacer(modifier = Modifier.height(32.dp))
            MatrixScreen20()
        }
    }
}
