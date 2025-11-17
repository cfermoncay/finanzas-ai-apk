package com.copilot.finanzas.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.copilot.finanzas.FinanzasApp
import data.repo.FinanzasRepo
import domain.*
import agent.AgentOrchestrator
import kotlinx.coroutines.launch

class MainActivity: ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    val repo = (application as FinanzasApp).repo
    setContent {
      MaterialTheme {
        val scope = rememberCoroutineScope()
        var kpis by remember { mutableStateOf<KPIs?>(null) }
        var entorno by remember { mutableStateOf<Entorno?>(null) }
        var frase by remember { mutableStateOf<Frase?>(null) }
        var sim by remember { mutableStateOf<SimulacionOutput?>(null) }

        LaunchedEffect(Unit) {
          scope.launch {
            val movs = repo.movimientosLocales()
            val base = calcularKPIs(movs)
            val env = repo.getEntornoActual()
            kpis = base
            entorno = env

            val agent = AgentOrchestrator(repo)
            val (simOut, fraseOut) = agent.ciclo(base, env)
            sim = simOut
            frase = fraseOut
          }
        }
        DashboardScreen(kpis, entorno, frase, sim)
      }
    }
  }
}
