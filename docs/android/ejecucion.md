# Android: ejecución

Cómo compilar y ejecutar PrestApp en Android. **Aún no existe el proyecto Gradle**, por lo que los comandos están marcados como pendientes de crear.

## Prerrequisitos

| Herramienta | Versión | Nota |
|---|---|---|
| Android Studio | Reciente | Incluye Android SDK y emulador |
| JDK | 17 o 21 | Android Gradle Plugin no soporta JDK 25, que es el instalado hoy en el equipo |
| Android SDK | API 24 mínimo | Instalar la plataforma objetivo cuando se defina |
| Firebase | Proyecto creado | Ver `docs/infra/ejecucion.md` |

## Pasos

1. Crear el proyecto Android (Fase de implementación) con el paquete `com.prestapp.app`.
2. Copiar `google-services.json` a `app/` (no se versiona).
3. Configurar `local.properties` con la ruta del SDK (`sdk.dir=...`).
4. Abrir el proyecto en Android Studio o compilar por consola.

## Comandos previstos

Cuando exista el proyecto Gradle:

```powershell
./gradlew assembleDebug        # compilar APK de depuración
./gradlew testDebugUnitTest    # pruebas unitarias
./gradlew lint                 # análisis estático
./gradlew connectedDebugAndroidTest  # pruebas de UI con emulador (si aplica)
```

> Estos comandos son una propuesta. Se confirman al crear el proyecto y se actualizan en `AGENTS.md`.

## Ejecutar en el dispositivo

1. Conectar el teléfono con depuración USB o iniciar el emulador (API 24+).
2. Ejecutar la configuración `app` desde Android Studio o `./gradlew installDebug`.

## Configuración de Firebase

La app necesita Auth (correo/contraseña), Firestore y FCM habilitados. Seguir `docs/infra/ejecucion.md`.
