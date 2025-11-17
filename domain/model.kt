package domain

data class Movimiento(
  val fecha: String,
  val tipo: String, // Ingreso, Gasto, Deuda, Ahorro
  val categoria: String,
  val subcategoria: String?,
  val monto: Double,
  val moneda: String
)

data class KPIs(
  val ingresos: Double,
  val gastos: Double,
  val ahorro: Double,
  val ahorroPct: Double,
  val deuda: Double,
  val liquidez: Double,
  val metaAhorro: Double,
  val estadoGlobal: Estado
)

enum class Estado { VERDE, AMARILLO, ROJO }

data class Entorno(
  val inflacion: Double,
  val tasaInteres: Double,
  val usdCop: Double,
  val pibCol: Double,
  val pibMund: Double,
  val petroleoUsd: Double,
  val riesgoGeo: String
)

data class Escenario(
  val nombre: String,
  val ahorroTargetPct: Double,
  val crecimientoA: Double,
  val reduccionB: Double,
  val riesgo: String
)

data class Frase(val contexto: String, val texto: String, val autor: String)
