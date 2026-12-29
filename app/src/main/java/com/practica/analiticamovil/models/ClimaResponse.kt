
package com.practica.analiticamovil.models

import com.google.gson.annotations.SerializedName

data class ClimaResponse(

    @SerializedName("current")
    val climaActual: ClimaActual

)

data class ClimaActual(

    @SerializedName("temperature_2m")
    val temperatura: Double,

    @SerializedName("wind_speed_10m")
    val velocidadViento: Double,

    @SerializedName("time")
    val horaMedicion: String

)
