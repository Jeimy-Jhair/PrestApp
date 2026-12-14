# ADR-0001: Registro de decisiones de arquitectura

## Contexto

Necesitamos un formato ligero para registrar decisiones de arquitectura que no son obvias del código y que conviene recordar al cambiar de equipo o al volver meses después.

## Decisión

Usamos **Architecture Decision Records (ADR)** en `docs/contexto/decisiones/` con el formato MADR ligero:

- Un archivo por decisión: `ADR-NNN-titulo-corto.md`.
- Numeración secuencial.
- Título en el nombre del archivo.
- Estado: `Propuesto`, `Aceptado`, `Rechazado`, `Reemplazado por ADR-XXX`.

## Plantilla

```markdown
# ADR-NNN: <Título corto>

## Contexto

<Qué situación obliga a decidir. Qué alternativas se consideraron.>

## Decisión

<Qué se decide, en una frase.>

## Consecuencias

### Positivas
- <Beneficio 1>
- <Beneficio 2>

### Negativas
- <Coste / riesgo 1>

### Riesgos
- <Qué puede salir mal y cómo se mitiga>

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| <Opción A> | <Razón> |
| <Opción B> | <Razón> |

## Enlaces

- Issue: #XXX
- PR: #XXX
- Documentos: <enlaces>
```

## Cuándo crear un ADR

- Cambio de stack, base de datos, estilo arquitectónico.
- Elección de librería clave (ORM, cliente HTTP, UI kit).
- Definición de convención que afecta a todo el equipo.
- Decisión de seguridad, privacidad o cumplimiento.
- Cualquier decisión que "no se vea en el código" pero que condiciona el futuro.

## Mantenimiento

- El ADR no se edita después de aceptado. Si cambia la decisión, se crea uno nuevo que lo reemplaza (`Reemplazado por ADR-XXX`).
- Se revisan en la retrospectiva del incremento.

---

*Primera decisión registrada: adopción de este formato de ADR.*
