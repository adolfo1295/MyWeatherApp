package com.ac.myweatherapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * CAPA DE DATOS: Acceso a API externa.
 * Define los endpoints para interactuar con el servicio Open-Meteo.
 * Los datos se reciben como DTOs (Data Transfer Objects) para su posterior transformación.
 */
interface WeatherApi {
    /**
     * Obtiene datos meteorológicos basados en coordenadas.
     * @param lat Latitud del lugar.
     * @param long Longitud del lugar.
     * @return WeatherDto con la información bruta de la API.
     */
    @GET("v1/forecast?hourly=temperature_2m,weather_code,relative_humidity_2m,wind_speed_10m,pressure_msl&current=temperature_2m,weather_code,relative_humidity_2m,wind_speed_10m,pressure_msl,is_day")
    suspend fun getWeatherData(
        @Query("latitude") lat: Double,
        @Query("longitude") long: Double
    ): WeatherDto
}
