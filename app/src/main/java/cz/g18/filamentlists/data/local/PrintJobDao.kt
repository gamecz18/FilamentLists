package cz.g18.filamentlists.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface PrintJobDao {

    @Query("SELECT * FROM print_job WHERE spoolId = :spoolId ORDER BY printedAt DESC")
    fun getForSpool(spoolId: Long): Flow<List<PrintJobEntity>>

    @Insert
    suspend fun insert(job: PrintJobEntity)

    @Query("UPDATE spool SET remainingWeight = MAX(remainingWeight - :grams, 0) WHERE id = :spoolId")
    suspend fun subtractFromSpool(spoolId: Long, grams: Double)

    @Transaction
    suspend fun recordPrint(job: PrintJobEntity) {
        insert(job)
        subtractFromSpool(job.spoolId, job.grams)
    }
}