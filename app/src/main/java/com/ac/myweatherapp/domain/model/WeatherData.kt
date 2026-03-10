package com.ac.myweatherapp.domain.model

import java.time.LocalDateTime

/**
 * CAPA DE DOMINIO: Modelos de Datos.
 * En Clean Architecture, los modelos de dominio representan la verdad única del negocio.
 * Son independientes de cualquier implementación externa (como Retrofit o Room).
 */

/**
 * Representa la información meteorológica procesada para un momento específico.
 * Se utiliza en toda la aplicación para mostrar datos al usuario.
 */
data class WeatherData(
    val time: LocalDateTime,
    val temperatureCelsius: Double,
    val pressureHpa: Double,
    val windSpeed: Double,
    val humidity: Double,
    val weatherType: WeatherType,
    val isDay: Boolean = true
)

/**
 * Contenedor de alto nivel que agrupa el pronóstico por hora y el clima actual.
 */
data class WeatherInfo(
    val weatherDataPerHour: Map<Int, List<WeatherData>>,
    val currentWeatherData: WeatherData?
)
