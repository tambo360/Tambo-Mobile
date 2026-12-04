package com.tambo360.app.feature.home.data.mapper

import com.tambo360.app.feature.home.data.dto.response.CurrentMonthSummaryResponse
import com.tambo360.app.feature.home.domain.model.CurrentMonthSummary

object CurrentMonthSummaryMapper {

    fun CurrentMonthSummaryResponse.toDomain(): CurrentMonthSummary {
        return CurrentMonthSummary(
            actualLitros = data.actual.litros,
            actualMermas = data.actual.mermas,
            actualCostos = data.actual.costos,
            actualLitrosLibres = data.actual.litrosLibres,
            actualPrecioMercado = data.actual.precioMercado?.precio,
            precioMercadoMes = data.actual.precioMercado?.mes,
            precioMercadoAnio = data.actual.precioMercado?.anio,
            variacionLitros = data.variaciones.litros,
            variacionMermas = data.variaciones.mermas,
            variacionCostos = data.variaciones.costos,
            variacionPrecioMercado = data.variaciones.precioMercado,
            mesPrevio = data.mesPrevio
        )
    }
}
