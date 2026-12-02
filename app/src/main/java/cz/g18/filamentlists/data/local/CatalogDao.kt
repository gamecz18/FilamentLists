package cz.g18.filamentlists.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CatalogFilamentEntity>)

    @Query("DELETE FROM catalog_filament")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(items: List<CatalogFilamentEntity>) {
        deleteAll()
        insertAll(items)
    }

    @Query("SELECT COUNT(*) FROM catalog_filament")
    suspend fun count(): Int

    @Query("SELECT DISTINCT manufacturer FROM catalog_filament ORDER BY manufacturer")
    fun getManufacturers(): Flow<List<String>>

    @Query("SELECT DISTINCT material FROM catalog_filament WHERE manufacturer = :manufacturer ORDER BY material")
    fun getMaterials(manufacturer: String): Flow<List<String>>

    @Query("SELECT * FROM catalog_filament WHERE manufacturer = :manufacturer AND material = :material ORDER BY name")
    fun getFilaments(manufacturer: String, material: String): Flow<List<CatalogFilamentEntity>>
}