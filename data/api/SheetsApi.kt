package data.api

import retrofit2.http.*

data class KPIEntry(val Mes:String, val Ingresos:Double, val Gastos:Double, val Ahorro:Double, val `Ahorro%`:Double, val Deuda:Double, val Liquidez:Double, val MetaAhorro:Double, val EstadoGlobal:String)
data class EntornoEntry(val Fecha:String, val Inflación:Double, val TasaInterés:Double, val `USD/COP`:Double, val PIBCol:Double, val PIBMund:Double, val PetróleoUSD:Double, val RiesgoGeopolítico:String)
data class FraseEntry(val contexto:String, val frase:String, val autor:String)

interface SheetsApi {
  @GET("?action=kpis") suspend fun kpis(): List<KPIEntry>
  @GET("?action=entorno") suspend fun entorno(): List<EntornoEntry>
  @GET("?action=frases") suspend fun frases(): List<FraseEntry>
  @POST(".") suspend fun post(@Body body: Map<String, Any>): Map<String, Any>
}
