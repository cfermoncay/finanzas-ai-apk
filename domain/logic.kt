package domain

object Estrategias {
  val Conservadora = Escenario("Conservadora", 25.0, 10.0, 5.0, "bajo")
  val Moderada     = Escenario("Moderada",     28.0, 18.0, 7.0, "medio")
  val Agresiva     = Escenario("Agresiva",     30.0, 25.0,10.0, "alto")

  fun evolutiva(anio: Int): Escenario =
    when {
      anio <= 2027 -> Conservadora
      anio <= 2031 -> Moderada
      else         -> Agresiva
    }
}

fun calcularKPIs(movs: List<Movimiento>, metaBase: Double = 20.0): KPIs {
  val ingresos = movs.filter { it.tipo == "Ingreso" }.sumOf { it.monto }
  val gastos   = movs.filter { it.tipo == "Gasto" }.sumOf { it.monto }
  val deuda    = movs.filter { it.tipo == "Deuda" }.sumOf { it.monto }
  val ahorro   = ingresos - gastos
  val ahorroPct= if (ingresos > 0) (ahorro / ingresos) * 100.0 else 0.0
  val liquidez = ingresos - (gastos + deuda)
  val metaAhorro = (20.0 + maxOf(0.0, ahorroPct - metaBase) / 4.0).let { Math.round(it).toDouble() }
  val estado = when {
    ahorroPct >= metaAhorro -> Estado.VERDE
    liquidez > 0            -> Estado.AMARILLO
    else                    -> Estado.ROJO
  }
  return KPIs(ingresos, gastos, ahorro, round1(ahorroPct), deuda, liquidez, metaAhorro, estado)
}

fun round1(v: Double) = kotlin.math.round(v * 10.0) / 10.0

data class SimulacionInput(
  val acciones: List<String>,
  val entorno: Entorno,
  val kpisBase: KPIs
)

data class SimulacionOutput(
  val kpis: KPIs,
  val metaAjustada: Double,
  val estadoGlobal: Estado,
  val comentarioAI: String
)

fun simularBalance(input: SimulacionInput): SimulacionOutput {
  var ingresos = input.kpisBase.ingresos
  var gastos   = input.kpisBase.gastos
  var deuda    = input.kpisBase.deuda

  if ("proteger liquidez" in input.acciones) gastos *= 0.98
  if ("invertir en A" in input.acciones) ingresos *= 1.04
  if ("reducir gastos en B" in input.acciones) gastos *= 0.95

  val inflacion = input.entorno.inflacion
  val tasa      = input.entorno.tasaInteres

  if (inflacion > 7.0) gastos *= 1.01
  if (tasa > 10.0) deuda *= 1.02

  val movs = listOf(
    Movimiento("hoy","Ingreso","Total",null, ingresos,"COP"),
    Movimiento("hoy","Gasto","Total",null, gastos,"COP"),
    Movimiento("hoy","Deuda","Total",null, deuda,"COP"),
  )

  val kpis = calcularKPIs(movs)
  val comentario = when (kpis.estadoGlobal) {
    Estado.VERDE -> "Liquidez protegida y buen aprovechamiento del entorno."
    Estado.AMARILLO -> "Balance moderado: recorta un poco más B para acelerar estabilidad."
    Estado.ROJO -> "Riesgo alto: reduce deuda y aplaza inversiones en A hasta mejorar liquidez."
  }
  return SimulacionOutput(kpis, kpis.metaAhorro, kpis.estadoGlobal, comentario)
}
