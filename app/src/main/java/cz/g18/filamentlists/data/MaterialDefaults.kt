package cz.g18.filamentlists.data

data class MaterialTemps(val extruderTemp: Int, val bedTemp: Int)

object MaterialDefaults {

    private val temps = mapOf(
        "PLA" to MaterialTemps(210, 60),
        "PLA+" to MaterialTemps(215, 60),
        "PLA-CF" to MaterialTemps(220, 60),
        "PETG" to MaterialTemps(240, 80),
        "PETG-CF" to MaterialTemps(250, 80),
        "PCTG" to MaterialTemps(250, 80),
        "ABS" to MaterialTemps(250, 100),
        "ABS+" to MaterialTemps(250, 100),
        "ASA" to MaterialTemps(255, 100),
        "HIPS" to MaterialTemps(240, 100),
        "PC" to MaterialTemps(270, 110),
        "TPU" to MaterialTemps(225, 50),
        "TPU-95A" to MaterialTemps(225, 50),
        "PVB" to MaterialTemps(210, 60)
    )

    private val dryingDays = mapOf(
        "PLA" to 60,
        "PLA+" to 60,
        "PLA-CF" to 45,
        "PETG" to 30,
        "PETG-CF" to 30,
        "PCTG" to 30,
        "ABS" to 45,
        "ABS+" to 45,
        "ASA" to 45,
        "HIPS" to 45,
        "PC" to 14,
        "TPU" to 14,
        "TPU-95A" to 14,
        "PVB" to 14
    )

    private const val DEFAULT_DRYING_DAYS = 30

    fun get(material: String): MaterialTemps? = temps[material.uppercase()]

    fun getDryingDays(material: String): Int = dryingDays[material.uppercase()] ?: DEFAULT_DRYING_DAYS
}
