package ml

import domain.*

data class Proyeccion(val anio: Int, val kpis: KPIs, val entorno: Entorno, val estrategia: Escenario)

fun proyectarEvolutivo(base: KPIs, entornoSerie: List<Entorno>, inicioAnio: Int): List<Proyeccion> {
  var actual = base
  val out = mutableListOf<Proyeccion>()
  entornoSerie.forEachIndexed { idx, env ->
    val anio = inicioAnio + idx
    val estrategia = Estrategias.evolutiva(anio)
    val acciones = mutableListOf<String>()
    acciones += "proteger liquidez"
    if (estrategia != Estrategias.Conservadora) acciones += "invertir en A"
    if (estrategia == Estrategias.Agresiva) acciones += "reducir gastos en B"
    val sim = simularBalance(SimulacionInput(acciones, env, actual))
    actual = sim.kpis
    out += Proyeccion(anio, sim.kpis, env, estrategia)
  }
  return out
}
