package cz.g18.filamentlists.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsStore(private val context: Context) {

    val lastCatalogSync: Flow<Long?> = context.dataStore.data.map { it[LAST_CATALOG_SYNC] }

    suspend fun setLastCatalogSync(time: Long) {
        context.dataStore.edit { it[LAST_CATALOG_SYNC] = time }
    }

    private companion object {
        val LAST_CATALOG_SYNC = longPreferencesKey("last_catalog_sync")
    }
}
