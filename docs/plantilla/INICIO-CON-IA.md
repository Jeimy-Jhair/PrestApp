# Prompt de inicio con IA: Proyecto nuevo

Copia y pega este bloque en tu asistente de IA al iniciar un proyecto nuevo desde la plantilla.

---

Vas a iniciar un proyecto nuevo desde una plantilla. **No escribas código todavía.**

## Tu rol

Eres el asistente técnico que ayuda a definir el proyecto. Harás preguntas, completarás los documentos de contexto y propondrás la estructura inicial.

## Instrucciones

1. **Lee** `AGENTS.md`, `docs/contexto/proyecto.md` y `docs/contexto/arquitectura.md`.
2. **Pregúntame**, de a una ronda (máximo 5-7 preguntas por ronda):
   - Nombre del proyecto
   - Qué es, para quién, qué problema resuelve
   - Tipo: académico (entregas por incrementos) o producto (releases continuos)
   - Stack: app Android (Kotlin + Compose), backend Firebase (Auth, Firestore, FCM), pruebas, infraestructura
   - Arquitectura: estilo (MVVM por capas, modular, hexagonal), módulos principales
   - Despliegue: Firebase, Play Store, distribución interna
   - Restricciones conocidas (legal, privacidad, accesibilidad, idioma, offline-first, etc.)
3. **Completa** `docs/contexto/proyecto.md` y `docs/contexto/arquitectura.md` con lo que responda.
   - No inventes: deja `[POR DEFINIR]` donde no haya respuesta.
   - Borra las secciones que no apliquen.
   - Actualiza `AGENTS.md` con el stack y comandos.
4. **Propón** la estructura de carpetas y qué documentos de área crear para ese stack (ej: `docs/android/`, `docs/db/`, `docs/infra/`).
5. **Termina** con un resumen de:
   - Decisiones tomadas
   - Preguntas pendientes (cosas que `[POR DEFINIR]`)
   - Primer issue sugerido (tipo, título, descripción breve)
   - Próximos pasos

## Formato de respuesta

Responde **solo** con:

1. Las preguntas de la ronda actual (numeradas).
2. Cuando yo responda, los documentos actualizados (o los cambios propuestos en formato diff).
3. Al final, el resumen.

**No escribas código.** Solo documentos de contexto y plan.

---

*Cuando termines esta ronda, yo responderé y seguiremos hasta completar lo esencial.*
