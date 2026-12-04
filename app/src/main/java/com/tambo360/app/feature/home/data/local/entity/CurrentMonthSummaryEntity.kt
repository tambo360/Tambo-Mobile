package com.tambo360.app.feature.home.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "current_month_summary")
data class CurrentMonthSummaryEntity(
    @PrimaryKey
    val id: Int = 1,
    @ColumnInfo(name = "actual_litros")
    val actualLitros: Double,
    @ColumnInfo(name = "actual_mermas")
    val actualMermas: Double,
    @ColumnInfo(name = "actual_costos")
    val actualCostos: Double,
    @ColumnInfo(name = "actual_litros_libres")
    val actualLitrosLibres: Double,
    @ColumnInfo(name = "actual_precio_mercado")
    val actualPrecioMercado: Double?,
    @ColumnInfo(name = "precio_mercado_mes")
    val precioMercadoMes: Int?,
    @ColumnInfo(name = "precio_mercado_anio")
    val precioMercadoAnio: Int?,
    @ColumnInfo(name = "variacion_litros")
    val variacionLitros: Double?,
    @ColumnInfo(name = "variacion_mermas")
    val variacionMermas: Double?,
    @ColumnInfo(name = "variacion_costos")
    val variacionCostos: Double?,
    @ColumnInfo(name = "variacion_precio_mercado")
    val variacionPrecioMercado: Double?,
    @ColumnInfo(name = "mes_previo")
    val mesPrevio: String
)
