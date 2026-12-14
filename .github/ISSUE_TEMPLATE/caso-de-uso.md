---
name: Caso de Uso
about: Especificación de caso de uso 1:1 con el análisis y diseño técnico para el Agente de IA.
title: "[MÓDULO]-CUNN: [Nombre del Caso de Uso]"
labels: ["caso-de-uso"]
---

<!--
================================================================================
GUÍA RÁPIDA:
1. Esta Issue es el contrato funcional y técnico. La IA NO debe inventar nombres
   de clases, endpoints, tablas ni campos que no estén especificados aquí.
2. El agente debe respetar estrictamente `AGENTS.md`, `CLAUDE.md` y `docs/`.
3. Reemplaza todos los textos entre corchetes `[...]` antes de crear la Issue.
4. El código va como en el diagrama de casos de uso: `<MÓDULO>-CUNN`
   (`HR-CU01` bien, `HR-UC01` mal). Es el mismo en el título y en la rama.
5. Agrega una etiqueta de área (`back`, `front`, `db`, `infra`, `docs`)
   y una de prioridad (`imprescindible`, `importante`, `deseable`) según
   docs/reglas/estandar-issues.md.
================================================================================
-->

## 1. Información General

* **Código:** `[MÓDULO]-CUNN` <!-- Ej: CM-CU05 (Módulo: Comunidades y Miembros) -->
* **Iteración:** `Iteración [1-4]`
* **Actor Principal:** `[Nombre del Rol]` <!-- Ej: Responsable de Comunidad -->
* **Descripción:** `[Qué permite hacer este caso de uso, para quién y con qué objetivo de negocio]`
* **Dependencias:** `[Ninguna / Depende de #XX]`

### Precondiciones

1. `[Precondición 1]` <!-- Ej: El usuario ha iniciado sesión con el rol RESPONSABLE_COMUNIDAD. -->
2. `[Precondición 2]`

### Postcondiciones

1. `[Postcondición 1]` <!-- Ej: Se persiste un nuevo registro en la tabla miembros vinculado a comunidad_id. -->
2. `[Postcondición 2]` <!-- Ej: El miembro queda registrado con nivel = 'APRENDIZ', puntos_acumulados = 0 y activo = true. -->

---

## 2. Escenario Básico (Flujo Principal Actor - Sistema)

1. El **[Actor Principal]** accede a la sección `"[Ruta o Menú en UI]"` y pulsa el botón **"`[Texto del Botón]`"**.
2. El **Sistema** despliega `[el formulario / modal / vista]` solicitando:
   - `[Etiqueta del campo 1]` (`nombrePropiedad1`: `[tipo de dato, restricciones, ej: texto, máx. 13 caracteres]`)
   - `[Etiqueta del campo 2]` (`nombrePropiedad2`: `[valores permitidos / enum, ej: MASCULINO, FEMENINO, OTRO]`)
   - `[Etiqueta del campo 3]` (`nombrePropiedad3`: `[obligatorio / opcional]`)
3. El **[Actor Principal]** completa los datos requeridos y pulsa **"`[Texto del Botón de Envío]`"**.
4. El **Sistema** valida el formato de los campos y verifica `[regla de negocio o unicidad]`.
5. El **Sistema** asigna por defecto `[valores iniciales]` y la fecha/hora actual usando el `Clock` inyectado.
5. El **Sistema** guarda el registro y retorna el código HTTP `[201 Created / 200 OK]` con los datos del recurso.
6. El **Sistema** `[cierra el modal / limpia el formulario]`, muestra una notificación de éxito y actualiza `[la tabla / vista en pantalla]`.

---

## 3. Escenarios Alternativos (Excepciones y Reglas de Negocio)

* **4a. Campos obligatorios vacíos o formato inválido (HTTP 400 Bad Request):**
  - **Condición:** Si `[campo1]`, `[campo2]` están vacíos o no cumplen `[restricción]`.
  - **Comportamiento:** El Sistema rechaza la petición e informa en pantalla el campo exacto con error sin borrar los demás datos.
* **4b. Conflicto de negocio / Registro duplicado (HTTP 409 Conflict):**
  - **Condición:** Si `[condición de duplicidad o violación de regla de negocio]`.
  - **Comportamiento:** El Sistema lanza `ConflictoException` y muestra el mensaje exacto: *"`[Mensaje de error]`"*.
