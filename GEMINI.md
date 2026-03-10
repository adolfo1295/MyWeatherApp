# Instrucciones del Proyecto (GEMINI.md)

**Aplicacion del clima**
En este proyecto crearemos una aplicacion sencilla del clima, donde mostraremos datos del dia y ciudad actual, siguiendo las mejores practicas para aplicaciones de este estilo,
**API A UTILIZAR** Vamos a utlizar open meteo, sigue esta documentacion: https://open-meteo.com/en/docs

1. **OBLIGATORIO:** Seguir rigurosamente el estilo de código oficial de Kotlin y las mejores prácticas de Jetpack Compose.
2. **OBLIGATORIO:** Todos los componentes de la interfaz de usuario (UI) deben implementarse exclusivamente con Jetpack Compose.
3. **OBLIGATORIO:** Aplicar la arquitectura recomendada para las aplicaciones de Android Modernas, siguiendo el Clean architecture, MVVM y MVI, ademas de Repository Pattern.
4. **OBLIGATORIO:** Después de cada cambio importante o al finalizar una tarea, realizar un check de compilación para asegurar que el proyecto no tiene errores.
5. **OBLIGATORIO:** Para los iconos del clima, utilizar una fuente externa confiable (como OpenWeatherMap) mapeando los códigos WMO, asegurando una carga eficiente y asíncrona mediante Coil, siguiendo las mejores prácticas de las apps de clima modernas.
6. Para empezar vamos a hacer la aplicacion de un solo modulo, pero siguiendo las mejores practicas para despues realizar una app multimodulo
7. Como stack tecnologico usaremos: Jetpack Compose y kotlin, Retrofit y Serialziation para api calls, Navigation 3 (la de NavDisplay), Material 3. Usa las versiones estables recomendadas