# Estándar de GitHub Issues

Todo el trabajo del proyecto se registra como issue en GitHub y se sigue en el tablero de GitHub Projects. Si no hay issue, no hay rama ni Pull Request.

Documentos relacionados: [Flujo de trabajo con Git](flujo-de-trabajo-git.md) · [Estándar de commits](estandar-commits.md)

## 1. Tipos de issue

Cada tipo tiene su plantilla en *New issue*.

| Tipo | Plantilla | Formato del título | Ejemplo |
|---|---|---|---|
| Caso de uso | Caso de uso | `CU-NN: <nombre del caso de uso>` | `CU-09: Crear préstamo` |
| Defecto | Defecto | `BUG: <qué falla, dónde>` | `BUG: El ranking muestra comunidades duplicadas` |
| Tarea técnica | Tarea técnica | `TAREA: <qué se hace>` | `TAREA: Configurar SonarCloud en el CI` |
| Requisito de calidad | Requisito de calidad | `RNF-NN: <nombre>` | `RNF-01: Contraste WCAG AA` |

- **Casos de uso:** corresponden 1:1 con los casos de uso del documento de análisis. El código `CU-NN` es el mismo de `docs/contexto/matriz-trazabilidad.md` y no se reutiliza.
- **Defectos:** los reporta normalmente QA al probar un incremento, enlazados al caso de prueba.
- **Tareas técnicas:** trabajo que no es un caso de uso: configuración, infraestructura, documentación, diagramas.
- **Requisitos de calidad:** RNF transversales trazables a ISO 25010 / 25019.

## 2. Etiquetas

Cada issue lleva **una etiqueta de tipo**, **al menos una de área** y **una de prioridad**. Los defectos llevan además **una de severidad**.

| Grupo | Etiquetas |
|---|---|
| Tipo | `caso-de-uso`, `bug`, `tarea`, `calidad` |
| Área | `app`, `domain`, `data`, `ui`, `db`, `infra`, `docs`, `qa` |
| Prioridad | `imprescindible`, `importante`, `deseable` |
| Severidad (solo defectos) | `sev:crítica`, `sev:alta`, `sev:media`, `sev:baja` |
| Estado especial | `bloqueado`, `necesita-info` |

Las prioridades son las mismas de la propuesta de alcance: si falta tiempo, se dejan primero las `deseable`.

### Severidad de defectos

| Severidad | Criterio | Ejemplo |
|---|---|---|
| `sev:crítica` | Bloquea un flujo imprescindible o pierde datos | No se puede iniciar sesión |
| `sev:alta` | Una funcionalidad no sirve, pero hay forma de seguir | No se guardan las fotos de las actividades |
| `sev:media` | Funciona con un resultado incorrecto o incómodo | El ranking no ordena bien los empates |
| `sev:baja` | Detalle visual o de texto | Falta una tilde en un botón |

Los defectos `sev:crítica` y `sev:alta` se corrigen antes de cerrar el incremento.

## 3. Hitos (milestones)

Cada issue se asigna al sprint en que se trabajará:

| Hito | Fecha límite |
|---|---|
| `Sprint 1` | 15/01/2027 |
| `Sprint 2` | 29/01/2027 |
| `Sprint 3` | 12/02/2027 |
| `Sprint 4` | 26/02/2027 |
| `Sprint 5` | 12/03/2027 |
| `Sprint 6` | 26/03/2027 |
| `Cierre` | Entrega final |

Las fechas son la propuesta del plan Scrum (`docs/scrum/plan-de-transicion.md`) y se ajustan si cambia la disponibilidad. Un issue que no se alcanzó a terminar se pasa al hito siguiente; no se cierra sin terminar.

## 4. Tablero de GitHub Projects (Kanban)

| Columna | Significado | Quién lo mueve |
|---|---|---|
| **Backlog** | Registrado, aún sin planificar | Coordinación |
| **Por hacer** | Planificado para el incremento en curso y listo para empezar | Coordinación |
| **En progreso** | Alguien lo está trabajando en su rama | Quien lo tiene asignado |
| **En revisión** | Tiene Pull Request abierto | Quien abrió el PR |
| **En QA** | Fusionado en `develop`, pendiente de validar | Automático al fusionar / QA |
| **Hecho** | Validado por QA | QA |

Un issue solo pasa a *Por hacer* si cumple la definición de listo, y a *Hecho* si cumple la definición de terminado.

## 5. Definición de listo

Un issue está listo para empezar cuando:

- Tiene propósito, valor y criterios de aceptación verificables.
- No tiene dudas críticas sin resolver; las entidades que usa están en el modelo de dominio o en `docs/contexto/arquitectura.md`.
- Cabe en un sprint o puede dividirse.
- Tiene dependencias identificadas y enlazadas.
- Tiene etiquetas (tipo, área, prioridad), hito y responsable.

## 6. Definición de terminado

Un issue está terminado cuando:

- Cumple todos sus criterios de aceptación.
- Tiene pruebas unitarias y/o de integración escritas antes del código, y pasan.
- El Pull Request fue fusionado en `develop` con el CI en verde.
- QA ejecutó los casos de prueba: sin defectos `sev:crítica` ni `sev:alta` abiertos.
- Los textos visibles están en `res/values/strings.xml` (es) y `res/values-en/strings.xml` (en).
- La documentación afectada está actualizada, incluido `docs/contexto/` si cambia el alcance.
- La funcionalidad es demostrable en un dispositivo o emulador.
- El Product Owner aceptó el resultado.

## 7. Cómo escribir un buen issue

- **Título:** concreto y con el formato del tipo. "HR-CU01: Registro de huerto real" en lugar de "huerto".
- **Criterios de aceptación:** verificables, cada uno como casilla. "Al guardar sin provincia se muestra el mensaje *La provincia es obligatoria*" en lugar de "valida bien".
- **Defectos reproducibles:** pasos numerados, resultado esperado, resultado obtenido y evidencia (captura, respuesta del API o log).
- **Una cosa por issue:** si aparecen dos problemas, son dos issues.
- **Conversación en el issue:** las dudas y decisiones sobre la tarea se comentan en el propio issue, no solo en WhatsApp, para que quede registro.

## 8. Enlace entre issue, rama, commit y PR

| Elemento | Cómo referencia al issue                                   |
|---|------------------------------------------------------------|
| Rama | `feature/CU09-crear-prestamo` o `fix/45-ranking-duplicado` |
| Commit | Pie `Refs #12` o `Closes #12`                               |
| Pull Request | `Closes #12` en la descripción                              |

Con `Closes #12` en el PR, GitHub cierra el issue al fusionarlo en `develop` (la rama por defecto del repositorio) y lo muestra enlazado en ambos lados. El tablero lo mueve entonces a *En QA*.
