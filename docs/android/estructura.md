# Android: estructura

Estructura acordada para la app Android de PrestApp. **Todavía no existe el proyecto Gradle en el repositorio**; este documento es la referencia para crearlo.

## Stack

- Kotlin + Jetpack Compose (Material 3), MVVM.
- Firebase Authentication, Cloud Firestore y Firebase Cloud Messaging.
- Mínimo Android 7.0 (API 24). Paquete `com.prestapp.app`.

## Estructura de paquetes propuesta

```text
app/src/main/java/com/prestapp/app/
├── PrestApp.kt                 Application
├── MainActivity.kt
├── core/
│   ├── navegacion/             rutas y NavHost
│   ├── ui/                     tema, componentes compartidos
│   ├── resultado/              Resultado y errores de dominio
│   └── util/                   fechas, dinero, validadores
├── domain/
│   ├── modelo/                 Usuario, Contacto, SolicitudContacto,
│   │                           Prestamo, EstadoPrestamo, Moneda, Notificacion
│   ├── repositorio/            interfaces
│   └── caso/                   casos de uso por CU
├── data/
│   ├── firebase/               AuthDataSource, FirestoreDataSource, FcmDataSource
│   ├── repositorio/            implementaciones
│   └── mapper/                 documento Firestore ↔ modelo de dominio
├── presentation/
│   ├── autenticacion/          CU-01 a CU-06 (UI-01)
│   ├── inicio/                 UI-02
│   ├── contactos/              CU-07 y CU-08 (UI-08)
│   ├── prestamos/              CU-09 a CU-13 (UI-03, UI-04, UI-05)
│   ├── pagos/                  CU-14 y CU-15 (UI-06)
│   ├── historial/              CU-16 (UI-07)
│   ├── perfil/                 CU-04 (UI-09)
│   └── notificaciones/         CU-19
└── di/                         contenedor de dependencias
```

## Pantallas de la ERS y su ubicación

| ID | Pantalla | Paquete / pantalla |
|---|---|---|
| UI-01 | Inicio de sesión | `presentation/autenticacion/InicioSesionScreen` |
| UI-02 | Inicio | `presentation/inicio/InicioScreen` |
| UI-03 | Nuevo préstamo | `presentation/prestamos/NuevoPrestamoScreen` |
| UI-04 | Préstamos que hice | `presentation/prestamos/PrestamosQueHiceScreen` |
| UI-05 | Préstamos que debo | `presentation/prestamos/PrestamosQueDeboScreen` |
| UI-06 | Confirmaciones | `presentation/pagos/ConfirmacionesScreen` |
| UI-07 | Historial | `presentation/historial/HistorialScreen` |
| UI-08 | Contactos | `presentation/contactos/ContactosScreen` |
| UI-09 | Perfil | `presentation/perfil/PerfilScreen` |

Además existen pantallas de registro, recuperación y cambio de contraseña dentro de `presentation/autenticacion/`.

## Convenciones

- Una pantalla = un `Screen` Compose + un `ViewModel` con `UiState`.
- Los nombres del dominio van en español; los sufijos técnicos en inglés (`ViewModel`, `Repository`, `DataSource`).
- No se accede a Firebase desde la UI ni desde el ViewModel.
- Todos los textos visibles van en `res/values/strings.xml` (`es`) y `res/values-en/strings.xml` (`en`).
- Sin comentarios en el código, salvo KDoc cuando aporte.

## Qué NO incluye

- Room u otra base local: la persistencia offline la da Firestore (ADR-0004).
- API REST propia.
- Pagos parciales, intereses, vencimientos, múltiples monedas o evidencia de pago.
