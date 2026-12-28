package cz.g18.filamentlists.data

import cz.g18.filamentlists.data.local.PrintJobDao
import cz.g18.filamentlists.data.local.PrintJobEntity
import cz.g18.filamentlists.data.local.SpoolDao
import cz.g18.filamentlists.data.local.SpoolEntity

class SpoolRepository(
    private val spoolDao: SpoolDao,
    private val printJobDao: PrintJobDao
) {
    fun search(query: String, material: String?) = spoolDao.search(query, material)
    fun getMaterials() = spoolDao.getMaterials()
    fun getSpool(id: Long) = spoolDao.getById(id)
    fun getPrintJobs(spoolId: Long) = printJobDao.getForSpool(spoolId)

    suspend fun addSpool(spool: SpoolEntity): Long = spoolDao.insert(spool)
    suspend fun updateSpool(spool: SpoolEntity) = spoolDao.update(spool)
    suspend fun deleteSpool(spool: SpoolEntity) = spoolDao.delete(spool)

    suspend fun markOpened(spoolId: Long) = spoolDao.setOpenedAt(spoolId, System.currentTimeMillis())
    suspend fun markDried(spoolId: Long) = spoolDao.setLastDriedAt(spoolId, System.currentTimeMillis())
    suspend fun getDryingDue(before: Long) = spoolDao.getDryingDue(before)

    suspend fun recordPrint(spool: SpoolEntity, name: String, grams: Double) {
        val cost = calculatePrintCost(grams, spool.price, spool.totalWeight)
        printJobDao.recordPrint(
            PrintJobEntity(spoolId = spool.id, name = name, grams = grams, cost = cost)
        )
    }
}