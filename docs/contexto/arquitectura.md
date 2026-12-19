# Arquitectura: PrestApp

App Android nativa en Kotlin + Jetpack Compose con MVVM, apoyada en Firebase (Authentication, Cloud Firestore y Cloud Messaging) como backend.

---

## 1. Stack

| Capa | Tecnología | Versión | Notas |
|---|---|---|---|
| App / Frontend | Android nativo: Kotlin + Jetpack Compose (Material 3) | Kotlin 2.5.0, AGP 9.5.3, Gradle 9.9.4, Compose BOM 2026.12.00, compileSdk 37.1, targetSdk 37, minSdk 24 | Patrón MVVM exigido por la ERS. (docs/fuentes/ers.md#2.4) |
| Backend | Firebase: Authentication, Cloud Firestore, Cloud Messaging | Firebase BOM 35.3.0 | No hay servidor propio. (docs/fuentes/ers.md#2.1) |
| Base de datos | Cloud Firestore (NoSQL, offline persistence) | Servicios gestionados | Fuente de verdad. (RN-030) |
| Pruebas | JUnit 4 (unitarias); Compose UI Test + Espresso (instrumentadas) | | Propuesta en la sección 8. |
| Infraestructura | Firebase + distribución Android (Play Console / APK) | GitHub Actions (`.github/workflows/ci.yml`) | Ver `docs/infra/estructura.md`. |
| Observabilidad | `[POR CONFIRMAR]` | | La ERS no define herramientas de observabilidad. |

- **Mínimo soportado:** Android 7.0 (API 24). (RNF-015)
- **Paquete / applicationId acordado:** `com.prestapp.app`.
- **Idiomas:** español inicial, inglés segundo. (RNF-016, RNF-017)

## 2. Estilo y capas

- **Estilo:** MVVM por capas (presentación → dominio → datos), monolito de una sola app Android.
- **Capas principales:**
  1. **Presentación (UI)** → pantallas Compose, estado de UI y `ViewModel`. No conoce Firebase.
  2. **Dominio** → modelos, reglas de negocio, interfaces de repositorio y casos de uso. Kotlin puro, sin Android ni Firebase.
  3. **Datos** → implementación de repositorios, datasources de Firebase (Auth, Firestore, FCM) y mapeos.
  4. **Core / DI** → tema, navegación, utilidades, manejo de errores y contenedor de dependencias.

> Regla de dependencia: `UI → ViewModel → Dominio ← Datos`. El dominio no depende de nadie.

## 3. Módulos y límites

| Módulo (paquete) | Responsabilidad | Qué NO hace |
|---|---|---|
| `core` | Tema Material 3, navegación, resultados/errores comunes, utilidades, configuración regional. | No contiene lógica de negocio ni acceso a Firebase. |
| `domain` | Modelos (`Usuario`, `Contacto`, `SolicitudContacto`, `Prestamo`, `EstadoPrestamo`, `Moneda`, `Notificacion`), reglas de transición, interfaces de repositorio y casos de uso por CU. | No importa Android, Firebase ni Compose. |
| `data` | Implementaciones de repositorios, datasources de Firebase, mapeos y manejo de errores de red. | No conoce ViewModels ni pantallas. |
| `presentation` | Pantallas Compose y ViewModels por funcionalidad: autenticación, inicio, contactos, préstamos, pagos, historial, perfil y notificaciones. | No accede directamente a Firestore. |
| `di` | Contenedor de dependencias manual en `di/ContenedorDependencias.kt`. | No contiene lógica. |

## 4. Reglas de dependencia

- La UI no accede a Firestore ni a Firebase directamente: siempre pasa por un ViewModel y un caso de uso.
- Los ViewModels no conocen clases de Firebase; trabajan con modelos de dominio.
- El dominio es Kotlin puro y no importa `android.*` ni `com.google.firebase.*`.
- Los repositorios exponen interfaces en dominio; la implementación vive en datos.
- Una funcionalidad no importa internals de otra; se comparte lo que esté en `core` o `domain`.
- Los modelos de Firestore no se exponen a la UI: se mapean a modelos de dominio.
- No se agrega Room: Firestore ya provee persistencia offline (ver ADR-0004).

## 5. Convenciones

| Aspecto | Convención |
|---|---|
| Nombres del dominio | Español (`registrarPrestamo`, `EstadoPrestamo`) |
| Sufijos técnicos | Inglés (`ViewModel`, `Repository`, `DataSource`, `Screen`) |
| Modelos | `data class` inmutables |
| Estado de UI | `StateFlow` con un `UiState` sellado por pantalla |
| Errores | Resultado sellado (`Resultado`) mapeado a mensajes de usuario |
| Validación | Funciones del dominio reutilizables (monto, transiciones, roles) |
| Inyección | Manual: contenedor en `di/ContenedorDependencias.kt` (sin Hilt) |
| Logging | Logging de Android estructurado; nunca `System.out` ni `print` |
| Fechas | Timestamps UTC generados por el sistema (servidor), nunca por el usuario |
| Dinero | Entero en centavos de USD para evitar errores de punto flotante (ver ADR-0006) |
| Recursos visibles | Todos los textos en `strings.xml` (es/en), nunca cadenas fijas en la lógica |
| Configuración | `google-services.json` y `local.properties` locales, ignorados por Git |

## 6. Datos

| Aspecto | Decisión |
|---|---|
| Modelo | Documentado en `docs/db/estructura.md` |
| Migraciones | No aplica: Firestore es schemaless. Los cambios de esquema se versionan en la documentación y en las reglas. |
| Esquema | Validado por reglas de seguridad y por el dominio de la app, no por un motor relacional |
| Entornos | `dev` y `prod` con proyectos Firebase separados (`[POR CONFIRMAR]`) |
| Datos de catálogo | No aplica por ahora |
| Offline | Persistencia de Firestore habilitada; solo consulta sin conexión (RN-033) |

## 7. API

No existe una API REST propia: la app consume los SDK de Firebase.

| Aspecto | Decisión |
|---|---|
| Estilo | SDK de Firebase (Auth, Firestore, FCM) |
| Contrato | Colecciones y campos documentados en `docs/db/estructura.md` |
| Versionado | Reglas de seguridad en `firestore.rules` (raíz del repositorio, versionado en Git); esquema de datos en `docs/db/estructura.md` |
| Errores | Se mapean los códigos de Firebase a mensajes claros en español/inglés |
| Seguridad | Reglas de Firestore + Firebase Authentication; ver `docs/db/reglas-seguridad.md` |
| Roles | Prestamista y deudor, determinados por los campos del préstamo |

## 8. Pruebas

| Nivel | Herramientas | Qué prueba |
|---|---|---|
| Unitaria | JUnit + fakes propios | Reglas de monto, transiciones de estado, permisos por rol, inmutabilidad |
| Repositorios | Firestore Emulator (`[POR CONFIRMAR]` herramientas) | Consultas, reglas de acceso y persistencia |
| UI / Componente | Compose Testing | Estados de pantalla y acciones habilitadas por estado |
| Integración / E2E | `[POR DEFINIR]` | Flujos críticos: registro, crear préstamo, aceptar, reportar pago y confirmar |
| Cobertura mínima | `[POR DEFINIR]` | |

## 9. Despliegue

| Aspecto | Decisión |
|---|---|
| Contenedores | No aplica |
| CI/CD | GitHub Actions (`[POR CONFIRMAR]`) |
| Entornos | Firebase `dev` → producción; APK/AAB de prueba → Play Console |
| Puertos | No aplica |
| Observabilidad | `[POR CONFIRMAR]` |
| Healthchecks | No aplica |

## 10. Decisiones (ADRs)

- [ADR-0001: Registro de decisiones](decisiones/ADR-0001-registro-de-decisiones.md)
- [ADR-0002: Firebase como backend](decisiones/ADR-0002-firebase-como-backend.md)
- [ADR-0003: MVVM por capas](decisiones/ADR-0003-mvvm-por-capas.md)
- [ADR-0004: Offline con persistencia de Firestore](decisiones/ADR-0004-offline-con-firestore.md)
- [ADR-0005: Ciclo de vida del préstamo](decisiones/ADR-0005-ciclo-de-vida-prestamo.md)
- [ADR-0006: Montos en centavos de USD](decisiones/ADR-0006-montos-en-centavos.md)
- [ADR-0007: Seguridad y privacidad en Firestore](decisiones/ADR-0007-seguridad-privacidad-firestore.md)
- [ADR-0008: Internacionalización es/en](decisiones/ADR-0008-internacionalizacion.md)

## 11. Cómo describir algo nuevo (Instrucciones para la IA)

**Nueva pieza técnica:**
- Capa donde vive y responsabilidad única.
- Entradas (request, parámetros, dependencias) y salidas (response, eventos, efectos).
- Dependencias permitidas (qué importa, qué NO importa).
- Archivos exactos que se crean o modifican.
- Prueba que la cubre (nivel, herramienta, caso).

**Nuevo patrón o regla:**
- Se registra en esta sección o en la que corresponda.
- Se crea un ADR en `decisiones/ADR-NNN.md`.

**Cambio de regla existente:**
- Se actualiza este documento.
- Se actualiza `AGENTS.md` si afecta a la IA.
- Se crea ADR si es decisión arquitectónica.

**Principios:**
- No se agregan dependencias ni capas sin acordarlo en el issue.
- Reutiliza lo que existe antes de crear.
- Cita la decisión o convención que aplica.

## 12. Documentos por área

- `docs/android/estructura.md`, `ejecucion.md`, `errores-comunes.md`
- `docs/db/estructura.md`, `reglas-seguridad.md`, `ejecucion.md`, `errores-comunes.md`
- `docs/infra/estructura.md`, `ejecucion.md`, `errores-comunes.md`
