package com.tambo360.app.core.util

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

private val arLocale: Locale = Locale.forLanguageTag("es-AR")

fun String.capitalizeFirst(): String =
    replaceFirstChar { if (it.isLowerCase()) it.titlecase(arLocale) else it.toString() }

fun formatLoteNumber(value: Double): String {
    val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-AR")).apply {
        minimumFractionDigits = 0
        maximumFractionDigits = 2
    }
    return formatter.format(value)
}

fun formatLoteUnit(unidad: String): String {
    return when (unidad.trim().lowercase()) {
        "l", "lt", "lts", "litros" -> "L"
        "kg", "kgs", "kilogramos" -> "Kg"
        else -> unidad.replaceFirstChar { it.uppercase() }
    }
}

fun Double?.toCleanString(default: String = "0"): String {
    if (this == null) return default
    if (this == 0.0) return "0"
    return BigDecimal.valueOf(this)
        .stripTrailingZeros()
        .toPlainString()
}
