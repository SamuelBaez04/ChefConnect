package com.example.chefconnect.utils

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import com.example.chefconnect.MainActivity
import com.example.chefconnect.R

class NotificationHelper(private val context: Context) {
    private val CHANNEL_ID = "chef_connect_alerts"

    init {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Alertas de Cocina",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Notificaciones sobre recetas y errores de sincronización"
            enableVibration(true)
        }
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    // ESTA ES LA LÍNEA MÁGICA QUE QUITA EL ERROR ROJO
    @SuppressLint("MissingPermission")
    fun triggerNotification(
        title: String,
        message: String,
        mealId: String? = null,
        isError: Boolean = false
    ) {
        val intent = Intent(
            Intent.ACTION_VIEW,
            "chefconnect://details/$mealId".toUri(),
            context,
            MainActivity::class.java
        )

        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(if (isError) android.R.drawable.stat_notify_error else R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setAutoCancel(true)
            .setColor(if (isError) Color.RED else Color.GREEN)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        NotificationManagerCompat.from(context).notify(System.currentTimeMillis().toInt(), builder.build())
    }
}