---
name: Caso de Uso
about: Especificación de caso de uso 1:1 con el análisis y diseño técnico para el Agente de IA.
title: "CU-NN: [Nombre del Caso de Uso]"
labels: ["caso-de-uso"]
---

<!--
================================================================================
GUÍA RÁPIDA:
1. Esta Issue es el contrato funcional y técnico. La IA NO debe inventar nombres
   de clases, endpoints, tablas ni campos que no estén especificados aquí.
2. El agente debe respetar estrictamente `AGENTS.md`, `CLAUDE.md` y `docs/`.
3. Reemplaza todos los textos entre corchetes `[...]` antes de crear la Issue.
4. El código va como en la matriz de trazabilidad: `CU-NN` (ej: `CU-09`)
   (en el título `CU-09`, en la rama `CU09`). Es el mismo caso de uso en ambos.
5. Agrega una etiqueta de área (`app`, `domain`, `data`, `ui`, `db`, `infra`, `docs`, `qa`)
   y una de prioridad (`imprescindible`, `importante`, `deseable`) según
   docs/reglas/estandar-issues.md.
================================================================================
-->

## 1. Información General

* **Código:** `CU-NN` <!-- Ej: CU-09 (Crear préstamo) -->
* **Sprint:** `Sprint [1-6]`
* **Actor Principal:** `[Nombre del Rol]` <!-- Ej: Prestamista -->
* **Descripción:** `[Qué permite hacer este caso de uso, para quién y con qué objetivo de negocio]`
* **Dependencias:** `[Ninguna / Depende de #XX]`

### Precondiciones

1. `[Precondición 1]` <!-- Ej: El usuario ha iniciado sesión. -->
2. `[Precondición 2]`

### Postcondiciones

1. `[Postcondición 1]` <!-- Ej: Se persiste un nuevo documento en la colección prestamos vinculado al uid del creador. -->
2. `[Postcondición 2]` <!-- Ej: El préstamo queda registrado con estado PENDIENTE y monto en centavos. -->

---

## 2. Escenario Básico (Flujo Principal Actor - Sistema)

1. El **[Actor Principal]** accede a la sección `"[Ruta o Menú en UI]"` y pulsa el botón **"`[Texto del Botón]`"**.
2. El **Sistema** despliega `[la pantalla / el diálogo / la vista]` solicitando:
   - `[Etiqueta del campo 1]` (`nombrePropiedad1`: `[tipo de dato, restricciones, ej: texto, máx. 13 caracteres]`)
   - `[Etiqueta del campo 2]` (`nombrePropiedad2`: `[valores permitidos / enum, ej: PENDIENTE, ACEPTADO, RECHAZADO]`)
   - `[Etiqueta del campo 3]` (`nombrePropiedad3`: `[obligatorio / opcional]`)
3. El **[Actor Principal]** completa los datos requeridos y pulsa **"`[Texto del Botón de Envío]`"**.
4. El **Sistema** valida el formato de los campos y verifica `[regla de negocio o unicidad]`.
5. El **Sistema** asigna por defecto `[valores iniciales]` y la fecha/hora actual, guarda el documento en Firestore y refleja los datos en pantalla.
6. El **Sistema** `[cierra el diálogo / limpia el formulario]`, muestra una notificación de éxito y actualiza `[la lista / el detalle en pantalla]`.

---

## 3. Escenarios Alternativos (Excepciones y Reglas de Negocio)

* **4a. Campos obligatorios vacíos o formato inválido:**
  - **Condición:** Si `[campo1]`, `[campo2]` están vacíos o no cumplen `[restricción]`.
  - **Comportamiento:** El Sistema rechaza la operación e informa en pantalla el campo exacto con error sin borrar los demás datos.
* **4b. Conflicto de negocio / Registro duplicado:**
  - **Condición:** Si `[condición de duplicidad o violación de regla de negocio]`.
  - **Comportamiento:** El Sistema devuelve un error de dominio y muestra el mensaje exacto: *"`[Mensaje de error]`"*.
* **4c. Recurso relacionado no encontrado:**
  - **Condición:** Si el `[recursoId]` enviado no existe.
  - **Comportamiento:** El Sistema muestra el mensaje *"`[Mensaje de error]`"* y regresa a `[pantalla anterior]`.

---

## 4. Análisis de Robustez y Diseño Técnico (Contrato Estricto para IA)

Marca con [x] las capas que toca este Caso de Uso y especifica los nombres exactos respetando la estructura del repositorio (ver `docs/contexto/arquitectura.md`).

### 4.1. Objetos Boundary (UI Compose)

- [ ] **Pantalla (`presentation/[paquete]/`):**
  - `[Nombre]Screen.kt`: `[descripción de campos, botones y estados de carga/error]`.
  - `[Nombre]ViewModel.kt`: expone `[Nombre]UiState`, maneja eventos y llama a los casos de uso.
  - `[Nombre]UiState`: estado inmutable `[campos, errores, cargando]`.

### 4.2. Objetos Control (Dominio y Datos)

- [ ] **Caso de uso (`domain/caso/`):**
  - `[Nombre]Caso.kt`: lógica de negocio, validaciones y reglas de dominio.
- [ ] **Repositorio (`domain/repositorio/` y `data/repositorio/`):**
  - Contrato `[Nombre]Repositorio` e implementación sobre Firestore.
- [ ] **Modelo (`domain/modelo/`):**
  - `[Nombre]`: campos, enums y reglas de validación.
- [ ] **Mapper (`data/mapper/`):**
  - Conversión entre documento Firestore y modelo de dominio.

### 4.3. Objetos de Datos y Firestore

- [ ] **Colección Firestore (`[nombre-coleccion]/{id}`):**
  - Campos `[campo: tipo, ...]` (ver `docs/db/estructura.md`).
- [ ] **Reglas de seguridad:**
  - `[quién puede leer / escribir qué]` (ver `docs/db/reglas-seguridad.md`).

### 4.4. Requisitos de Calidad Aplicables

- [ ] **Capacidad de interacción (Operabilidad / Protección contra errores / Inclusividad):**
  - Mensajes exactos en español desde `strings.xml` (es/en), accesibilidad con TalkBack (`contentDescription`), contraste WCAG AA y objetivos táctiles de al menos 48dp.
- [ ] **Seguridad (Confidencialidad / Integridad / Autenticidad):**
  - Autenticación con Firebase, verificación de pertenencia en las reglas de Firestore, sin datos sensibles en logs.
- [ ] **Fiabilidad (Ausencia de fallos / Tolerancia a fallos):**
  - Manejo de errores de red y modo offline (ADR-0004), bloqueo de escrituras críticas sin conexión y errores de dominio mediante `Resultado`.
- [ ] **Mantenibilidad:**
  - KDoc solo donde aporte; cero comentarios obvios; sin código muerto; respeto estricto de capas (`presentation` → `domain` ← `data`).

---

## 5. Criterios de Aceptación y Pruebas Requeridas (CI/CD)

- [ ] **Prueba unitaria:** JUnit, casos de uso y ViewModel (flujo principal y errores).
- [ ] **Prueba de UI (si aplica):** Compose UI test en `androidTest` sobre emulador.
- [ ] **Prueba de integración (si aplica):** emulador de Firestore o pruebas de reglas de seguridad.
- [ ] **Prueba de QA:** caso de prueba funcional documentado en el issue, ejecutado sin defectos críticos ni altos.
