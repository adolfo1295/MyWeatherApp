package com.ac.myweatherapp.domain.repository

import com.ac.myweatherapp.domain.model.WeatherInfo
import com.ac.myweatherapp.domain.util.Resource

interface WeatherRepository {
    suspend fun getWeatherData(lat: Double, long: Double): Resource<WeatherInfo>
}
