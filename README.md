# HelpApp - Gestión de Servicios del Hogar

HelpApp es una aplicación Android moderna diseñada para facilitar la reserva y gestión de servicios para el hogar (Gasfitería, Limpieza, Jardinería, etc.). La aplicación permite a los usuarios explorar servicios, agendar citas con lógica de precios dinámica y mantener un historial detallado de sus solicitudes.

## 🚀 Funcionalidades

- **Pantalla de Bienvenida (Splash):** Animación de entrada con redirección automática.
- **Catálogo Dinámico:** Visualización de servicios mediante un diccionario centralizado.
- **Reserva de Servicios:**
    - Selección de fecha mediante `DatePicker` (validado para fechas futuras).
    - Selección de hora mediante `TimePicker`.
    - **Lógica de Negocio:** Recargo automático del 15% para servicios programados después de las 19:00 hrs.
- **Persistencia Local:** Almacenamiento de reservas mediante **Room Database**.
- **Historial de Servicios:** Vista organizada por pestañas (Tabs) entre "Servicios Agendados" y "Servicios Realizados".
- **Resumen de Reserva:** Confirmación visual de todos los detalles y costos antes de finalizar.
- **Interfaz Moderna:** Uso de Material 3, FlowRow para layouts adaptables y TopBars dinámicas con transparencia.

## 🛠️ Stack Tecnológico

- **Lenguaje:** [Kotlin](https://kotlinlang.org/) (2.0.21)
- **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Navegación:** [Compose Navigation](https://developer.android.com/jetpack/compose/navigation) (con paso de argumentos).
- **Persistencia:** [Room Database](https://developer.android.com/training/data-storage/room) con **KSP**.
- **Arquitectura:** MVVM (Model-View-ViewModel).
- **Gestión de Estado:** Flow y StateFlow.
- **Inyección de Dependencias:** ViewModelFactories para repositorios.

## 📁 Estructura del Proyecto

```text
com.help.app
├── data
│   ├── local          # Entidades, DAO y Base de Datos (Room)
│   ├── model          # Modelos de datos (Service)
│   └── repository     # Repositorios (ServiceRepository, BookingRepository)
├── navigation         # Configuración de rutas y NavHost
├── presentation
│   ├── composables    # Componentes UI reutilizables (TopBar, Cards, Pickers)
│   └── screens        # Pantallas (Home, Services, Booking, Summary, History)
└── ui.theme           # Configuración de colores y tipografía Material 3
```

## ⚙️ Configuración del Entorno

1.  **Android Studio:** Ladybug o superior.
2.  **SDK:** CompileSdk 36, TargetSdk 36.
3.  **Gradle:** Version Catalog (`libs.versions.toml`) habilitado.

## 📝 Notas de Implementación

- La aplicación utiliza **KSP** en lugar de Kapt para la generación de código de Room, optimizando los tiempos de compilación con Kotlin 2.0.
- Se ha incluido un ajuste en `gradle.properties` (`android.disallowKotlinSourceSets=false`) para asegurar la compatibilidad de KSP con el nuevo compilador de Kotlin.
