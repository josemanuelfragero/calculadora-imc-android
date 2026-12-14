# Calculadora de IMC · Android

App Android para calcular el **Índice de Masa Corporal (IMC)**, desarrollada en **Kotlin** con **Jetpack Compose**.

## Funcionalidades

- Selección de sexo (hombre / mujer).
- Selector de altura con deslizador (en centímetros).
- Contadores de peso y edad.
- Pantalla de resultado con el valor del IMC, su categoría (bajo peso, normal, sobrepeso u obesidad) y un color y una descripción según el resultado.
- Navegación entre pantallas: menú → calculadora → resultado.

## Tecnologías

- Kotlin
- Jetpack Compose y Material 3
- Navigation 3 con rutas tipadas (`kotlinx.serialization`)
- Android Studio

## Estructura del proyecto

```
app/src/main/java/com/example/practicaandroid/
├── MainActivity.kt          # Punto de entrada de la app
├── features/
│   ├── AppNavigation.kt     # Navegación entre pantallas
│   ├── Routes.kt            # Rutas de la app
│   ├── MenuScreen.kt        # Pantalla de inicio
│   └── imc/
│       ├── ImcScreen.kt         # Pantalla de cálculo
│       ├── ImcResultScreen.kt   # Pantalla de resultado
│       └── composable/          # Componentes reutilizables (sexo, altura, contadores)
└── ui/theme/                # Colores, tipografía y tema
```

## Cómo ejecutarla

1. Clona el repositorio:
   ```
   git clone https://github.com/josemanuelfragero/calculadora-imc-android.git
   ```
2. Ábrelo con Android Studio.
3. Espera a que Gradle sincronice y pulsa **Run** en un emulador o en un móvil.

## Próximas mejoras

- Guardar el historial de mediciones en una base de datos local (Room).
- Conectar la app con una API REST propia para sincronizar los datos.

## Autor

**José Manuel Fragero Tomás** · Estudiante de Desarrollo de Aplicaciones Multiplataforma (DAM)

> El resultado es orientativo y no sustituye la opinión de un profesional sanitario.
