package cz.g18.filamentlists

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import cz.g18.filamentlists.work.CatalogSyncWorker
import cz.g18.filamentlists.work.DryingCheckWorker
import java.util.concurrent.TimeUnit

class FilamentApp : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        createNotificationChannel()
        scheduleInitialSync()
        schedulePeriodicSync()
        scheduleDryingCheck()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            DryingCheckWorker.CHANNEL_ID,
            "Sušení filamentu",
            NotificationManager.IMPORTANCE_DEFAULT
        )
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    private fun scheduleInitialSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val request = OneTimeWorkRequestBuilder<CatalogSyncWorker>()
            .setInputData(workDataOf(CatalogSyncWorker.KEY_ONLY_IF_EMPTY to true))
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniqueWork(
            "catalog_initial",
            ExistingWorkPolicy.KEEP,
            request
        )
    }

    private fun schedulePeriodicSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.UNMETERED)
            .build()

        val request = PeriodicWorkRequestBuilder<CatalogSyncWorker>(24, TimeUnit.HOURS)
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "catalog_periodic",
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    private fun scheduleDryingCheck() {
        val request = PeriodicWorkRequestBuilder<DryingCheckWorker>(24, TimeUnit.HOURS).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "drying_check",
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}
