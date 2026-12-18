# Base de datos: estructura

Modelo de datos de PrestApp en Cloud Firestore. Los nombres de campos usan el dominio en español. Las reglas de seguridad vigentes están en `firestore.rules` (ver `docs/db/reglas-seguridad.md`).

Convenciones:

- Un documento por entidad; el ID se indica en cada colección.
- Fechas como `Timestamp` UTC generadas por el sistema (`FieldValue.serverTimestamp()`), nunca por el usuario (RN-026).
- Dinero como entero en **centavos de USD** (`montoCentavos`), nunca como decimal flotante (ADR-0006).
- No se guardan contraseñas: las gestiona Firebase Authentication (RNF-003).

## Colecciones

### `usuarios/{uid}`

Perfil privado. Solo lo lee y edita su dueño.

| Campo | Tipo | Reglas |
|---|---|---|
| `uid` | string | Igual al ID del documento |
| `correo` | string | Único; normalizado en minúsculas (RN-004) |
| `nombreReal` | string | Inmutable después del registro (RN-003) |
| `apellidoReal` | string | Inmutable después del registro (RN-003) |
| `nombreMostrado` | string | Editable (RN-003) |
| `prestAppId` | string | Único, inmutable (RN-002) |
| `creadoEn` | timestamp | Generado por el sistema |
| `actualizadoEn` | timestamp | Generado por el sistema |

### `perfilesPublicos/{uid}`

Datos mínimos visibles para otros usuarios autenticados (RN-028, RN-029).

| Campo | Tipo | Reglas |
|---|---|---|
| `prestAppId` | string | Único |
| `nombreMostrado` | string | Se actualiza junto con el perfil privado |
| `actualizadoEn` | timestamp | Generado por el sistema |

> No contiene correo, nombre real ni apellido.

### `indicesUsuarios/{clave}`

Índice para búsqueda exacta por correo o PrestApp ID (RF-008, RN-006). El ID del documento es la clave normalizada.

| Campo | Tipo | Reglas |
|---|---|---|
| `uid` | string | Usuario correspondiente |
| `tipo` | string | `CORREO` o `PRESTAPP_ID` |
| `creadoEn` | timestamp | Generado por el sistema |

> Se permite `get` autenticado pero se niega `list`, para que solo se consulte una coincidencia exacta y no se liste a los usuarios.

### `solicitudesContacto/{solicitudId}`

ID determinista: `{uidMenor}_{uidMayor}` para impedir duplicados (RF-009).

| Campo | Tipo | Reglas |
|---|---|---|
| `emisorUid` | string | Quien envía la solicitud |
| `receptorUid` | string | Quien la recibe |
| `estado` | string | `PENDIENTE`, `ACEPTADA` o `RECHAZADA` |
| `creadaEn` | timestamp | Generado por el sistema |
| `respondidaEn` | timestamp | Generado al responder |

> Si se rechaza y se quiere volver a solicitar, la política está `[POR CONFIRMAR]` (reutilizar el documento o crear otro).

### `contactos/{contactoId}`

ID determinista: `{uidMenor}_{uidMayor}`. Relación mutua aceptada (RN-007).

| Campo | Tipo | Reglas |
|---|---|---|
| `usuarios` | array<string> | Exactamente los dos UID, ordenados |
| `creadoEn` | timestamp | Generado por el sistema |

### `prestamos/{prestamoId}`

Registro inmutable en sus datos fundamentales (RN-024).

| Campo | Tipo | Reglas |
|---|---|---|
| `prestamistaUid` | string | Inmutable |
| `deudorUid` | string | Inmutable; distinto del prestamista (RN-009) |
| `montoCentavos` | number (entero) | Inmutable; mínimo 1 (= USD 0,01) (RN-010) |
| `moneda` | string | Inmutable; siempre `USD` (RN-011) |
| `estado` | string | Ver estados abajo |
| `creadoEn` | timestamp | Inmutable, generado por el sistema |
| `actualizadoEn` | timestamp | Generado por el sistema |
| `aceptadoEn` | timestamp? | Al aceptar |
| `rechazadoEn` | timestamp? | Al rechazar |
| `canceladoEn` | timestamp? | Al cancelar |
| `pagoReportadoEn` | timestamp? | Al presionar "He pagado" |
| `pagoConfirmadoEn` | timestamp? | Al confirmar recepción |

