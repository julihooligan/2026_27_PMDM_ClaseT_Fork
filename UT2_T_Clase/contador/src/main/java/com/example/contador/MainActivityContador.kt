package com.example.contador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contador.ui.theme.ProyectoClaseTTheme

class MainActivityContador : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaContador()
        }
    }
}

@Composable
fun Contador(name: String, modifier: Modifier = Modifier) {
    var contador by rememberSaveable {mutableIntStateOf(0)}
    val colorNumero = if (contador < 0) MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.onBackground
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Contador de Julián", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(32.dp))
        Text(
            "$contador",
            style = MaterialTheme.typography.displayLarge,
            color = colorNumero
        )
        Spacer(Modifier.height(32.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
            Button({contador++},
                modifier = Modifier.weight(1F)
            ){
                Text("Sumar")
            }

            Button({contador--},
                modifier = Modifier.weight(1F)
            ){
                Text("Restar")
            }
        }

        OutlinedButton(
            modifier = Modifier.width(160.dp),
            onClick = {contador = 0}
        ) {
            Text("Reiniciar")
        }
    }
}

@Preview(showBackground = true,
            showSystemUi = true)
@Composable
fun ContadorPreview() {
    ProyectoClaseTTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Contador(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun PantallaContador() {
    ProyectoClaseTTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Contador(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}