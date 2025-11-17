package agent

import domain.*

sealed class EventoAI {
  data class RiesgoLiquidez(val liquidez: Double): EventoAI()
  data class ExcesoGastos(val gastosPct: Double): EventoAI()
  data class MetaAhorroAlcanzada(val ahorroPct: Double): EventoAI()
}

data class DecisiónAI(
  val acciones: List<String>,
  val contextoFrase: String, // "disciplina", "ahorro", "resiliencia", "éxito"
  val mensaje: String        // texto breve explicativo
)
