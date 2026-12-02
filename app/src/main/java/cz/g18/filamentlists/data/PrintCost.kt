package cz.g18.filamentlists.data

fun calculatePrintCost(grams: Double, spoolPrice: Double, spoolWeight: Double): Double {
    if (spoolWeight <= 0.0) return 0.0
    return grams * spoolPrice / spoolWeight
}