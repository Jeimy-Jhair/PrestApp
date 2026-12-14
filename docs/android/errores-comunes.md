# Android: errores comunes

## `google-services.json` no encontrado

**Causa:** el archivo no está en `app/` o el plugin `com.google.gms.google-services` no está aplicado.
**Solución:** descargarlo del proyecto Firebase (ver `docs/infra/ejecucion.md`) y colocarlo en `app/`. Nunca subirlo al repositorio.

## `SDK location not found`

**Causa:** falta `local.properties` o la variable `ANDROID_HOME`.
**Solución:** crear `local.properties` con `sdk.dir=C\:\\ruta\\al\\Android\\Sdk` o definir `ANDROID_HOME`.

## Error de versión de JDK al compilar

**Causa:** JDK incompatible con Android Gradle Plugin. Hoy el equipo tiene JDK 25.
**Solución:** configurar JDK 17 o 21 en Android Studio (`Settings → Build Tools → Gradle → JDK`) y en `JAVA_HOME`.

## `PERMISSION_DENIED` al leer o escribir en Firestore

**Causa:** reglas de seguridad de Firestore o usuario no autenticado.
**Solución:** revisar la sesión activa y las reglas en `docs/db/reglas-seguridad.md`.

## Los datos no aparecen sin conexión

**Causa:** persistencia offline deshabilitada o información nunca sincronizada.
**Solución:** habilitar la persistencia de Firestore y recordar que sin conexión solo se consulta lo previamente sincronizado (RN-033).

## La notificación no llega

**Causa:** FCM mal configurado, token ausente o notificaciones del dispositivo deshabilitadas.
**Solución:** verificar la configuración en `docs/infra`, el token del usuario y los permisos de notificación de Android 13+. La notificación no es la fuente de verdad: el estado del préstamo se consulta en Firestore (RF-042).

## Emulador no inicia

**Causa:** recursos insuficientes o virtualización deshabilitada.
**Solución:** cerrar procesos pesados, habilitar virtualización en la BIOS o usar un dispositivo físico.

## `Filename too long` en Windows

**Solución:** `git config --global core.longpaths true` y clonar fuera de OneDrive.
