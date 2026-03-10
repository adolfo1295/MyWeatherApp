package com.ac.myweatherapp

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ac.myweatherapp.ui.components.WeatherAnimatedBackground
import com.ac.myweatherapp.ui.components.WeatherCard
import com.ac.myweatherapp.ui.components.WeatherForecast
import com.ac.myweatherapp.ui.theme.DarkBlue
import com.ac.myweatherapp.ui.theme.DeepBlue
import com.ac.myweatherapp.ui.theme.MyWeatherAppTheme
import com.ac.myweatherapp.ui.weather.WeatherSettingsScreen
import com.ac.myweatherapp.ui.weather.WeatherViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Actividad Principal y Punto de Entrada de la Aplicación.
 * Maneja la lógica de permisos de ubicación y configura la navegación principal.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: WeatherViewModel by viewModels()
    private lateinit var permissionLauncher: ActivityResultLauncher<Array<String>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /**
         * Lógica de Permisos:
         * Se solicitan permisos de ubicación fina y gruesa al inicio.
         * Al ser concedidos, se dispara la carga de datos en el ViewModel.
         */
        permissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) {
            viewModel.loadWeatherInfo()
        }
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            )
        )

        enableEdgeToEdge()
        setContent {
            MyWeatherAppTheme {
                val navController = rememberNavController()
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent
                ) {
                    /**
                     * NAVEGACIÓN:
                     * Se utiliza Jetpack Navigation para alternar entre la pantalla principal
                     * y la pantalla de configuración (donde se activa el Mock Mode).
                     */
                    NavHost(
                        navController = navController,
                        startDestination = "weather"
                    ) {
                        composable("weather") {
                            Scaffold(
                                floatingActionButton = {
                                    FloatingActionButton(
                                        onClick = { navController.navigate("settings") },
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ) {
                                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                                    }
                                }
                            ) { padding ->
                                Box(modifier = Modifier.fillMaxSize()) {
                                    // El fondo animado reacciona dinámicamente al estado del clima
                                    viewModel.state.weatherInfo?.currentWeatherData?.let { weatherData ->
                                        WeatherAnimatedBackground(
                                            weatherData = weatherData,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .statusBarsPadding()
                                            .background(Color.Transparent)
                                    ) {
                                        // Card principal con desenfoque simulado
                                        WeatherCard(
                                            state = viewModel.state,
                                            backgroundColor = DeepBlue.copy(alpha = 0.7f)
                                        )
                                        Spacer(modifier = Modifier.height(16.dp))
                                        WeatherForecast(state = viewModel.state)
                                    }
                                    if (viewModel.state.isLoading) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.align(Alignment.Center)
                                        )
                                    }
                                    viewModel.state.error?.let { error ->
                                        Text(
                                            text = error,
                                            color = Color.Red,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.align(Alignment.Center)
                                        )
                                    }
                                }
                            }
                        }
                        composable("settings") {
                            WeatherSettingsScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
