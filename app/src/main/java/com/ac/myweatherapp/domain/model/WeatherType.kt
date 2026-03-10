package com.ac.myweatherapp.domain.model

sealed class WeatherType(
    val weatherDesc: String,
    val iconUrl: String
) {
    object ClearSky : WeatherType(
        weatherDesc = "Clear sky",
        iconUrl = "https://openweathermap.org/img/wn/01d@2x.png"
    )
    object MainlyClear : WeatherType(
        weatherDesc = "Mainly clear",
        iconUrl = "https://openweathermap.org/img/wn/02d@2x.png"
    )
    object PartlyCloudy : WeatherType(
        weatherDesc = "Partly cloudy",
        iconUrl = "https://openweathermap.org/img/wn/03d@2x.png"
    )
    object Overcast : WeatherType(
        weatherDesc = "Overcast",
        iconUrl = "https://openweathermap.org/img/wn/04d@2x.png"
    )
    object Foggy : WeatherType(
        weatherDesc = "Foggy",
        iconUrl = "https://openweathermap.org/img/wn/50d@2x.png"
    )
    object DepositingRimeFog : WeatherType(
        weatherDesc = "Depositing rime fog",
        iconUrl = "https://openweathermap.org/img/wn/50d@2x.png"
    )
    object LightDrizzle : WeatherType(
        weatherDesc = "Light drizzle",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object ModerateDrizzle : WeatherType(
        weatherDesc = "Moderate drizzle",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object DenseDrizzle : WeatherType(
        weatherDesc = "Dense drizzle",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object LightFreezingDrizzle : WeatherType(
        weatherDesc = "Slight freezing drizzle",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object DenseFreezingDrizzle : WeatherType(
        weatherDesc = "Dense freezing drizzle",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object SlightRain : WeatherType(
        weatherDesc = "Slight rain",
        iconUrl = "https://openweathermap.org/img/wn/10d@2x.png"
    )
    object ModerateRain : WeatherType(
        weatherDesc = "Moderate rain",
        iconUrl = "https://openweathermap.org/img/wn/10d@2x.png"
    )
    object HeavyRain : WeatherType(
        weatherDesc = "Heavy rain",
        iconUrl = "https://openweathermap.org/img/wn/10d@2x.png"
    )
    object HeavyFreezingRain : WeatherType(
        weatherDesc = "Heavy freezing rain",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object SlightSnowFall : WeatherType(
        weatherDesc = "Slight snow fall",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object ModerateSnowFall : WeatherType(
        weatherDesc = "Moderate snow fall",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object HeavySnowFall : WeatherType(
        weatherDesc = "Heavy snow fall",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object SnowGrains : WeatherType(
        weatherDesc = "Snow grains",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object SlightRainShowers : WeatherType(
        weatherDesc = "Slight rain showers",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object ModerateRainShowers : WeatherType(
        weatherDesc = "Moderate rain showers",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object ViolentRainShowers : WeatherType(
        weatherDesc = "Violent rain showers",
        iconUrl = "https://openweathermap.org/img/wn/09d@2x.png"
    )
    object SlightSnowShowers : WeatherType(
        weatherDesc = "Slight snow showers",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object HeavySnowShowers : WeatherType(
        weatherDesc = "Heavy snow showers",
        iconUrl = "https://openweathermap.org/img/wn/13d@2x.png"
    )
    object ModerateThunderstorm : WeatherType(
        weatherDesc = "Moderate thunderstorm",
        iconUrl = "https://openweathermap.org/img/wn/11d@2x.png"
    )
    object SlightHailThunderstorm : WeatherType(
        weatherDesc = "Thunderstorm with slight hail",
        iconUrl = "https://openweathermap.org/img/wn/11d@2x.png"
    )
    object HeavyHailThunderstorm : WeatherType(
        weatherDesc = "Thunderstorm with heavy hail",
        iconUrl = "https://openweathermap.org/img/wn/11d@2x.png"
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
