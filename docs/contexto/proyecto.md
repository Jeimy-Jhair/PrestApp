# Proyecto: <Nombre del proyecto>

<Una línea: qué es, para quién y con qué objetivo.>

---

## 1. Identidad

| Campo | Valor |
|---|---|
| **Nombre** | `<Nombre del proyecto>` |
| **Propósito** | `<Qué problema resuelve y para quién>` |
| **Alcance actual** | `[POR DEFINIR]` |
| **Fuera de alcance** | `[POR DEFINIR]` |
| **Estado** | `En diseño / En desarrollo / En producción` |
| **Versión** | `[POR DEFINIR]` |

## 2. Usuarios y Actores

| Actor | Descripción | Roles / Permisos |
|---|---|---|
| `[Actor 1]` | `[Qué hace]` | `[Roles]` |
| `[Actor 2]` | | |

## 3. Dominio

### 3.1 Conceptos principales

| Concepto | Significado | Sinónimos NO usados |
|---|---|---|
| `[Concepto]` | `[Definición clara]` | `[Términos que evitas]` |

### 3.2 Relaciones

- `[Relación 1]`
- `[Relación 2]`

### 3.3 Glosario

| Término | Definición | Fuente |
|---|---|---|
| `[Término]` | `[Definición]` | `[ERS / CU / Inferido]` |

## 4. Reglas de negocio no obvias

| Regla | Descripción | Fuente |
|---|---|---|
| `[Regla 1]` | `[Explicación]` | `[ERS#sección / CU# / Inferido]` |

## 5. Restricciones

| Tipo | Detalle |
|---|---|
| Legal / Regulatoria | `[Ej: LOPDP, normativa MSP]` |
| Privacidad | `[Ej: no guardar datos sensibles sin cifrado]` |
| Accesibilidad | `[Ej: WCAG 2.1 AA]` |
| Idioma | `[Ej: español, quichua]` |
| Técnica | `[Ej: offline-first, móvil primero]` |

## 6. Fuentes

- Idea: `docs/fuentes/idea.md`
- ERS: `docs/fuentes/ers.md`
- Casos de uso: `docs/fuentes/cu-*.md`
- Flujo de trabajo: `docs/fuentes/flujo-trabajo.md`
- Código: `[carpeta principal]`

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

- Issues relevantes: `[#1, #2]`
- Documentos relacionados: `[ENLACE]`
- Última actualización: `[FECHA]`
