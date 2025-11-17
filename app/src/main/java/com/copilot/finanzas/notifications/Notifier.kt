package com.copilot.finanzas.notifications

import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import domain.Estado
import domain.Frase

class Notifier(private val context: Context) {
  fun showStatus(estado: Estado, frase: Frase?) {
    val title = when(estado) {
      Estado.VERDE -> "¡Meta alcanzada!"
      Estado.AMARILLO -> "Progreso moderado"
      Estado.ROJO -> "Atención a la liquidez"
    }
    val msg = frase?.let { "“${it.texto}” — ${it.autor}" } ?: ""
    val notif = NotificationCompat.Builder(context, "finanzas")
      .setSmallIcon(android.R.drawable.star_on)
      .setContentTitle(title)
      .setContentText(msg)
      .setPriority(NotificationCompat.PRIORITY_DEFAULT)
      .build()
    NotificationManagerCompat.from(context).notify((System.currentTimeMillis()%100000).toInt(), notif)
  }
}
