package agent

import domain.*

object AgentPolicies {

  fun detectarEventos(k: KPIs): List<EventoAI> {
    val eventos = mutableListOf<EventoAI>()
    if (k.liquidez <= 0) eventos += EventoAI.RiesgoLiquidez(k.liquidez)
    val gastosPct = if (k.ingresos > 0) (k.gastos / k.ingresos) * 100.0 else 0.0
    if (gastosPct > 85.0) eventos += EventoAI.ExcesoGastos(gastosPct)
    if (k.ahorroPct >= k.metaAhorro) eventos += EventoAI.MetaAhorroAlcanzada(k.ahorroPct)
    return eventos
  }

  fun decidirAcciones(eventos: List<EventoAI>, k: KPIs, entorno: Entorno): DecisiónAI {
    val acciones = mutableListOf<String>()
    var contexto = "disciplina"
    var msg = "Ajuste recomendado para balancear liquidez y ahorro."

    if (eventos.any { it is EventoAI.RiesgoLiquidez }) {
      acciones += "proteger liquidez"
      acciones += "reducir gastos en B"
      contexto = "disciplina"
      msg = "Liquidez en riesgo: recorta B y evita nuevas deudas."
    }
    if (eventos.any { it is EventoAI.ExcesoGastos }) {
      acciones += "reducir gastos en B"
      contexto = "disciplina"
      msg = "Gastos altos: aplica recortes tácticos y renegocia proveedores."
    }
    if (eventos.any { it is EventoAI.MetaAhorroAlcanzada }) {
      acciones += "invertir en A"
      contexto = "éxito"
      msg = "Meta alcanzada: abre espacio controlado para invertir en A."
    }
    if (acciones.isEmpty()) {
      acciones += "proteger liquidez"
      contexto = "resiliencia"
      msg = "Mantén el ritmo: protege la liquidez y mejora 1–2% el ahorro."
    }
    return DecisiónAI(acciones.distinct(), contexto, msg)
  }
}
