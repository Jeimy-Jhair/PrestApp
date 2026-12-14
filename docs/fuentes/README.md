# Documentación existente

Esta carpeta es la **entrada** para documentación que ya existe en el proyecto.

## Qué colocar aquí

- Idea del proyecto (`idea.md`).
- Especificación de requisitos de software (ERS) (`ers.md`).
- Casos de uso (`cu-*.md`).
- Documentos del flujo de trabajo actual del equipo.
- Diagramas, glosarios, actas, o cualquier documento en Markdown o texto plano.

## Reglas

1. **Solo Markdown o texto.** Si llega un PDF, conviértelo primero a `.md`.
2. **No se edita ni se borra** lo que está aquí. Es la fuente de verdad original.
3. La IA lo lee y genera `docs/contexto/` como índice y síntesis, **no lo reescribe**.
4. Si está vacía (solo este README), el proyecto arranca desde cero.

## Cómo se procesa

- La IA lee `docs/fuentes/` y produce `docs/contexto/proyecto.md` y `arquitectura.md`.
- Cada afirmación en el contexto cita su fuente: `(docs/fuentes/ers.md#sección-3.2)`.
- Lo que no está en las fuentes se marca `[POR CONFIRMAR]`.
- Lo deducido del código se marca `[INFERIDO]`.
- Se propone mover documentos a `docs/requisitos/` o `docs/casos-de-uso/` **con confirmación**.

## Documentos de este proyecto

```
fuentes/
├── README.md          (este archivo)
├── idea.md            idea inicial, pantallas y propuestas de arquitectura
├── ers.md             Especificación de Requisitos de Software v1.0
└── casos-de-uso.md    CU-01 a CU-19 detallados
```

Los nombres no son obligatorios; lo importante es que la IA pueda leerlos.

Resumen generado a partir de estas fuentes: `docs/contexto/proyecto.md`, `docs/contexto/arquitectura.md` y `docs/contexto/matriz-trazabilidad.md`.
