package cz.g18.filamentlists.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "spool")
data class SpoolEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val catalogId: String?,
    val manufacturer: String,
    val name: String,
    val material: String,
    val colorHex: String?,
    val diameter: Double,
    val totalWeight: Double,
    val remainingWeight: Double,
    val spoolWeight: Double?,
    val price: Double,
    val extruderTemp: Int?,
    val bedTemp: Int?,
    val openedAt: Long?,
    val lastDriedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)

fun CatalogFilamentEntity.toSpool(price: Double): SpoolEntity = SpoolEntity(
    catalogId = id,
    manufacturer = manufacturer,
    name = name,
    material = material,
    colorHex = colorHex,
    diameter = diameter,
    totalWeight = weight,
    remainingWeight = weight,
    spoolWeight = spoolWeight,
    price = price,
    extruderTemp = extruderTemp,
    bedTemp = bedTemp,
    openedAt = null
)
