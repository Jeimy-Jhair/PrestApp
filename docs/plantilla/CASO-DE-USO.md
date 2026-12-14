# Caso de uso: <CÓDIGO> - <Nombre>

Código: `<MÓDULO>-CUNN` (ej: `CM-CU01`)
Iteración: `Iteración X`
Actor principal: `<Rol>`
Prioridad: `Imprescindible / Importante / Deseable`

---

## 1. Descripción

<Qué permite hacer este caso de uso, para quién y con qué objetivo de negocio.>

## 2. Precondiciones

1. `<Estado previo requerido 1>`
2. `<Estado previo requerido 2>`

## 3. Postcondiciones

1. `<Qué cambia en el sistema si termina con éxito 1>`
2. `<Qué cambia en el sistema si termina con éxito 2>`

## 4. Flujo principal (Actor - Sistema)

1. El **<Actor>** accede a `<sección/pantalla>` y pulsa `<botón/acción>`.
2. El **Sistema** muestra `<formulario/modal/vista>` con los campos:
   - `<Campo 1>` (`tipo`, `restricciones`, `obligatorio/opcional`)
   - `<Campo 2>` (`tipo`, `valores permitidos`, `obligatorio/opcional`)
3. El **<Actor>** completa los datos y pulsa `<botón de envío>`.
4. El **Sistema** valida `<reglas de formato y negocio>`.
5. El **Sistema** asigna `<valores por defecto>` y fecha/hora actual.
6. El **Sistema** guarda y retorna `HTTP 201/200` con `<datos del recurso>`.
7. El **Sistema** `<cierra modal / limpia formulario>`, notifica éxito y actualiza `<vista>`.

## 5. Flujos alternativos / Excepciones

### 5a. `<Condición>` (HTTP 400 Bad Request)
- **Condición:** `<Campo vacío / formato inválido>`
- **Comportamiento:** El Sistema rechaza, informa el campo exacto, no borra lo demás.

### 5b. `<Condición>` (HTTP 409 Conflict)
- **Condición:** `<Duplicado / Violación regla de negocio>`
- **Comportamiento:** El Sistema lanza `ConflictoException`, muestra mensaje: *"<Mensaje exacto>"*.

### 5c. `<Condición>` (HTTP 404 Not Found)
- **Condición:** `<Recurso relacionado no existe>`
- **Comportamiento:** El Sistema lanza `RecursoNoEncontradoException`.

## 6. Reglas de negocio

| Regla | Descripción |
|---|---|
| `<RN-01>` | `<Explicación>` |

## 7. Datos

### Entrada (Request)
| Campo | Tipo | Reglas |
|---|---|---|
| `<campo1>` | `<String/Int/Date/Enum>` | `<@NotBlank, @Size, @Past, enum: A|B|C>` |

### Salida (Response)
| Campo | Tipo | Descripción |
|---|---|---|
| `<campo1>` | `<Tipo>` | `<Qué representa>` |

### Entidades tocadas
- `<Entidad 1>`: `<crear / leer / actualizar / borrar>`
- `<Entidad 2>`: `<...>`

## 8. Criterios de aceptación

- [ ] `<CA-01: Verificable, concreto, con dato de entrada y resultado esperado>`
- [ ] `<CA-02: ...>`
- [ ] `<CA-03: ...>`

## 9. Pruebas requeridas

- [ ] **Unitaria de servicio:** `<qué prueba>`
- [ ] **Controller / API:** `<qué prueba>`
- [ ] **Integración (si aplica):** `<qué prueba>`
- [ ] **Componente Frontend:** `<qué prueba>`
- [ ] **QA funcional:** Caso de prueba en Qase / hoja de pruebas

## 10. Notas de implementación (técnicas)

- Capa/archivo donde vive la lógica: `<service/impl/XxxServiceImpl.java>`
- Endpoint: `POST /api/<recurso>`
- DTOs: `<XxxRequest>`, `<XxxResponse>`
- Migración: `V<N>__<descripcion>.sql`
- Seguridad: `@PreAuthorize("hasRole('ROL')")`

---

*Este documento se queda en `docs/fuentes/cu-<NN>.md` como fuente original. La Issue en GitHub usa la plantilla `.github/ISSUE_TEMPLATE/caso-de-uso.md` que deriva de este formato.*
