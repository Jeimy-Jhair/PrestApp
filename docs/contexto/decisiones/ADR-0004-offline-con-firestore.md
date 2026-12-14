# ADR-0004: Offline con persistencia de Firestore

**Estado:** Aceptado

## Contexto

La ERS exige que sin conexión se pueda **consultar** información previamente sincronizada (préstamos, historial y contactos) y que se bloqueen las operaciones que modifican datos compartidos. La idea del proyecto menciona no agregar Room hasta que esté definido.

## Decisión

Habilitar la **persistencia offline de Cloud Firestore** en Android como única caché local. **No se usa Room** ni otra base de datos local en el MVP. La app detecta conectividad y bloquea las escrituras críticas cuando no hay red.

## Consecuencias

### Positivas
- Una sola fuente de verdad: Firestore, con caché automática.
- Menos dependencias y menos código de sincronización.
- Los listeners mantienen la UI actualizada al recuperar conexión.

### Negativas
- Menos control sobre la forma de la caché y las consultas offline.
- Firestore solo sirve de caché para consultas ya realizadas o datos ya escuchados.

### Riesgos
- Mostrar datos desactualizados como si fueran actuales. Mitigación: indicador de modo offline (RF-044) y no permitir escrituras críticas (RF-045).
- Escrituras pendientes en cola al volver la conexión. Mitigación: bloquear operaciones offline y validar el estado antes de escribir (RF-040).

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| Room + sincronización manual | Duplica la fuente de verdad y añade trabajo no pedido en el MVP. |
| Solo memoria | Pierde la información al cerrar la app; no cumple la consulta offline. |
| DataStore para entidades | No está pensado para listas y consultas relacionales. |

## Enlaces

- docs/fuentes/ers.md#3.1.5, RF-043, RF-044, RF-045, RN-033
- docs/contexto/arquitectura.md
- docs/db/estructura.md
