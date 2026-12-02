package cz.g18.filamentlists.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SpoolDao {

    @Query(
        """
        SELECT * FROM spool
        WHERE (:material IS NULL OR material = :material)
        AND (name LIKE '%' || :query || '%' OR manufacturer LIKE '%' || :query || '%')
        ORDER BY createdAt DESC
        """
    )
    fun search(query: String, material: String?): Flow<List<SpoolEntity>>

    @Query("SELECT DISTINCT material FROM spool ORDER BY material")
    fun getMaterials(): Flow<List<String>>

    @Query("SELECT * FROM spool WHERE id = :id")
    fun getById(id: Long): Flow<SpoolEntity?>

    @Query("SELECT * FROM spool WHERE openedAt IS NOT NULL AND openedAt < :before")
    suspend fun getOpenedBefore(before: Long): List<SpoolEntity>

    @Insert
    suspend fun insert(spool: SpoolEntity): Long

    @Update
    suspend fun update(spool: SpoolEntity)

    @Delete
    suspend fun delete(spool: SpoolEntity)
}