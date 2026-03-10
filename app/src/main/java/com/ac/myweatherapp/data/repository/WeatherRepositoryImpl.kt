package com.ac.myweatherapp.data.repository

import com.ac.myweatherapp.data.mapper.toWeatherInfo
import com.ac.myweatherapp.data.remote.WeatherApi
import com.ac.myweatherapp.domain.model.WeatherInfo
import com.ac.myweatherapp.domain.repository.WeatherRepository
import com.ac.myweatherapp.domain.util.Resource
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi
) : WeatherRepository {

    override suspend fun getWeatherData(lat: Double, long: Double): Resource<WeatherInfo> {
        return try {
            Resource.Success(
                data = api.getWeatherData(
                    lat = lat,
                    long = long
                ).toWeatherInfo()
            )
        } catch (e: Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occurred.")
        }
    }
}
