# Guía: Adaptar la plantilla al stack del proyecto

Esta guía explica cómo agregar la configuración específica del stack una vez definido en `docs/contexto/arquitectura.md`. Está adaptada a Android + Firebase; ajusta nombres y comandos si el proyecto cambia de stack.

## 1. Documentos de área

Crea los documentos correspondientes al stack en `docs/`:

| Área | Documentos a crear |
|---|---|
| Android (Kotlin + Compose) | `docs/android/estructura.md`, `ejecucion.md`, `errores-comunes.md` |
| Base de datos (Firestore) | `docs/db/estructura.md`, `reglas-seguridad.md`, `ejecucion.md`, `errores-comunes.md` |
| Infraestructura (Firebase, CI) | `docs/infra/estructura.md`, `ejecucion.md`, `errores-comunes.md` |

## 2. Estructura de carpetas de código

Crea la estructura según la arquitectura definida en `docs/android/estructura.md`:

```text
app/
├── src/main/java/com/<proyecto>/
│   ├── MainActivity.kt
│   ├── core/            # navegación, tema, utilidades y Resultado
│   ├── domain/          # modelo, repositorio (contratos) y casos de uso
│   ├── data/            # Firebase, repositorios y mappers
│   ├── presentation/    # pantallas Compose + ViewModel por feature
│   └── di/
├── src/test/            # pruebas unitarias
├── src/androidTest/     # pruebas de UI
└── build.gradle.kts
```

No se versionan `google-services.json` ni `local.properties`.

## 3. GitHub Actions (CI)

Crea `.github/workflows/ci.yml` basado en el stack:

```yaml
name: Android CI
on:
  pull_request:
    branches: [main, develop]
  push:
    branches: [main, develop]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: "17"
      - uses: gradle/actions/setup-gradle@v4
      - run: ./gradlew assembleDebug testDebugUnitTest lint
```

> **Importante:** Si usas `paths:` en workflows requeridos, agrega un job `ci` que siempre corra (aunque sea `echo "ok"`) para evitar que los checks se queden en "Expected" y bloqueen el merge cuando el PR no toca esa carpeta.

## 4. Dependabot

Crea `.github/dependabot.yml` cuando exista el proyecto Gradle:

```yaml
version: 2
updates:
  - package-ecosystem: "gradle"
    directory: "/"
    schedule:
      interval: "weekly"
  - package-ecosystem: "github-actions"
    directory: "/"
    schedule:
      interval: "weekly"
```

## 5. Firebase

Configura el proyecto de Firebase que sirve de backend:

- Authentication con correo y contraseña.
- Cloud Firestore con persistencia offline.
- Cloud Messaging para notificaciones.
- `google-services.json` en `app/` (no se versiona).
- Reglas de seguridad documentadas en `docs/db/reglas-seguridad.md`.
- Emuladores de Firebase para pruebas locales (`firebase emulators:start`), si aplica.

Los pasos detallados están en `docs/infra/ejecucion.md`.

## 6. Verificación local

Actualiza `docs/android/ejecucion.md` con los comandos exactos:

```markdown
## Comandos de verificación

- Compilar: `./gradlew assembleDebug`
- Verificar (antes de terminar): `./gradlew assembleDebug testDebugUnitTest lint`
- Pruebas: `./gradlew testDebugUnitTest`
- Instrumentadas (si aplica): `./gradlew connectedDebugAndroidTest`
```

Y actualiza `AGENTS.md` con esos mismos comandos.

## 7. Primer issue técnico

Crea una tarea (`TAREA:`) para:

- Configurar el esqueleto del proyecto Android
- Configurar el proyecto de Firebase (Auth, Firestore, FCM)
- Agregar el workflow de CI
- Configurar Dependabot
- Verificar que el CI pasa en verde

Después, el primer caso de uso funcional.

---

*Esta guía se usa una vez por proyecto. Después, la arquitectura documentada en `arquitectura.md` es la fuente de verdad.*
