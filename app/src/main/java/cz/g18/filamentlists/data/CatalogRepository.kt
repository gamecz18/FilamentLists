package cz.g18.filamentlists.data

import cz.g18.filamentlists.data.local.CatalogDao
import cz.g18.filamentlists.data.local.toEntity
import cz.g18.filamentlists.data.remote.SpoolmanApi

class CatalogRepository(
    private val api: SpoolmanApi,
    private val dao: CatalogDao
) {
    fun getManufacturers() = dao.getManufacturers()
    fun getMaterials(manufacturer: String) = dao.getMaterials(manufacturer)
    fun getFilaments(manufacturer: String, material: String) = dao.getFilaments(manufacturer, material)

    suspend fun isEmpty() = dao.count() == 0

    suspend fun refresh(): Int {
        val entities = api.getFilaments().mapNotNull { it.toEntity() }
        dao.replaceAll(entities)
        return entities.size
    }
}