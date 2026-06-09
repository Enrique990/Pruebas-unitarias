package ni.edu.uam.pruebasunitarias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ni.edu.uam.pruebasunitarias.ui.theme.PruebasUnitariasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PruebasUnitariasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculadoraApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculadoraApp(modifier: Modifier = Modifier) {
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    val calculadora = Calculadora()

    Column(modifier = modifier.padding(16.dp)) {
        TextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Num 1") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Num 2") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                val n1 = num1.toIntOrNull() ?: 0
                val n2 = num2.toIntOrNull() ?: 0
                result = calculadora.sumar(n1, n2).toString()
            }) {
                Text("Sumar")
            }
            Button(onClick = {
                val n1 = num1.toIntOrNull() ?: 0
                val n2 = num2.toIntOrNull() ?: 0
                result = calculadora.restar(n1, n2).toString()
            }) {
                Text("Restar")
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                val n1 = num1.toIntOrNull() ?: 0
                val n2 = num2.toIntOrNull() ?: 0
                result = calculadora.multiplicar(n1, n2).toString()
            }) {
                Text("Multiplicar")
            }
            Button(onClick = {
                val n1 = num1.toIntOrNull() ?: 0
                val n2 = num2.toIntOrNull() ?: 0
                result = calculadora.dividir(n1, n2).toString()
            }) {
                Text("Dividir")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Resultado: $result")
    }
}

@Preview(showBackground = true)
@Composable
fun CalculadoraAppPreview() {
    PruebasUnitariasTheme {
        CalculadoraApp()
    }
}
