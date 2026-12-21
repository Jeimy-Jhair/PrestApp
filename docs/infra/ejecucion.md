# Infraestructura: ejecución

Pasos para preparar Firebase y distribuir PrestApp.

## 1. Proyecto Firebase

1. Crear el proyecto en la consola de Firebase (nombre sugerido `prestapp-dev`).
2. Registrar la app Android con paquete `com.prestapp.app`.
3. Descargar `google-services.json` y colocarlo en `app/`.

## 2. Servicios

| Servicio | Acción |
|---|---|
| Authentication | Habilitar correo/contraseña |
| Firestore | Crear base de datos y desplegar reglas e índices |
| Cloud Messaging | Verificar que esté habilitado; definir quién envía las notificaciones |
| App Check (opcional) | `[POR CONFIRMAR]` si se habilita |

El detalle de Firestore está en `docs/db/ejecucion.md`.

## 3. Backend de notificaciones

`[POR CONFIRMAR]` — Enviar push de forma segura requiere una cuenta de servicio (Cloud Functions u otro backend). La clave nunca va en la app. Si no se implementa en el MVP, las notificaciones quedan limitadas a las que genere el sistema operativo y se documenta la limitación.

## 4. Compilar y firmar

```powershell
./gradlew assembleDebug     # APK de prueba
./gradlew bundleRelease     # AAB de producción (requiere keystore)
```

La clave de firma se guarda fuera del repositorio y se documenta su ubicación local.

## 5. Publicación

1. Crear la app en Play Console (paquete `com.prestapp.app`).
2. Completar ficha, política de privacidad y clasificación.
3. Subir el AAB a la pista interna.
4. Probar con usuarios reales (la idea propone dos usuarios).
5. Promover a producción.

## 6. Integración continua

El flujo de GitHub Actions está en `.github/workflows/ci.yml` y se ejecuta en cada Pull Request y push a `main` y `develop`:

- Configura JDK 21 (Temurin) y Gradle.
- Prepara `app/google-services.json` desde el secreto `GOOGLE_SERVICES_JSON`; si no está disponible usa `app/google-services.ci.json`.
- Ejecuta `./gradlew assembleDebug testDebugUnitTest lint`.
