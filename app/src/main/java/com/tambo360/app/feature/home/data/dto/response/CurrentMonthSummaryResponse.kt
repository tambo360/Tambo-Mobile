package com.tambo360.app.feature.home.data.dto.response

import com.google.gson.annotations.SerializedName

data class CurrentMonthSummaryResponse(
    @SerializedName("statusCode") val statusCode: Int,
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: CurrentMonthDataResponse
)

data class CurrentMonthDataResponse(
    @SerializedName("actual") val actual: CurrentMonthActualResponse,
    @SerializedName("variaciones") val variaciones: CurrentMonthVariationsResponse,
    @SerializedName("mesPrevio") val mesPrevio: String
)

data class CurrentMonthActualResponse(
    @SerializedName("litros") val litros: Double,
    @SerializedName("mermas") val mermas: Double,
    @SerializedName("costos") val costos: Double,
    @SerializedName("litrosLibres") val litrosLibres: Double,
    @SerializedName("precioMercado") val precioMercado: CurrentMonthMarketPriceResponse?
)

data class CurrentMonthMarketPriceResponse(
    @SerializedName("precio") val precio: Double,
    @SerializedName("mes") val mes: Int,
    @SerializedName("anio") val anio: Int
)

data class CurrentMonthVariationsResponse(
    @SerializedName("litros") val litros: Double?,
    @SerializedName("mermas") val mermas: Double?,
    @SerializedName("costos") val costos: Double?,
    @SerializedName("precioMercado") val precioMercado: Double?
)
