package com.copilot.finanzas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.copilot.finanzas.ui.theme.ThemeFinanzas // Esto fallará si la carpeta "ui/theme" no existe

/**
 * Actividad Principal de la Aplicación.
 * Usamos Jetpack Compose para construir la interfaz de usuario.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Define el contenido principal usando Compose
        setContent {
            // Usa el tema que definimos en los archivos XML (Theme.Finanzas)
            ThemeFinanzas {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting("Finanzas AI")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "¡Hola $name! Compilación exitosa.",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ThemeFinanzas {
        Greeting("Android")
    }
}