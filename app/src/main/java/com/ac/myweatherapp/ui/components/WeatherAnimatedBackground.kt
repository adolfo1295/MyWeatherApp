package com.ac.myweatherapp.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import com.ac.myweatherapp.domain.model.WeatherData
import com.ac.myweatherapp.domain.model.WeatherType
import kotlin.random.Random

/**
 * Renderiza un fondo animado de alta fidelidad utilizando Compose Canvas.
 * Incluye gradientes dinámicos, paralaje de partículas y efectos atmosféricos.
 */
@Composable
fun WeatherAnimatedBackground(
    weatherData: WeatherData,
    modifier: Modifier = Modifier
) {
    val weatherType = weatherData.weatherType
    val isDay = weatherData.isDay
    
    val infiniteTransition = rememberInfiniteTransition(label = "weather_bg_anim")
    
    // Gradiente dinámico determinado por el estado climático y si es día o noche.
    val bgColors = remember(weatherType, isDay) { getWeatherColors(weatherType, isDay) }
    
    // Valor cíclico (0.0 a 1.0) para controlar la progresión de todas las animaciones.
    val animValue by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "global_anim"
    )

    // Lista persistente de partículas con profundidad (z-index) simulada para el efecto de paralaje.
    val particles = remember(weatherType) {
        List(80) {
            EnhancedParticle(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                z = 0.5f + Random.nextFloat() * 1.5f,
                alpha = 0.2f + Random.nextFloat() * 0.5f
            )
        }
    }

    Box(modifier = modifier
        .fillMaxSize()
        .background(Brush.verticalGradient(bgColors))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (weatherType) {
                // Lógica para efectos de lluvia
                is WeatherType.SlightRain, is WeatherType.ModerateRain, is WeatherType.HeavyRain,
                is WeatherType.LightDrizzle, is WeatherType.ModerateDrizzle, is WeatherType.DenseDrizzle,
                is WeatherType.SlightRainShowers, is WeatherType.ModerateRainShowers, is WeatherType.ViolentRainShowers -> {
                    drawPremiumRain(particles, animValue)
                }
                // Lógica para efectos de nieve
                is WeatherType.SlightSnowFall, is WeatherType.ModerateSnowFall, is WeatherType.HeavySnowFall,
                is WeatherType.SlightSnowShowers, is WeatherType.HeavySnowShowers, is WeatherType.SnowGrains -> {
                    drawPremiumSnow(particles, animValue)
                }
                // Sol o Luna/Estrellas para cielos despejados
                is WeatherType.ClearSky, is WeatherType.MainlyClear -> {
                    if (isDay) drawPremiumSun(animValue) else drawPremiumMoon(animValue, particles)
                }
                // Bruma suave para cielos nublados
                is WeatherType.Overcast, is WeatherType.PartlyCloudy -> {
                    drawCloudGlow(animValue, isDay)
                }
                else -> {
                    if (!isDay) drawStars(particles, animValue)
                }
            }
        }
    }
}

/**
 * Define los colores atmosféricos del cielo según el momento del día y el clima.
 */
private fun getWeatherColors(weatherType: WeatherType, isDay: Boolean): List<Color> {
    if (!isDay) {
        return listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
    }
    return when (weatherType) {
        is WeatherType.ClearSky, is WeatherType.MainlyClear -> listOf(Color(0xFF4FAAFF), Color(0xFF0066FF))
        is WeatherType.PartlyCloudy, is WeatherType.Overcast -> listOf(Color(0xFF8FA3AD), Color(0xFF4A5B64))
        is WeatherType.SlightRain, is WeatherType.ModerateRain, is WeatherType.HeavyRain -> listOf(Color(0xFF2B3247), Color(0xFF0F1420))
        is WeatherType.SlightSnowFall, is WeatherType.ModerateSnowFall -> listOf(Color(0xFFE0EAFC), Color(0xFFCFDEF3))
        else -> listOf(Color(0xFF1B3B5A), Color(0xFF102840))
    }
}

