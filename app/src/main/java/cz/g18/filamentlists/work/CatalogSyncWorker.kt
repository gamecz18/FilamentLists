package cz.g18.filamentlists.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import cz.g18.filamentlists.FilamentApp

class CatalogSyncWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val repository = (applicationContext as FilamentApp).container.catalogRepository
        val onlyIfEmpty = inputData.getBoolean(KEY_ONLY_IF_EMPTY, false)

        if (onlyIfEmpty && !repository.isEmpty()) {
            return Result.success()
        }

        return try {
            repository.refresh()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    companion object {
        const val KEY_ONLY_IF_EMPTY = "only_if_empty"
    }
}
