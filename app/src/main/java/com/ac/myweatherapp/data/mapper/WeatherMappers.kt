package com.ac.myweatherapp.data.mapper

import com.ac.myweatherapp.data.remote.WeatherCurrentDto
import com.ac.myweatherapp.data.remote.WeatherDataDto
import com.ac.myweatherapp.data.remote.WeatherDto
import com.ac.myweatherapp.domain.model.WeatherData
import com.ac.myweatherapp.domain.model.WeatherInfo
import com.ac.myweatherapp.domain.model.WeatherType
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * CAPA DE DATOS: Mappers.
 * Funciones de extensión para transformar DTOs (Data Transfer Objects) en Modelos de Dominio.
 * Esto asegura que la lógica de negocio no dependa de la estructura de la API externa.
 */

private data class IndexedWeatherData(
    val index: Int,
    val data: WeatherData
)

/**
 * Transforma los datos horarios brutos en un mapa indexado por días.
 * Cada día (0-6) contiene una lista de WeatherData para cada hora.
 */
fun WeatherDataDto.toWeatherDataMap(): Map<Int, List<WeatherData>> {
    return time.mapIndexed { index, time ->
        val temperature = temperatures[index]
        val weatherCode = weatherCodes[index]
        val windSpeed = windSpeeds[index]
        val pressure = pressures[index]
        val humidity = humidities[index]
        IndexedWeatherData(
            index = index,
            data = WeatherData(
                time = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME),
                temperatureCelsius = temperature,
                pressureHpa = pressure,
                windSpeed = windSpeed,
                humidity = humidity,
                weatherType = WeatherType.fromWMO(weatherCode)
            )
        )
    }.groupBy {
        it.index / 24
    }.mapValues {
        it.value.map { indexedData -> indexedData.data }
    }
}

fun WeatherCurrentDto.toWeatherData(): WeatherData {
    return WeatherData(
        time = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME),
        temperatureCelsius = temperature,
        pressureHpa = pressure,
        windSpeed = windSpeed,
        humidity = humidity,
        weatherType = WeatherType.fromWMO(weatherCode),
        isDay = isDay == 1
    )
}

fun WeatherDto.toWeatherInfo(): WeatherInfo {
    val weatherDataMap = hourly.toWeatherDataMap()
    val currentWeatherData = current.toWeatherData()
    return WeatherInfo(
        weatherDataPerHour = weatherDataMap,
        currentWeatherData = currentWeatherData
    )
}