/**
 * Dibuja lluvia con líneas inclinadas cuya velocidad depende de su profundidad (Z).
 */
private fun DrawScope.drawPremiumRain(particles: List<EnhancedParticle>, animValue: Float) {
    particles.forEach { p ->
        val speed = 2f * p.z
        val x = p.x * size.width
        val y = ((p.y + animValue * speed) % 1f) * size.height
        
        rotate(degrees = 10f, pivot = Offset(x, y)) {
            drawLine(
                color = Color.White.copy(alpha = p.alpha * 0.4f),
                start = Offset(x, y),
                end = Offset(x, y + (40f * p.z)),
                strokeWidth = 1.5f * p.z
            )
        }
    }
}

/**
 * Dibuja nieve con círculos que realizan un movimiento de balanceo lateral.
 */
private fun DrawScope.drawPremiumSnow(particles: List<EnhancedParticle>, animValue: Float) {
    particles.forEach { p ->
        val drift = kotlin.math.sin(animValue * 5f + p.x * 10f) * 20f
        val speed = 0.5f * p.z
        val x = (p.x * size.width + drift) % size.width
        val y = ((p.y + animValue * speed) % 1f) * size.height
        
        drawCircle(
            color = Color.White.copy(alpha = p.alpha),
            center = Offset(x, y),
            radius = 3f * p.z
        )
    }
}

private fun DrawScope.drawPremiumSun(animValue: Float) {
    val pulse = kotlin.math.sin(animValue * Math.PI.toFloat() * 2).toFloat()
    val sunColor = Color(0xFFFFE082)
    
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(sunColor.copy(alpha = 0.4f), Color.Transparent),
            center = Offset(size.width * 0.8f, size.height * 0.15f),
            radius = size.width * (0.4f + pulse * 0.05f)
        ),
        center = Offset(size.width * 0.8f, size.height * 0.15f),
        radius = size.width * 0.5f
    )
}

private fun DrawScope.drawPremiumMoon(animValue: Float, particles: List<EnhancedParticle>) {
    drawStars(particles, animValue)
    val moonColor = Color(0xFFF0F2F3)
    drawCircle(
        color = moonColor.copy(alpha = 0.8f),
        center = Offset(size.width * 0.8f, size.height * 0.15f),
        radius = 40f
    )
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(moonColor.copy(alpha = 0.2f), Color.Transparent),
            center = Offset(size.width * 0.8f, size.height * 0.15f),
            radius = 120f
        ),
        center = Offset(size.width * 0.8f, size.height * 0.15f),
        radius = 120f
    )
}

private fun DrawScope.drawStars(particles: List<EnhancedParticle>, animValue: Float) {
    particles.forEach { p ->
        // Efecto de parpadeo aleatorio para las estrellas.
        val twinkle = 0.2f + 0.8f * kotlin.math.abs(kotlin.math.sin(animValue * 10f + p.x * 20f))
        drawCircle(
            color = Color.White.copy(alpha = p.alpha * twinkle),
            center = Offset(p.x * size.width, p.y * size.height),
            radius = 1.5f * p.z
        )
    }
}

private fun DrawScope.drawCloudGlow(animValue: Float, isDay: Boolean) {
    val alpha = if (isDay) 0.05f else 0.02f
    val xOffset = kotlin.math.cos(animValue * Math.PI.toFloat() * 0.5).toFloat() * 100f
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color.White.copy(alpha = alpha), Color.Transparent),
            center = Offset(size.width / 2 + xOffset, size.height * 0.3f),
            radius = size.width * 0.8f
        ),
        center = Offset(size.width / 2 + xOffset, size.height * 0.3f),
        radius = size.width
    )
}

data class EnhancedParticle(val x: Float, val y: Float, val z: Float, val alpha: Float)
