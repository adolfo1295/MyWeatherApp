package com.ac.myweatherapp.ui.weather

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ac.myweatherapp.domain.model.WeatherType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherSettingsScreen(
    viewModel: WeatherViewModel,
    onBack: () -> Unit
) {
    var isDay by remember { mutableStateOf(true) }
    
    val weatherTypes = listOf(
        WeatherType.ClearSky,
        WeatherType.MainlyClear,
        WeatherType.PartlyCloudy,
        WeatherType.Overcast,
        WeatherType.SlightRain,
        WeatherType.ModerateRain,
        WeatherType.HeavyRain,
        WeatherType.SlightSnowFall,
        WeatherType.ModerateSnowFall,
        WeatherType.HeavySnowFall,
        WeatherType.ModerateThunderstorm
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weather Mock Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("<") // Simple back button for now
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Is Day?")
                Switch(
                    checked = isDay,
                    onCheckedChange = { isDay = it }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = { viewModel.disableMockMode(); onBack() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reset to Real Data")
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Select Weather Condition to Preview:", style = MaterialTheme.typography.titleMedium)
            
            LazyColumn {
                items(weatherTypes) { type ->
                    ListItem(
                        headlineContent = { Text(type.weatherDesc) },
                        modifier = Modifier.fillMaxWidth(),
                        trailingContent = {
                            Button(onClick = { 
                                viewModel.enableMockMode(type, isDay)
                                onBack()
                            }) {
                                Text("Select")
                            }
                        }
                    )
                }
            }
        }
    }
}
