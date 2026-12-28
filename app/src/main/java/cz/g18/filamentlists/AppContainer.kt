package cz.g18.filamentlists

import android.content.Context
import cz.g18.filamentlists.data.CatalogRepository
import cz.g18.filamentlists.data.SpoolRepository
import cz.g18.filamentlists.data.local.AppDatabase
import cz.g18.filamentlists.data.local.SettingsStore
import cz.g18.filamentlists.data.remote.SpoolmanApi

class AppContainer(context: Context) {

    private val database = AppDatabase.getInstance(context)
    private val api = SpoolmanApi.create()
    private val settings = SettingsStore(context.applicationContext)

    val spoolRepository = SpoolRepository(database.spoolDao(), database.printJobDao())
    val catalogRepository = CatalogRepository(api, database.catalogDao(), settings)
}
