package com.ac.myweatherapp.ui.weather

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ac.myweatherapp.domain.location.LocationTracker
import com.ac.myweatherapp.domain.model.WeatherData
import com.ac.myweatherapp.domain.model.WeatherInfo
import com.ac.myweatherapp.domain.model.WeatherType
import com.ac.myweatherapp.domain.util.Resource
import com.ac.myweatherapp.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject

/**
 * ViewModel responsable de gestionar el estado de la UI (MVI) y la lógica de negocio.
 * Centraliza la obtención de ubicación y datos climáticos de la API.
 */
@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val locationTracker: LocationTracker
) : ViewModel() {

    // Estado observable de la UI que contiene los datos del clima, errores y estados de carga
    var state by mutableStateOf(WeatherState())
        private set

    // Controla si estamos usando datos de prueba (Mock) o datos reales de la API
    private var isMockMode = false

    /**
     * Inicia la carga de datos. Si el rastreador de ubicación falla,
     * se utiliza una ubicación predeterminada (CDMX) como fallback.
     */
    fun loadWeatherInfo() {
        if (isMockMode) return
        
        viewModelScope.launch {
            state = state.copy(
                isLoading = true,
                error = null
            )
            locationTracker.getCurrentLocation()?.let { location ->
                fetchWeatherData(location.latitude, location.longitude)
            } ?: kotlin.run {
                // Fallback a ubicación por defecto para mejorar la experiencia de usuario
                fetchWeatherData(19.4326, -99.1332)
            }
        }
    }

    /**
     * Realiza la llamada al repositorio y sincroniza 'isDay' con el reloj local del dispositivo
     * para asegurar que la UI refleje la situación actual del usuario.
     */
    private suspend fun fetchWeatherData(lat: Double, long: Double) {
        when (val result = repository.getWeatherData(lat, long)) {
            is Resource.Success -> {
                val currentHour = LocalTime.now().hour
                val isDaytime = currentHour in 6..18
                
                val updatedInfo = result.data?.copy(
                    currentWeatherData = result.data.currentWeatherData?.copy(
                        isDay = isDaytime
                    )
                )

                state = state.copy(
                    weatherInfo = updatedInfo,
                    isLoading = false,
                    error = null
                )
            }
            is Resource.Error -> {
                state = state.copy(
                    weatherInfo = null,
                    isLoading = false,
                    error = result.message
                )
            }
        }
    }

    /**
     * Sobrescribe el estado actual con datos ficticios para previsualizar animaciones.
     */
    fun enableMockMode(weatherType: WeatherType, isDay: Boolean) {
        isMockMode = true
        val mockData = WeatherData(
            time = LocalDateTime.now(),
            temperatureCelsius = 25.0,
            pressureHpa = 1013.0,
            windSpeed = 10.0,
            humidity = 50.0,
            weatherType = weatherType,
            isDay = isDay
        )
        state = state.copy(
            weatherInfo = WeatherInfo(
                weatherDataPerHour = mapOf(0 to listOf(mockData)),
                currentWeatherData = mockData
            ),
            isLoading = false,
            error = null
        )
    }

    fun disableMockMode() {
        isMockMode = false
        loadWeatherInfo()
    }
}
