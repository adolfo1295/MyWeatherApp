package com.ac.myweatherapp.domain.model

/**
 * Clasificación de los tipos de clima basada en los códigos WMO (World Meteorological Organization).
 * Cada tipo define una descripción amigable y un código base para los iconos de OpenWeatherMap.
 */
sealed class WeatherType(
    val weatherDesc: String,
    val iconCode: String
) {
    /**
     * Genera la URL para el icono oficial de OpenWeatherMap.
     * @param isDay Determina si se solicita la versión de día o noche del icono.
     */
    fun getIconUrl(isDay: Boolean): String {
        val suffix = if (isDay) "d" else "n"
        return "https://openweathermap.org/img/wn/$iconCode$suffix@2x.png"
    }

    object ClearSky : WeatherType(
        weatherDesc = "Clear sky",
        iconCode = "01"
    )
    object MainlyClear : WeatherType(
        weatherDesc = "Mainly clear",
        iconCode = "02"
    )
    object PartlyCloudy : WeatherType(
        weatherDesc = "Partly cloudy",
        iconCode = "03"
    )
    object Overcast : WeatherType(
        weatherDesc = "Overcast",
        iconCode = "04"
    )
    object Foggy : WeatherType(
        weatherDesc = "Foggy",
        iconCode = "50"
    )
    object DepositingRimeFog : WeatherType(
        weatherDesc = "Depositing rime fog",
        iconCode = "50"
    )
    object LightDrizzle : WeatherType(
        weatherDesc = "Light drizzle",
        iconCode = "09"
    )
    object ModerateDrizzle : WeatherType(
        weatherDesc = "Moderate drizzle",
        iconCode = "09"
    )
    object DenseDrizzle : WeatherType(
        weatherDesc = "Dense drizzle",
        iconCode = "09"
    )
    object LightFreezingDrizzle : WeatherType(
        weatherDesc = "Slight freezing drizzle",
        iconCode = "09"
    )
    object DenseFreezingDrizzle : WeatherType(
        weatherDesc = "Dense freezing drizzle",
        iconCode = "09"
    )
    object SlightRain : WeatherType(
        weatherDesc = "Slight rain",
        iconCode = "10"
    )
    object ModerateRain : WeatherType(
        weatherDesc = "Moderate rain",
        iconCode = "10"
    )
    object HeavyRain : WeatherType(
        weatherDesc = "Heavy rain",
        iconCode = "10"
    )
    object HeavyFreezingRain : WeatherType(
        weatherDesc = "Heavy freezing rain",
        iconCode = "13"
    )
    object SlightSnowFall : WeatherType(
        weatherDesc = "Slight snow fall",
        iconCode = "13"
    )
    object ModerateSnowFall : WeatherType(
        weatherDesc = "Moderate snow fall",
        iconCode = "13"
    )
    object HeavySnowFall : WeatherType(
        weatherDesc = "Heavy snow fall",
        iconCode = "13"
    )
    object SnowGrains : WeatherType(
        weatherDesc = "Snow grains",
        iconCode = "13"
    )
    object SlightRainShowers : WeatherType(
        weatherDesc = "Slight rain showers",
        iconCode = "09"
    )
    object ModerateRainShowers : WeatherType(
        weatherDesc = "Moderate rain showers",
        iconCode = "09"
    )
    object ViolentRainShowers : WeatherType(
        weatherDesc = "Violent rain showers",
        iconCode = "09"
    )
    object SlightSnowShowers : WeatherType(
        weatherDesc = "Slight snow showers",
        iconCode = "13"
    )
    object HeavySnowShowers : WeatherType(
        weatherDesc = "Heavy snow showers",
        iconCode = "13"
    )
    object ModerateThunderstorm : WeatherType(
        weatherDesc = "Moderate thunderstorm",
        iconCode = "11"
    )
    object SlightHailThunderstorm : WeatherType(
        weatherDesc = "Thunderstorm with slight hail",
        iconCode = "11"
    )
    object HeavyHailThunderstorm : WeatherType(
        weatherDesc = "Thunderstorm with heavy hail",
        iconCode = "11"
    )

    companion object {
        fun fromWMO(code: Int): WeatherType {
            return when (code) {
                0 -> ClearSky
                1 -> MainlyClear
                2 -> PartlyCloudy
                3 -> Overcast
                45 -> Foggy
                48 -> DepositingRimeFog
                51 -> LightDrizzle
                53 -> ModerateDrizzle
                55 -> DenseDrizzle
                56 -> LightFreezingDrizzle
                57 -> DenseFreezingDrizzle
                61 -> SlightRain
                63 -> ModerateRain
                65 -> HeavyRain
                66 -> LightFreezingDrizzle
                67 -> HeavyFreezingRain
                71 -> SlightSnowFall
                73 -> ModerateSnowFall
                75 -> HeavySnowFall
                77 -> SnowGrains
                80 -> SlightRainShowers
                81 -> ModerateRainShowers
                82 -> ViolentRainShowers
                85 -> SlightSnowShowers
                86 -> HeavySnowShowers
                95 -> ModerateThunderstorm
                96 -> SlightHailThunderstorm
                99 -> HeavyHailThunderstorm
                else -> ClearSky
            }
        }
    }
}
