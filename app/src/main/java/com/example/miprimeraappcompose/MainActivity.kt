package com.example.miprimeraappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyApp()
                }
            }
        }
    }
}

@Composable
fun MyApp() {
    // Estado del contador usando remember y mutableStateOf
    var count by remember { mutableStateOf(0) }

    // Layout principal con Column
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título principal
        Text(
            text = "Mi primera App con Compose",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Mostrar el contador
        Text(
            text = "Has presionado $count veces",
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Fila con los dos botones
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Botón Sumar
            Button(
                onClick = { count++ }
            ) {
                Text("Sumar")
            }

            // Botón Reiniciar
            Button(
                onClick = { count = 0 }
            ) {
                Text("Reiniciar")
            }
        }
    }
}

// Preview para visualizar sin ejecutar
@Preview(showBackground = true)
@Composable
fun PreviewMyApp() {
    MaterialTheme {
        MyApp()
    }
}