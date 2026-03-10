package com.ac.myweatherapp.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    @SerialName("hourly")
    val hourly: WeatherDataDto,
    @SerialName("current")
    val current: WeatherCurrentDto
)

@Serializable
data class WeatherDataDto(
    @SerialName("time")
    val time: List<String>,
    @SerialName("temperature_2m")
    val temperatures: List<Double>,
    @SerialName("weather_code")
    val weatherCodes: List<Int>,
    @SerialName("pressure_msl")
    val pressures: List<Double>,
    @SerialName("wind_speed_10m")
    val windSpeeds: List<Double>,
    @SerialName("relative_humidity_2m")
    val humidities: List<Double>
)

@Serializable
data class WeatherCurrentDto(
    @SerialName("time")
    val time: String,
    @SerialName("temperature_2m")
    val temperature: Double,
    @SerialName("weather_code")
    val weatherCode: Int,
    @SerialName("pressure_msl")
    val pressure: Double,
    @SerialName("wind_speed_10m")
    val windSpeed: Double,
    @SerialName("relative_humidity_2m")
    val humidity: Double,
    @SerialName("is_day")
    val isDay: Int
)
