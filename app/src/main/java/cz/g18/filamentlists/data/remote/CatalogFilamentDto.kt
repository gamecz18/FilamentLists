package cz.g18.filamentlists.data.remote

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class CatalogFilamentDto(
    val id: String?,
    val manufacturer: String?,
    val name: String?,
    val material: String?,
    val density: Double?,
    val weight: Double?,
    @SerializedName("spool_weight") val spoolWeight: Double?,
    val diameter: Double?,
    @SerializedName("color_hex") val colorHex: String?,
    @SerializedName("color_hexes") val colorHexes: List<String>?,
    @SerializedName("extruder_temp") val extruderTemp: Int?,
    @SerializedName("extruder_temp_range") val extruderTempRange: List<Int>?,
    @SerializedName("bed_temp") val bedTemp: Int?,
    @SerializedName("bed_temp_range") val bedTempRange: List<Int>?
)