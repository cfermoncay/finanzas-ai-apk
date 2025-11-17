package com.copilot.finanzas.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import domain.*
import ml.proyectarEvolutivo

@Composable
fun DashboardScreen(kpis: KPIs?, entorno: Entorno?, frase: Frase?, sim: SimulacionOutput?) {
  Column(Modifier.padding(16.dp)) {
    Text("Panel maestro con agente AI", style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(8.dp))

    kpis?.let {
      Text("Estado: ${estadoEmoji(it.estadoGlobal)} | Ahorro ${it.ahorroPct}% (Meta ${it.metaAhorro}%)")
      Text("Ingresos ${formatMoney(it.ingresos)} | Gastos ${formatMoney(it.gastos)}")
      Text("Liquidez ${formatMoney(it.liquidez)} | Deuda ${formatMoney(it.deuda)}")
    }

    Spacer(Modifier.height(12.dp))
    entorno?.let {
      Text("Entorno: Inflación ${it.inflacion}% | Tasa ${it.tasaInteres}% | USD/COP ${it.usdCop}")
      Text("PIBCol ${it.pibCol}% | PIBMund ${it.pibMund}% | Petróleo ${it.petroleoUsd} USD")
    }

    Spacer(Modifier.height(12.dp))
    frase?.let {
      ElevatedCard { Column(Modifier.padding(12.dp)) {
        Text("Motivación")
        Text("“${it.texto}” — ${it.autor}")
      }}
    }

    Spacer(Modifier.height(12.dp))
    sim?.let {
      ElevatedCard { Column(Modifier.padding(12.dp)) {
        Text("Propuesta del agente")
        Text("Estado: ${estadoEmoji(it.estadoGlobal)} | Ahorro% ${it.kpis.ahorroPct} | Meta ${it.metaAjustada}%")
        Text("Comentario: ${it.comentarioAI}")
      }}
    }

    Spacer(Modifier.height(16.dp))
    if (kpis != null && entorno != null) {
      val serieEntorno = List(5) { idx -> entorno.copy(
        inflacion = entorno.inflacion - (0.3 * idx),
        tasaInteres = entorno.tasaInteres - (0.2 * idx),
        usdCop = entorno.usdCop + (50 * (if (idx%2==0) 1 else -1))
      ) }
      val proy = proyectarEvolutivo(kpis, serieEntorno, 2026)
      ElevatedCard { Column(Modifier.padding(12.dp)) {
        Text("Proyección evolutiva (5 años)")
        proy.forEach {
          Text("${it.anio}: ${estadoEmoji(it.kpis.estadoGlobal)} ahorro ${it.kpis.ahorroPct}% | estrategia ${it.estrategia.nombre}")
        }
      }}
    }
  }
}

fun estadoEmoji(e: Estado) = when(e) {
  Estado.VERDE -> "🟢"
  Estado.AMARILLO -> "🟡"
  Estado.ROJO -> "🔴"
}
fun formatMoney(v: Double) = "$" + "%,.0f".format(v)
