package com.ac.myweatherapp.domain.model

import java.time.LocalDateTime

data class WeatherData(
    val time: LocalDateTime,
    val temperatureCelsius: Double,
    val pressureHpa: Double,
    val windSpeed: Double,
    val humidity: Double,
    val weatherType: WeatherType
)

data class WeatherInfo(
    val weatherDataPerHour: Map<Int, List<WeatherData>>,
    val currentWeatherData: WeatherData?
)
