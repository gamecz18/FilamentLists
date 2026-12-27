package cz.g18.filamentlists.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import cz.g18.filamentlists.data.MaterialDefaults
import cz.g18.filamentlists.data.remote.CatalogFilamentDto

@Entity(
    tableName = "catalog_filament",
    indices = [Index("manufacturer"), Index("material")]
)
data class CatalogFilamentEntity(
    @PrimaryKey val id: String,
    val manufacturer: String,
    val name: String,
    val material: String,
    val density: Double,
    val weight: Double,
    val spoolWeight: Double?,
    val diameter: Double,
    val colorHex: String?,
    val extruderTemp: Int?,
    val bedTemp: Int?
)

fun CatalogFilamentDto.toEntity(): CatalogFilamentEntity? {
    if (id == null || manufacturer == null || name == null || material == null) return null
    val defaults = MaterialDefaults.get(material)
    return CatalogFilamentEntity(
        id = id,
        manufacturer = manufacturer,
        name = name,
        material = material,
        density = density ?: 1.24,
        weight = weight ?: 1000.0,
        spoolWeight = spoolWeight,
        diameter = diameter ?: 1.75,
        colorHex = colorHex ?: colorHexes?.firstOrNull(),
        extruderTemp = extruderTemp ?: extruderTempRange?.firstOrNull() ?: defaults?.extruderTemp,
        bedTemp = bedTemp ?: bedTempRange?.firstOrNull() ?: defaults?.bedTemp
    )
}