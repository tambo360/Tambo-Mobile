package com.tambo360.app.feature.home.domain.model

data class CurrentMonthSummary(
    val actualLitros: Double,
    val actualMermas: Double,
    val actualCostos: Double,
    val actualLitrosLibres: Double,
    val actualPrecioMercado: Double?,
    val precioMercadoMes: Int?,
    val precioMercadoAnio: Int?,
    val variacionLitros: Double?,
    val variacionMermas: Double?,
    val variacionCostos: Double?,
    val variacionPrecioMercado: Double?,
    val mesPrevio: String
)
