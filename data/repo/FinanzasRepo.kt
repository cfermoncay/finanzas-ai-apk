package data.repo

import data.api.SheetsApi
import data.db.AppDb
import data.db.MovimientoEntity
import domain.*

class FinanzasRepo(private val api: SheetsApi, private val db: AppDb) {

  suspend fun getEntornoActual(): Entorno {
    val e = api.entorno().last()
    return Entorno(
      inflacion = e.Inflación,
      tasaInteres = e.TasaInterés,
      usdCop = e.`USD/COP`,
      pibCol = e.PIBCol,
      pibMund = e.PIBMund,
      petroleoUsd = e.PetróleoUSD,
      riesgoGeo = e.RiesgoGeopolítico
    )
  }

  suspend fun getFrases(contexto: String): List<Frase> {
    return api.frases().filter { it.contexto.equals(contexto, ignoreCase = true) }
      .map { Frase(it.contexto, it.frase, it.autor) }
  }

  suspend fun movimientosLocales(): List<Movimiento> {
    return db.movimientos().all().map {
      Movimiento(it.fecha, it.tipo, it.categoria, it.subcategoria, it.monto, it.moneda)
    }
  }

  suspend fun appendMovimiento(m: Movimiento) {
    db.movimientos().insert(MovimientoEntity(
      fecha = m.fecha, tipo = m.tipo, categoria = m.categoria, subcategoria = m.subcategoria,
      monto = m.monto, moneda = m.moneda
    ))
    api.post(mapOf("action" to "appendMovimiento", "movimiento" to mapOf(
      "fecha" to m.fecha, "tipo" to m.tipo, "categoria" to m.categoria,
      "subcategoria" to (m.subcategoria ?: ""), "monto" to m.monto,
      "moneda" to m.moneda, "etiquetas" to "", "nota" to "", "fuente" to "app"
    )))
  }

  suspend fun appendSimulacion(sim: SimulacionOutput, escenario: String, acciones: List<String>) {
    api.post(mapOf("action" to "appendSimulacion", "simulacion" to mapOf(
      "escenario" to escenario,
      "acciones" to acciones,
      "kpis" to mapOf("ahorroPct" to sim.kpis.ahorroPct, "liquidez" to sim.kpis.liquidez),
      "metaAjustada" to sim.metaAjustada,
      "estadoGlobal" to sim.estadoGlobal.name,
      "comentarioAI" to sim.comentarioAI
    )))
  }
}
