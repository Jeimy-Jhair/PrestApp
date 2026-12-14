# ADR-0002: Firebase como backend

**Estado:** Aceptado

## Contexto

PrestApp es una app Android para gestionar préstamos entre contactos. La ERS exige autenticación por correo y contraseña, almacenamiento en la nube, notificaciones push y consulta offline, sin definir un backend propio. El equipo es pequeño y busca una solución gestionada.

## Decisión

Usar Firebase como backend completo: **Authentication** para cuentas y sesión, **Cloud Firestore** como fuente de verdad y **Cloud Messaging (FCM)** para notificaciones. No se desarrolla ni mantiene un servidor propio en el MVP.

## Consecuencias

### Positivas
- Sin servidores que operar ni desplegar.
- Autenticación, persistencia offline y push integrados con Android.
- Reglas de seguridad declarativas en Firestore.

### Negativas
- Dependencia de un proveedor y de sus costos/cuotas.
- Lógica crítica debe validarse en la app con transacciones o con Cloud Functions.
- El envío de push requiere una cuenta de servicio fuera de la app.

### Riesgos
- Las reglas de Firestore no pueden consultar otras colecciones: ciertas restricciones (contacto con préstamos activos, contacto existente al crear préstamo) necesitan transacción o función del servidor. Mitigación: validar en el dominio y evaluar Cloud Functions al implementar.
- Credenciales de FCM expuestas si se intenta enviar desde el cliente. Mitigación: nunca incluir la clave de servidor en la app; definir un backend de notificaciones (`[POR CONFIRMAR]`).

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| Backend propio (Spring Boot, Node, etc.) | Más infraestructura y mantenimiento del que el MVP necesita; la ERS no lo pide. |
| Otro BaaS (Supabase, etc.) | La ERS fija explícitamente Firebase y Android. |
| Solo almacenamiento local | No cumple sincronización entre usuarios ni notificaciones. |

## Enlaces

- docs/fuentes/ers.md#2.1, #2.4
- docs/contexto/arquitectura.md
- docs/db/reglas-seguridad.md
