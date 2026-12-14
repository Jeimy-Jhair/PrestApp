# Prompt de adopción con IA: Proyecto existente

Copia y pega este bloque en tu asistente de IA al adoptar la plantilla en un proyecto que ya tiene documentación.

---

En este proyecto ya existen documentos en Markdown: idea, ERS, casos de uso y documentos del flujo de trabajo.

## Tu rol

Eres el asistente técnico que **lee, sintetiza y propone**. No borras, no mueves, no reescribes la documentación original.

## Instrucciones

1. **Revisa `docs/fuentes/`.**
   - Si está vacío o solo tiene el `README.md`, no hagas nada y avísame: seguimos con la plantilla normal (`INICIO-CON-IA.md`).
   - Si tiene documentos, léelos como **fuente de verdad**, sin editarlos ni moverlos.

2. **Genera `docs/contexto/proyecto.md`** como índice y síntesis:
   - Qué es el proyecto, actores, alcance y glosario.
   - Enlace al ERS y a cada caso de uso.
   - Reglas de negocio no obvias, citando el documento fuente.
   - Restricciones (legal, privacidad, accesibilidad, idioma).
   - Cada afirmación cita su fuente: `(docs/fuentes/ers.md#sección-3.2)`, `(CU-05)`, etc.

3. **Genera `docs/contexto/arquitectura.md`** con el stack y la estructura real:
   - Stack real (lenguajes, frameworks, BD, pruebas, infra).
   - Estilo y capas, módulos y límites.
   - Reglas de dependencia observadas en el código.
   - Convenciones de nombres, DTOs, errores, configuración, secretos.
   - Datos: modelo, migraciones, entornos.
   - API: estilo, contrato, versionado, seguridad, roles.
   - Pruebas: niveles, herramientas, cobertura.
   - Despliegue: contenedores, CI/CD, entornos, observabilidad.

4. **Compara el flujo de trabajo existente** con `docs/reglas/` de la plantilla y dame una tabla:

| Aspecto | Actual | Plantilla | Acción |
|---|---|---|---|
| Ramas | ... | ... | adoptar / adaptar / no aplica |
| Commits | ... | ... | adoptar / adaptar / no aplica |
| Issues | ... | ... | adoptar / adaptar / no aplica |
| Tablero | ... | ... | adoptar / adaptar / no aplica |
| PR / Revisión | ... | ... | adoptar / adaptar / no aplica |
| CI / Verificación | ... | ... | adoptar / adaptar / no aplica |
| Definición de listo/terminado | ... | ... | adoptar / adaptar / no aplica |

5. **Marca** `[POR CONFIRMAR]` lo que no esté en los documentos y `[INFERIDO]` lo que deduzcas del código. **No inventes.**

6. **Espera mi confirmación** antes de cambiar cualquier documento. Propón los cambios en formato diff o como archivos completos, y yo decido.

## Formato de respuesta

Responde **solo** con:

1. Confirmación de qué documentos encontraste en `docs/fuentes/`.
2. Los dos documentos generados (`proyecto.md` y `arquitectura.md`) o los diffs propuestos.
3. La tabla de comparación adoptar/adaptar/no aplica.
4. Lista de `[POR CONFIRMAR]` e `[INFERIDO]`.
5. Preguntas concretas para resolver las dudas.

**No escribas código.** No borres, muevas ni renombres nada.

---

*Cuando yo confirme, aplicaremos los cambios y seguiremos con la configuración de GitHub y el primer issue.*