**Estados (`EstadoPrestamo`):**

| Valor | Nombre visible | Tipo |
|---|---|---|
| `PENDIENTE_ACEPTACION` | Pendiente de aceptación | Activo |
| `PENDIENTE_PAGO` | Pendiente de pago | Activo |
| `PAGO_REPORTADO` | Pago reportado / pendiente de confirmación | Activo |
| `PAGADO` | Pagado | Final |
| `RECHAZADO` | Rechazado | Final |
| `CANCELADO` | Cancelado | Final |

**Transiciones válidas (RN-020):**

```text
PENDIENTE_ACEPTACION ──aceptar (deudor)──► PENDIENTE_PAGO
PENDIENTE_ACEPTACION ──rechazar (deudor)─► RECHAZADO
PENDIENTE_ACEPTACION ──cancelar (prestamista)─► CANCELADO
PENDIENTE_PAGO ──reportar pago (deudor)──► PAGO_REPORTADO
PAGO_REPORTADO ──confirmar (prestamista)─► PAGADO
```

**El historial no es una colección:** es la consulta de `prestamos` en estados finales donde el usuario participa (RF-031, RF-034).

### `notificaciones/{uid}/items/{notificacionId}`

Bandeja de cada usuario. Generación `[POR CONFIRMAR]` (app o backend).

| Campo | Tipo | Reglas |
|---|---|---|
| `tipo` | string | `SOLICITUD_CONTACTO`, `CONTACTO_ACEPTADO`, `NUEVO_PRESTAMO`, `PRESTAMO_ACEPTADO`, `PRESTAMO_RECHAZADO`, `PRESTAMO_CANCELADO`, `PAGO_REPORTADO`, `PAGO_CONFIRMADO` |
| `referenciaId` | string | ID del préstamo o solicitud relacionada |
| `leida` | boolean | El dueño puede marcarla como leída |
| `creadaEn` | timestamp | Generado por el sistema |

### `tokensFcm/{uid}/tokens/{tokenId}`

Tokens del dispositivo para enviar push. Solo los administra su dueño.

| Campo | Tipo | Reglas |
|---|---|---|
| `token` | string | Token de FCM |
| `plataforma` | string | `ANDROID` |
| `actualizadoEn` | timestamp | Generado por el sistema |

## Índices previstos

| Colección | Campos | Uso |
|---|---|---|
| `prestamos` | `prestamistaUid` ASC, `creadoEn` DESC | Préstamos que hice (RF-032) |
| `prestamos` | `deudorUid` ASC, `creadoEn` DESC | Préstamos que debo (RF-033) |
| `prestamos` | `prestamistaUid` ASC, `estado` ASC | Filtrar por estado |
| `prestamos` | `deudorUid` ASC, `estado` ASC | Filtrar por estado |
| `solicitudesContacto` | `receptorUid` ASC, `estado` ASC | Solicitudes pendientes (RF-010) |
| `contactos` | `usuarios` array-contains | Contactos del usuario (RF-013) |
| `notificaciones/{uid}/items` | `leida` ASC, `creadaEn` DESC | Bandeja |

Los índices se declaran en `firestore.indexes.json` cuando se creen las primeras consultas compuestas.

## Datos que NO se guardan

- Contraseñas (Firebase Authentication).
- Comprobantes, fotos o números de transferencia (RN-023).
- Cámara, contactos nativos, GPS, datos bancarios (interfaz del dispositivo).
- Prestamos eliminados: nunca se borran físicamente (RN-025).
