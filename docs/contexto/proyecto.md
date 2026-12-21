# Proyecto: PrestApp

Aplicación Android para registrar y dar seguimiento a préstamos de dinero entre personas de confianza, sin depender de registros escritos o mentales.

---

## 1. Identidad

| Campo | Valor |
|---|---|
| **Nombre** | `PrestApp` (la idea inicial la llama "Aplicación Cobransas"; se adopta **PrestApp** como nombre oficial) |
| **Propósito** | Gestionar préstamos personales de dinero entre usuarios que mantienen una relación de contacto aceptada mutuamente, registrando el ciclo de vida completo (creación, aceptación, reporte de pago y confirmación) y conservando un historial permanente. (docs/fuentes/ers.md#1.1, #1.2) |
| **Alcance actual** | Aplicación móvil Android con autenticación por correo y contraseña, perfil de usuario, gestión de contactos, préstamos, reporte y confirmación de pagos, historial, notificaciones push y consulta offline de información previamente sincronizada. (docs/fuentes/ers.md#1.2, #2.1) |
| **Fuera de alcance** | Transferencia real de dinero, pagos parciales, intereses, fechas de vencimiento, manejo de varias monedas, evidencia o comprobantes de pago, acceso a contactos nativos, cámara, micrófono, galería, GPS o Bluetooth. (docs/fuentes/ers.md#1.2, #2.4, RN-013, RN-014, RN-015) |
| **Estado** | En desarrollo. App Android creada en `app/` (paquete `com.prestapp.app`) e integrada con Firebase (Authentication, Firestore y FCM); CI en GitHub Actions. |
| **Versión** | ERS 1.0 (docs/fuentes/ers.md) |

## 2. Usuarios y Actores

| Actor | Descripción | Roles / Permisos |
|---|---|---|
| Usuario no registrado | Persona que aún no posee cuenta. | Puede registrarse, iniciar sesión y recuperar contraseña. (docs/fuentes/ers.md#3.2) |
| Usuario registrado | Persona con cuenta activa y sesión iniciada. Es el único tipo de usuario del sistema. | Acceso a las funcionalidades protegidas. Dentro de un préstamo asume rol de **prestamista** o **deudor**. (docs/fuentes/ers.md#2.2, RN-001) |
| Firebase Authentication (externo) | Servicio de autenticación. | Registro, inicio y cierre de sesión, recuperación y cambio de contraseña. |
| Cloud Firestore (externo) | Base de datos NoSQL y fuente de verdad. | Almacena usuarios, contactos, solicitudes, préstamos, estados y notificaciones. (RN-030) |
| Firebase Cloud Messaging (externo) | Servicio de notificaciones push. | Informa eventos relevantes; no determina el estado real de un préstamo. (RF-042) |

> Los roles **prestamista** y **deudor** son funcionales, no actores independientes: un mismo usuario puede asumir ambos según el préstamo. (docs/fuentes/ers.md#4.1.1)

## 3. Dominio

### 3.1 Conceptos principales

| Concepto | Significado | Sinónimos NO usados |
|---|---|---|
| Usuario | Persona registrada y autenticada en PrestApp. | Cliente, cuenta |
| PrestApp ID | Identificador único, visible, permanente y no reutilizable asignado a cada usuario. | ID de usuario, username |
| Nombre mostrado | Nombre visible que representa al usuario en la app; es editable. | Alias, nickname |
| Contacto | Relación mutua entre dos usuarios que aceptaron una solicitud. | Amigo, conexión |
| Solicitud de contacto | Petición enviada por un usuario para establecer contacto con otro. | Invitación, request |
| Préstamo | Registro inmutable de una transacción de dinero entre prestamista y deudor que sigue un ciclo de estados. | Deuda, crédito |
| Estado del préstamo | Situación vigente del préstamo dentro de su ciclo de vida. | Fase, etapa |
| Moneda | Unidad monetaria del préstamo. En el alcance actual solo USD. | Divisa |
| Notificación | Aviso de un evento relevante enviado por FCM. | Push, alerta |
| Historial | Consulta permanente de préstamos que alcanzaron un estado final. No es una entidad aparte. | Registro, log |

### 3.2 Relaciones

Reglas del dominio definidas en la ERS (docs/fuentes/ers.md#2.5):

- **RD-01** Un préstamo involucra siempre a dos usuarios registrados: prestamista y deudor.
- **RD-02** Para crear un préstamo, ambos usuarios deben mantener una relación de contacto aceptada mutuamente.
- **RD-03** Todo préstamo requiere la aceptación del deudor antes de entrar en estado pendiente de pago.
- **RD-04** El pago debe ser reportado por el deudor y confirmado por el prestamista.
- **RD-05** La aplicación registra el estado, pero no verifica la transferencia física del dinero.
- **RD-06** El historial de préstamos es un registro permanente de las transacciones.
- **RD-07** La confianza entre participantes es esencial; el sistema implementa validación mutua.

> La ERS encabeza esta sección diciendo "dominio Sokoban". Es un texto heredado de otra plantilla y no corresponde a PrestApp: las reglas RD-01 a RD-07 sí describen préstamos. Se deja como `[POR CONFIRMAR]` con el equipo si se corrige el documento fuente.

### 3.3 Glosario

| Término | Definición | Fuente |
|---|---|---|
| Prestamista | Usuario que registra un préstamo de dinero hacia otro usuario. | ERS#1.3 |
| Deudor | Usuario que recibe un préstamo y debe devolver el dinero. | ERS#1.3 |
| Contacto | Relación mutua entre dos usuarios que aceptaron una solicitud y pueden interactuar mediante préstamos. | ERS#1.3 |
| MVP | Minimum Viable Product. | ERS#1.3 |
| ERS | Especificación de Requisitos de Software. | ERS#1.3 |
| CU | Caso de uso. | ERS#1.3 |
| RD | Regla del dominio. | ERS#1.3 |
| RN | Regla de negocio. | ERS#3.4 |
| RF / RNF | Requisito funcional / no funcional. | ERS#3.2, #3.3 |

## 4. Reglas de negocio no obvias

La ERS define RN-001 a RN-034 en su sección 3.4 y es la **referencia canónica**. Los casos de uso citan una numeración distinta para algunas reglas; ver la nota al final y `docs/contexto/matriz-trazabilidad.md`.

| Regla | Descripción breve |
|---|---|
| **RN-001** | Para usar las funcionalidades principales se debe estar registrado y autenticado. |
| **RN-002** | Cada usuario tiene un PrestApp ID único, visible, permanente, no modificable ni reutilizable. |
| **RN-003** | Se registran nombre real, apellido real y nombre mostrado. Los dos primeros no se modifican; el nombre mostrado sí. |
| **RN-004** | El correo electrónico es único por cuenta. |
| **RN-005** | Solo pueden establecerse contactos entre usuarios registrados. |
| **RN-006** | La búsqueda de usuarios es por correo exacto o por PrestApp ID exacto. |
| **RN-007** | Una relación de contacto requiere aceptación del receptor. |
| **RN-008** | Los préstamos solo pueden establecerse entre contactos aceptados. |
| **RN-009** | Cada préstamo involucra exactamente a dos participantes; nadie es prestamista y deudor a la vez. |
| **RN-010** | Monto mínimo: USD 0,01. No se permiten cero ni negativos. |
| **RN-011** | La moneda es exclusivamente USD, sin conversión. |
| **RN-012** | Se permiten valores con centavos (hasta dos decimales). |
| **RN-013** | Los préstamos no generan intereses. |
| **RN-014** | Los préstamos no tienen fecha de vencimiento ni cambian de estado por el paso del tiempo. |
| **RN-015** | Cada préstamo se liquida con un único pago; no hay pagos parciales. |
| **RN-016** | El deudor debe aceptar el préstamo antes de pasar a pendiente de pago. |
| **RN-017** | El deudor puede rechazar un préstamo pendiente de aceptación; no podrá aceptarlo después. |
| **RN-018** | El prestamista solo puede cancelar mientras el préstamo está pendiente de aceptación. |
| **RN-019** | Estados: Pendiente de aceptación, Pendiente de pago, Pago reportado / pendiente de confirmación, Pagado, Rechazado, Cancelado. |
| **RN-020** | Solo se permiten las transiciones definidas del diagrama de estados. |
| **RN-021** | Solo pasa a Pagado cuando el prestamista confirma la recepción. |
| **RN-022** | "He pagado" del deudor pasa a Pago reportado / pendiente de confirmación y notifica al prestamista; sin evidencia. |
| **RN-023** | El prestamista confirma sin necesidad de comprobantes ni fotografías. |
| **RN-024** | Datos fundamentales inmutables: prestamista, deudor, monto, moneda, fecha y hora de creación. |
| **RN-025** | Los préstamos no se eliminan físicamente; los finales se conservan en el historial. |
| **RN-026** | El sistema registra automáticamente fechas y horas de los eventos; el usuario no las modifica. |
| **RN-027** | Los estados finales (Pagado, Rechazado, Cancelado) no regresan ni continúan el ciclo. |
| **RN-028** | No se muestran de forma generalizada nombre real, apellido real ni correo; solo lo necesario por funcionalidad. |
| **RN-029** | El PrestApp ID es el identificador principal entre usuarios. |
| **RN-030** | Cloud Firestore es la fuente de verdad; las notificaciones no determinan el estado. |
| **RN-031** | Los cambios de estado deben persistirse en Firestore antes de considerarse válidos. |
| **RN-032** | Las operaciones que modifican información compartida requieren conexión. |
| **RN-033** | Sin conexión solo se consulta información previamente sincronizada (préstamos, historial, contactos). |
| **RN-034** | El ciclo de vida respeta la participación de cada parte: el deudor reporta el pago y el prestamista lo confirma. |

> **Nota de trazabilidad:** los documentos de casos de uso citan RN con numeración que no coincide con la ERS (por ejemplo, CU-09 cita "RN-013 fecha de creación" cuando en la ERS RN-013 es "Sin intereses"). No se editan los documentos fuente; la ERS es la referencia canónica y la diferencia queda registrada en `docs/contexto/matriz-trazabilidad.md`.

## 5. Restricciones

| Tipo | Detalle |
|---|---|
| Legal / Regulatoria | Cumplir la legislación ecuatoriana de protección de datos personales. (docs/fuentes/ers.md#2.4) |
| Privacidad | Minimización de datos; no exponer nombre real, apellido ni correo innecesariamente; contraseñas solo en Firebase Authentication; notificaciones sin datos financieros innecesarios. (RN-028, RNF-003, RNF-005, RNF-007) |
| Accesibilidad | `[POR CONFIRMAR]` — la ERS pide legibilidad de la interfaz (RNF-021) pero no fija un estándar como WCAG. |
| Idioma | Español inicial e inglés como segundo idioma; estructura internacionalizable. (RNF-016, RNF-017; docs/fuentes/idea.md) |
| Técnica | Android 7.0 (API 24) o superior; Kotlin + Jetpack Compose + MVVM; Firebase Auth, Firestore y FCM; offline solo lectura; USD; sin intereses, vencimiento ni pagos parciales. (docs/fuentes/ers.md#2.4, #3.3; RNF-015) |

## 6. Fuentes

- Idea: `docs/fuentes/idea.md`
- ERS: `docs/fuentes/ers.md`
- Casos de uso: `docs/fuentes/casos-de-uso.md`
- Flujo de trabajo: `docs/reglas/`
- Código: `app/`

> Si `docs/fuentes/` está vacía, este documento se completa a mano con la IA usando `INICIO-CON-IA.md`.

## 7. Cómo describir algo nuevo (Instrucciones para la IA)

**Nueva funcionalidad:**
- Se describe como caso de uso: actor, objetivo, flujo principal, flujos alternativos, criterios de aceptación **verificables**, datos que toca.
- Se crea una Issue con la plantilla `caso-de-uso.md`.
- Se agregan los criterios como casillas en la Issue.

**Nuevo concepto del dominio:**
- Se agrega a la tabla **Glosario** (sección 3.3).
- Se define el término, su significado y sinónimos que NO se usan.
- Se cita la fuente (documento o `[INFERIDO]`).

**Nuevo actor:**
- Se agrega a la tabla **Usuarios y Actores** (sección 2).
- Se definen sus permisos/roles.

**Cambio de alcance:**
- Se actualiza la sección **Alcance actual / Fuera de alcance** (sección 1).
- Se registra en el ADR correspondiente.

**Principios:**
- No se inventan nombres del dominio: si no existe el término, se pregunta.
- Los nombres técnicos van en inglés; el dominio, en español.
- Cita siempre la fuente: `(docs/fuentes/ers.md#3.2)`, `(CU-05)`, `[INFERIDO]`.

## 8. Estado y enlaces

- Issues relevantes: https://github.com/Jeimy-Jhair/PrestApp/issues
- Documentos relacionados: `docs/contexto/arquitectura.md`, `docs/contexto/matriz-trazabilidad.md`, `docs/android/`, `docs/db/`, `docs/infra/`
- Última actualización: 2026-12-21
