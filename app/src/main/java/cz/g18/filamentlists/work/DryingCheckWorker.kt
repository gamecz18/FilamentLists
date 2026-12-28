package cz.g18.filamentlists.work

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import cz.g18.filamentlists.FilamentApp
import cz.g18.filamentlists.MainActivity
import cz.g18.filamentlists.R

class DryingCheckWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val repository = (applicationContext as FilamentApp).container.spoolRepository
        val spools = repository.getSpoolsToDry(System.currentTimeMillis())

        if (spools.isEmpty()) {
            return Result.success()
        }

        val text = if (spools.size == 1) {
            val spool = spools.first()
            "${spool.manufacturer} ${spool.material} ${spool.name} je potřeba vysušit"
        } else {
            "Máte ${spools.size} ${spoolWord(spools.size)} k vysušení"
        }

        showNotification(text)
        return Result.success()
    }

    private fun spoolWord(count: Int): String = if (count in 2..4) "cívky" else "cívek"

    private fun showNotification(text: String) {
        val permission = ContextCompat.checkSelfPermission(
            applicationContext,
            Manifest.permission.POST_NOTIFICATIONS
        )
        if (permission != PackageManager.PERMISSION_GRANTED) {
            return
        }

        val intent = Intent(applicationContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(EXTRA_OPEN_SCREEN, SCREEN_DRYING)
        }

        val pendingIntent = PendingIntent.getActivity(
            applicationContext,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Čas vysušit filament")
            .setContentText(text)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(applicationContext).notify(NOTIFICATION_ID, notification)
    }

    companion object {
        const val CHANNEL_ID = "drying"
        const val NOTIFICATION_ID = 1
        const val EXTRA_OPEN_SCREEN = "open_screen"
        const val SCREEN_DRYING = "drying"
    }
}