* **4c. Recurso relacionado no encontrado (HTTP 404 Not Found):**
  - **Condición:** Si el `[recursoId]` enviado no existe.
  - **Comportamiento:** El Sistema lanza `RecursoNoEncontradoException`.

---

## 4. Análisis de Robustez y Diseño Técnico (Contrato Estricto para IA)

Marca con [x] las capas que toca este Caso de Uso y especifica los nombres exactos respetando la estructura del repositorio (ver `docs/contexto/arquitectura.md`).

### 4.1. Objetos Boundary (Frontend / Cliente)

- [ ] **Feature (`features/[nombre-modulo]/`):**
  - `[NombreFormularioModal].tsx`: `[Descripción de inputs controlados, tipos de input, selects y botones]`.
  - `[NombreTablaOVista].tsx`: `[Descripción de columnas, badges visuales, estados de carga/error]`.
  - `[modulo]Api.ts`: Funciones `[crearRecurso(...)]` y `[listarRecursos(...)]`.
- [ ] **Página / Ruteo (`pages/`):**
  - Integración en `[NombrePage].tsx` o actualización en `App.tsx` (si aplica).

### 4.2. Objetos Control (Backend / API)

- [ ] **Controller (`controller/[Nombre]Controller.java`):**
  - `POST /api/[ruta-recurso]` -> Recibe `[CrearRecursoRequest]`, retorna `201 Created` con `[RecursoResponse]`.
  - `GET /api/[ruta-recurso]` -> Retorna `200 OK` con `List<[RecursoResponse]>`.
- [ ] **DTOs (`dto/`):**
  - `[CrearRecursoRequest]` (record con anotaciones de validación).
  - `[RecursoResponse]` (record).
- [ ] **Service (`service/` y `service/impl/`):**
  - Lógica de negocio, validación de duplicados, inyección por constructor.
- [ ] **Mapper (`mapper/`):**
  - Conversión entre entidad y records Request/Response.

### 4.3. Objetos Entity y Base de Datos

- [ ] **Migración Flyway (`db/migration/V[X]__[descripcion_snake_case].sql`):**
  - Creación/alteración de tabla con columnas, constraints (`PRIMARY KEY`, `FOREIGN KEY`, `UNIQUE`).
- [ ] **Entidad (`model/`):**
  - Mapeo de `@Entity` y `@Table`, enums y relaciones.
- [ ] **Repository (`repository/`):**
  - Interfaz que extiende `JpaRepository` y métodos de consulta derivados.

### 4.4. Requisitos de Calidad Aplicables

- [ ] **Capacidad de interacción (Operabilidad / Protección contra errores / Inclusividad):**
  - Validaciones cliente y servidor con mensajes exactos en español, campos con `<label>` y `aria-*`, contraste WCAG AA, responsive desde 360px.
- [ ] **Seguridad (Confidencialidad / Integridad / Autenticidad):**
  - `@PreAuthorize` exacta, verificación de pertenencia, sin exposición de entidades ni datos sensibles.
- [ ] **Fiabilidad (Ausencia de fallos / Tolerancia a fallos):**
  - `@Transactional` en service, `Clock` inyectado, `GlobalExceptionHandler` (RFC 9457 `ProblemDetail`).
- [ ] **Mantenibilidad:**
  - Javadoc en interfaces de `service` y reglas no obvias; CERO comentarios obvios; sin código muerto; respeto estricto de capas y features.

---

## 5. Criterios de Aceptación y Pruebas Requeridas (CI/CD)

- [ ] **Prueba unitaria de Servicio:** JUnit 5 + Mockito, verificando flujo principal y excepciones.
- [ ] **Prueba de Controlador:** `@WebMvcTest`, verificando respuestas `201/200` y errores `400/404/409`.
- [ ] **Prueba de Integración (si aplica):** `@SpringBootTest` + Testcontainers contra BD real.
- [ ] **Prueba de Componente Frontend:** Vitest + Testing Library + MSW, verificando renderizado, envío y mensajes de error.
- [ ] **Prueba de QA:** Caso de prueba funcional en Qase o similar, ejecutado sin defectos críticos ni altos.
