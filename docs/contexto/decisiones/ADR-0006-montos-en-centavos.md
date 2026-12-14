# ADR-0006: Montos en centavos de USD

**Estado:** Propuesto

## Contexto

La ERS exige montos en dólares con hasta dos decimales, mínimo USD 0,01, sin intereses ni conversión. Los tipos de punto flotante (`Double`, `Float`) producen errores de redondeo al comparar o sumar dinero, y Firestore no tiene un tipo decimal nativo.

## Decisión

Guardar y operar los montos como **entero de centavos** (`montoCentavos: Long`). La moneda se guarda aparte (`moneda = "USD"`). La conversión a texto (`$10,50`) se hace solo en la capa de presentación.

## Consecuencias

### Positivas
- Sin errores de redondeo; comparaciones exactas (`>= 1` centavo).
- Compatible con Firestore sin depender de un tipo decimal.
- La validación de máximo dos decimales es trivial (el valor ya es entero en centavos).

### Negativas
- Hay que convertir al mostrar y al parsear la entrada del usuario.
- Menos legible en la consola de Firestore.

### Riesgos
- Errores de conversión (multiplicar por 100 dos veces). Mitigación: un único utilitario de dinero en `core/util` con pruebas.

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| `Double` | Redondeo impredecible al comparar y persistir. |
| `String` decimal | Hay que parsear y validar en cada operación. |
| Tipo `Decimal` de Firestore | Firestore no lo ofrece de forma nativa. |

## Enlaces

- docs/fuentes/ers.md RN-010 a RN-012, RF-017
- docs/db/estructura.md
