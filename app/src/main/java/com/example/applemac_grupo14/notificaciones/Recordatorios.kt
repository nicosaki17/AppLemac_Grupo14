package com.example.applemac_grupo14.notificaciones

import android.Manifest
import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.WorkManager
import java.util.Calendar
import java.util.concurrent.TimeUnit

class RecordatorioWorker(
    contexto: Context,
    params: WorkerParameters
) : Worker(contexto, params) {
    override fun doWork(): Result {
        Recordatorios.mostrar(applicationContext)
        return Result.success()
    }
}

object Recordatorios {
    private const val CANAL_ID = "recordatorios"
    private const val TRABAJO = "recordatorio_diario"
    private const val NOTIFICACION_ID = 1001

    fun crearCanal(contexto: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                CANAL_ID,
                "Recordatorios",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Recordatorio diario para realizar tu registro"
                // No muestra nada en la pantalla bloqueada
                lockscreenVisibility = Notification.VISIBILITY_SECRET
            }
            contexto.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(canal)
        }
    }

    fun tienePermiso(contexto: Context): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    contexto, Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED

    // Muestra la notificación. Devuelve false si falta el permiso.
    @SuppressLint("MissingPermission")
    fun mostrar(contexto: Context): Boolean {
        if (!tienePermiso(contexto)) return false
        crearCanal(contexto)

        val intentApp = contexto.packageManager.getLaunchIntentForPackage(contexto.packageName)
        val pendiente = intentApp?.let {
            PendingIntent.getActivity(
                contexto, 0, it,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
        }

        val notificacion = NotificationCompat.Builder(contexto, CANAL_ID)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle("Lemac DataLab")
            .setContentText("Es momento de tu registro")   // texto genérico, sin datos sensibles
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setVisibility(NotificationCompat.VISIBILITY_SECRET)
            .setAutoCancel(true)
            .apply { if (pendiente != null) setContentIntent(pendiente) }
            .build()

        NotificationManagerCompat.from(contexto).notify(NOTIFICACION_ID, notificacion)
        return true
    }

    // Programa un aviso diario a la hora indicada (reemplaza el anterior)
    fun programar(contexto: Context, hora: Int, minuto: Int) {
        val ahora = Calendar.getInstance()
        val objetivo = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hora)
            set(Calendar.MINUTE, minuto)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (!after(ahora)) add(Calendar.DAY_OF_YEAR, 1)
        }
        val retraso = objetivo.timeInMillis - ahora.timeInMillis

        val peticion = PeriodicWorkRequestBuilder<RecordatorioWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(retraso, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(contexto).enqueueUniquePeriodicWork(
            TRABAJO,
            ExistingPeriodicWorkPolicy.UPDATE,
            peticion
        )
    }

    fun cancelar(contexto: Context) {
        WorkManager.getInstance(contexto).cancelUniqueWork(TRABAJO)
    }
}