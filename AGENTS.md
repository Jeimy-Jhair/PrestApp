# PrestApp

Aplicación Android para registrar y dar seguimiento a préstamos de dinero entre personas de confianza, sin depender de registros escritos o mentales.

## Stack

- App: Android nativo con Kotlin + Jetpack Compose (Material 3), patrón MVVM.
- Back: Firebase Authentication, Cloud Firestore y Firebase Cloud Messaging.
- Base de datos: Cloud Firestore (fuente de verdad, con persistencia offline).
- Pruebas: JUnit 4 (unitarias) y Compose UI Test + Espresso (instrumentadas); comandos en `docs/android/ejecucion.md`.
- Mínimo soportado: Android 7.0 (API 24). Paquete: `com.prestapp.app`.

La descripción completa está en `docs/contexto/arquitectura.md`.

## Comandos

- Verificar antes de terminar: `.\gradlew.bat assembleDebug testDebugUnitTest lint`.
- Pruebas: `.\gradlew.bat testDebugUnitTest`.
- Instrumentadas (si aplica): `.\gradlew.bat connectedDebugAndroidTest`.
- Ejecutar la app: abrir en Android Studio o `.\gradlew.bat installDebug` con dispositivo o emulador.

El detalle está en `docs/android/ejecucion.md`.

## Mapa

- `docs/` → documentación del proyecto.
- `docs/fuentes/` → documentación original (idea, ERS y casos de uso); no se edita.
- `docs/contexto/` → proyecto, arquitectura y matriz de trazabilidad.
- `docs/scrum/` → plan de transición a Scrum y artefactos de sprint.
- `docs/android/`, `docs/db/`, `docs/infra/` → documentación por área.
- `.github/` → plantillas de issues y Pull Requests.
- Código de la app → `app/` (proyecto Android creado).

## Reglas no negociables

- Escribe solo lo necesario para el issue.
- Sin comentarios en el código, salvo Javadoc o documentación exigida.
- Sin código muerto: imports, variables, métodos, código comentado, `TODO`, `console.log` ni `System.out`.
- No agregues dependencias ni cambies archivos que el issue no pide.
- Nombres del dominio en español; sufijos técnicos en inglés (`Controller`, `Service`, `Repository`, `Request`, `Response`).
- Reutiliza lo que ya existe antes de crear algo nuevo.
- Si una prueba falla, corrige el código, no la prueba.
- Sin firmas ni menciones de IA en commits, PRs, issues, código ni documentación.

## Dónde está el resto

- Proyecto y dominio: `docs/contexto/proyecto.md`
- Arquitectura: `docs/contexto/arquitectura.md`
- Trazabilidad RF ↔ CU ↔ RN: `docs/contexto/matriz-trazabilidad.md`
- Reglas de trabajo: `docs/reglas/`
- Estructura por área: `docs/android/`, `docs/db/`, `docs/infra/`
- Documentación existente: `docs/fuentes/`
