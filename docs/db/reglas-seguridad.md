# Base de datos: reglas de seguridad

Diseño previsto de las reglas de Firestore. **Las reglas todavía no están implementadas** (`firestore.rules` se crea en la fase de implementación). Este documento define qué debe cumplir cada colección.

Principios:

- Todo acceso requiere usuario autenticado (RN-001).
- Cada usuario lee y escribe solo lo suyo o lo que le corresponde por participación (RNF-002).
- Los datos del préstamo son inmutables salvo las transiciones permitidas (RN-024, RN-027).
- No se expone información personal más allá de lo necesario (RN-028).

## Matriz por colección

| Colección | Leer | Crear | Actualizar | Eliminar |
|---|---|---|---|---|
| `usuarios/{uid}` | Solo el dueño | El dueño en el registro | Solo el dueño; `nombreReal`, `apellidoReal`, `correo` y `prestAppId` inmutables | Solo el dueño (`[POR CONFIRMAR]` si se permite) |
| `perfilesPublicos/{uid}` | Autenticados | El dueño | Solo el dueño | Solo el dueño |
| `indicesUsuarios/{clave}` | `get` autenticado, `list` denegado | El dueño en el registro | Denegado | Denegado |
| `solicitudesContacto/{id}` | Emisor o receptor | Emisor, con datos válidos | Receptor solo para responder; emisor solo si se acuerda | Denegado (`[POR CONFIRMAR]`) |
| `contactos/{id}` | Solo los dos usuarios | Se crea al aceptar la solicitud | Denegado | Cualquiera de los dos, si no hay préstamo activo |
| `prestamos/{id}` | Prestamista o deudor | Prestamista, si el destinatario es contacto | Solo transiciones válidas por rol | Denegado para siempre |
| `notificaciones/{uid}/items` | Solo el dueño | Sistema/backend (`[POR CONFIRMAR]`) | Solo el dueño, solo `leida` | Solo el dueño (`[POR CONFIRMAR]`) |
| `tokensFcm/{uid}/tokens` | Solo el dueño | Solo el dueño | Solo el dueño | Solo el dueño |

## Validaciones clave en reglas

- **Autenticación:** `request.auth != null` en todo.
- **Propiedad:** el UID autenticado coincide con el dueño o es uno de los participantes.
- **Privacidad:** `perfilesPublicos` no acepta `correo`, `nombreReal` ni `apellidoReal`; `usuarios` solo lo lee el dueño.
- **Inmutabilidad:** al actualizar un préstamo no cambian `prestamistaUid`, `deudorUid`, `montoCentavos`, `moneda` ni `creadoEn`.
- **Transiciones:** solo las cinco transiciones de `docs/db/estructura.md`; el rol que la ejecuta debe corresponder:
  - `aceptar` / `rechazar` / `reportar pago` → deudor.
  - `cancelar` / `confirmar recepción` → prestamista.
- **Estados finales:** `PAGADO`, `RECHAZADO` y `CANCELADO` no se actualizan nunca más.
- **Monto:** entero, `>= 1` centavo, `moneda == "USD"`.
- **Sin duplicados:** el ID determinista de solicitudes y contactos evita duplicados; la creación del préstamo se hace en transacción.

## Límites conocidos de Firestore Rules

- Las reglas **no pueden consultar otras colecciones**. Por eso la restricción "no eliminar un contacto con préstamos activos" (RF-014) y la verificación de contacto existente al crear un préstamo (RN-008) no se pueden garantizar solo con reglas: se validan en la app con transacciones y, si se requiere garantía del servidor, con Cloud Functions (`[POR CONFIRMAR]`).
- Las reglas distinguen `get` de `list`, lo que permite búsquedas exactas sin listar usuarios.
- El envío real de notificaciones push necesita credenciales de servidor que **no pueden estar en la app**. Se requiere una Cloud Function o backend para FCM (`[POR CONFIRMAR]`, ver ADR-0002).
- La app cliente no es de confianza: las reglas son la última barrera y deben validar todo lo crítico.

## Pendientes antes de implementar

- `[POR CONFIRMAR]` Política de reenvío de una solicitud rechazada.
- `[POR CONFIRMAR]` Si se permite eliminar la cuenta y qué pasa con sus préstamos (RN-025 exige conservar préstamos).
- `[POR CONFIRMAR]` Quién escribe `notificaciones` y quién envía FCM.
- `[POR CONFIRMAR]` Si se usa Cloud Functions para operaciones transaccionales críticas.
