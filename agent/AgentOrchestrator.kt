package agent

import data.repo.FinanzasRepo
import domain.*

class AgentOrchestrator(private val repo: FinanzasRepo) {

  suspend fun ciclo(kpis: KPIs, entorno: Entorno): Pair<SimulacionOutput, Frase?> {
    val eventos = AgentPolicies.detectarEventos(kpis)
    val decision = AgentPolicies.decidirAcciones(eventos, kpis, entorno)

    val sim = simularBalance(SimulacionInput(
      acciones = decision.acciones,
      entorno  = entorno,
      kpisBase = kpis
    ))

    val frases = repo.getFrases(decision.contexto)
    val frase = frases.shuffled().firstOrNull()

    repo.appendSimulacion(sim, escenario = "Agente", acciones = decision.acciones)
    return sim to frase
  }
}
