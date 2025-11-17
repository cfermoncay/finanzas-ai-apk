package com.copilot.finanzas

import android.app.Application
import androidx.room.Room
import com.google.gson.GsonBuilder
import data.api.SheetsApi
import data.db.AppDb
import data.repo.FinanzasRepo
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class FinanzasApp: Application() {
  lateinit var repo: FinanzasRepo
  override fun onCreate() {
    super.onCreate()
    val db = Room.databaseBuilder(this, AppDb::class.java, "finanzas.db").build()
    val gson = GsonBuilder().setLenient().create()
    val client = OkHttpClient.Builder().build()
    val retrofit = Retrofit.Builder()
      .baseUrl("https://script.google.com/macros/s/REEMPLAZA_CON_DEPLOY_ID/exec")
      .client(client)
      .addConverterFactory(GsonConverterFactory.create(gson))
      .build()
    val api = retrofit.create(SheetsApi::class.java)
    repo = FinanzasRepo(api, db)
  }
}
