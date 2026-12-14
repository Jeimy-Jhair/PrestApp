# Android: ejecución

Cómo compilar y ejecutar PrestApp en Android. El proyecto Gradle vive en la raíz del repositorio (módulo `app`).

## Prerrequisitos

| Herramienta | Versión | Nota |
|---|---|---|
| Android Studio | Reciente | Incluye Android SDK y emulador |
| JDK | 17 o 21 | Android Gradle Plugin no soporta JDK 25. En este equipo el JDK por defecto es el 25: define `JAVA_HOME` con el 21 o configura el Gradle JDK en Android Studio |
| Android SDK | compileSdk 37.1, mínimo API 24 | AGP descarga la plataforma que falte si la licencia está aceptada |
| Firebase | Proyecto creado | Ver `docs/infra/ejecucion.md` |

## Pasos

1. Copiar `google-services.json` a `app/` (no se versiona).
2. Configurar `local.properties` con la ruta del SDK (`sdk.dir=...`).
3. Abrir el proyecto en Android Studio o compilar por consola.

## Comandos

En Windows (PowerShell):

```powershell
.\gradlew.bat assembleDebug            # compilar APK de depuración
.\gradlew.bat testDebugUnitTest        # pruebas unitarias
.\gradlew.bat lint                    # análisis estático
.\gradlew.bat connectedDebugAndroidTest  # pruebas de UI con emulador (si aplica)
```

En bash (macOS, Linux o Git Bash) se usa `./gradlew` con las mismas tareas.

Verificar antes de terminar: `assembleDebug testDebugUnitTest lint` en una sola ejecución.

## Ejecutar en el dispositivo

1. Conectar el teléfono con depuración USB o iniciar el emulador (API 24+).
2. Ejecutar la configuración `app` desde Android Studio o `.\gradlew.bat installDebug`.

## Configuración de Firebase

La app necesita Auth (correo/contraseña), Firestore y FCM habilitados. Seguir `docs/infra/ejecucion.md`.
