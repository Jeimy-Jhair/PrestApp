# ADR-0005: Ciclo de vida del préstamo

**Estado:** Aceptado

## Contexto

El préstamo atraviesa varios estados y cada transición depende del rol del usuario (prestamista o deudor) y del estado actual. La ERS exige inmutabilidad de los datos fundamentales, historial permanente y ausencia de transiciones inválidas o duplicadas.

## Decisión

Modelar el préstamo con un **estado explícito** y permitir únicamente estas transiciones:

```text
PENDIENTE_ACEPTACION ──aceptar (deudor)────► PENDIENTE_PAGO
PENDIENTE_ACEPTACION ──rechazar (deudor)───► RECHAZADO
PENDIENTE_ACEPTACION ──cancelar (prestamista)► CANCELADO
PENDIENTE_PAGO ──reportar pago (deudor)────► PAGO_REPORTADO
PAGO_REPORTADO ──confirmar (prestamista)───► PAGADO
```

Los estados `PAGADO`, `RECHAZADO` y `CANCELADO` son finales e inmutables. Cada transición se valida en el dominio y en una transacción de Firestore antes de persistir, y registra su timestamp del servidor.

## Consecuencias

### Positivas
- Reglas claras y comprobables en pruebas unitarias.
- El historial se obtiene filtrando estados finales, sin colección adicional.
- La inmutabilidad se puede validar en reglas de seguridad.

### Negativas
- Las transiciones inválidas deben rechazarse en varios niveles (UI, dominio y reglas).
- No hay pagos parciales ni reversos, por alcance del MVP.

### Riesgos
- Carreras entre dos dispositivos (por ejemplo, aceptar y cancelar a la vez). Mitigación: transacción que verifica el estado actual (RF-038 a RF-040).

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| Un booleano `pagado` | No representa el proceso de validación mutua ni el historial. |
| Colección de eventos como fuente primaria | Más complejo; el MVP necesita el estado vigente simple. |
| Estados libres editables | Viola RN-020, RN-024 y RN-027. |

## Enlaces

- docs/fuentes/ers.md RN-019 a RN-027
- docs/db/estructura.md
- docs/db/reglas-seguridad.md
