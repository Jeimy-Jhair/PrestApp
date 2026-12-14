# Base de datos: errores comunes

## `PERMISSION_DENIED` / `Missing or insufficient permissions`

**Causa:** reglas de Firestore, usuario sin sesión o acceso a un documento ajeno.
**Solución:** verificar que el usuario esté autenticado y que la operación esté permitida en `docs/db/reglas-seguridad.md`. Recordar que las reglas no pueden consultar otras colecciones.

## `The query requires an index`

**Causa:** consulta con más de un campo ordenado o filtrado sin índice compuesto.
**Solución:** abrir el enlace del error para crear el índice o agregarlo a `firestore.indexes.json` y desplegarlo. Los índices previstos están en `docs/db/estructura.md`.

## `FAILED_PRECONDITION: The project was disabled` o cuota agotada

**Causa:** proyecto Firebase deshabilitado o límite del plan gratuito.
**Solución:** revisar el estado del proyecto y las cuotas en la consola de Firebase.

## Los cambios no aparecen en el otro dispositivo

**Causa:** sin conexión, listener cerrado o distintas cuentas.
**Solución:** verificar conectividad, sesión de cada usuario y que la app use la fuente de verdad de Firestore (RN-030). Las notificaciones no actualizan el estado por sí solas.

## Datos desactualizados sin conexión

**Causa:** Firestore devuelve la caché local cuando no hay red (RN-033).
**Solución:** es el comportamiento esperado; la app debe mostrar el modo offline (RF-044). No se permiten escrituras críticas offline.

## `serverTimestamp()` llega como `null` localmente

**Causa:** el timestamp del servidor se resuelve cuando la escritura llega al backend.
**Solución:** no depender del valor local; leer el documento confirmado antes de mostrarlo como definitivo.

## Escrituras duplicadas

**Causa:** reintentos o doble toque del usuario.
**Solución:** IDs deterministas para solicitudes y contactos, transacciones para préstamos y validación del estado actual (RF-039).

## El documento se escribió pero la notificación no llegó

**Causa:** FCM no entrega o no hay backend que envíe.
**Solución:** el estado ya está en Firestore y es la fuente de verdad (RF-042). Revisar la configuración de FCM en `docs/infra/errores-comunes.md`.

## Reglas desplegadas con error de sintaxis

**Solución:** probar las reglas en el emulador antes de desplegar:

```powershell
firebase emulators:start --only firestore
firebase deploy --only firestore:rules
```
