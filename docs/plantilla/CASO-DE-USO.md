# Caso de uso: <CÓDIGO> - <Nombre>

Código: `CU-NN` (ej: `CU-09`)
Sprint: `Sprint X`
Actor principal: `<Rol>`
Prioridad: `Imprescindible / Importante / Deseable`

---

## 1. Descripción

<Qué permite hacer este caso de uso, para quién y con qué objetivo de negocio.>

## 2. Precondiciones

1. `<Estado previo requerido 1>` <!-- Ej: sesión iniciada -->
2. `<Estado previo requerido 2>`

## 3. Postcondiciones

1. `<Qué cambia en el sistema si termina con éxito 1>`
2. `<Qué cambia en el sistema si termina con éxito 2>`

## 4. Flujo principal (Actor - Sistema)

1. El **<Actor>** accede a `<sección/pantalla>` y pulsa `<botón/acción>`.
2. El **Sistema** muestra `<pantalla/diálogo>` con los campos:
   - `<Campo 1>` (`tipo`, `restricciones`, `obligatorio/opcional`)
   - `<Campo 2>` (`tipo`, `valores permitidos`, `obligatorio/opcional`)
3. El **<Actor>** completa los datos y pulsa `<botón de envío>`.
4. El **Sistema** valida `<reglas de formato y negocio>`.
5. El **Sistema** asigna `<valores por defecto>` y fecha/hora actual.
6. El **Sistema** guarda el documento en Firestore y muestra `<datos en pantalla>`.
7. El **Sistema** `<cierra diálogo / limpia formulario>`, notifica éxito y actualiza `<vista>`.

## 5. Flujos alternativos / Excepciones

### 5a. `<Condición>`
- **Condición:** `<Campo vacío / formato inválido>`
- **Comportamiento:** El Sistema rechaza, informa el campo exacto, no borra lo demás.

### 5b. `<Condición>`
- **Condición:** `<Duplicado / Violación regla de negocio>`
- **Comportamiento:** El Sistema devuelve un error de dominio y muestra: *"<Mensaje exacto>"*.

### 5c. `<Condición>`
- **Condición:** `<Recurso relacionado no existe>`
- **Comportamiento:** El Sistema muestra *"<Mensaje exacto>"* y regresa a `<pantalla anterior>`.

## 6. Reglas de negocio

| Regla | Descripción |
|---|---|
| `<RN-01>` | `<Explicación>` |

## 7. Datos

### Entrada
| Campo | Tipo | Reglas |
|---|---|---|
| `<campo1>` | `<String/Int/Long/Enum>` | `<obligatorio, máx. N caracteres, enum: A|B|C>` |

### Salida
| Campo | Tipo | Descripción |
|---|---|---|
| `<campo1>` | `<Tipo>` | `<Qué representa>` |

### Colecciones tocadas
- `<coleccion 1>`: `<crear / leer / actualizar / borrar>`
- `<coleccion 2>`: `<...>`

## 8. Criterios de aceptación

- [ ] `<CA-01: Verificable, concreto, con dato de entrada y resultado esperado>`
- [ ] `<CA-02: ...>`
- [ ] `<CA-03: ...>`

## 9. Pruebas requeridas

- [ ] **Unitaria de caso de uso:** `<qué prueba>`
- [ ] **Unitaria de ViewModel:** `<qué prueba>`
- [ ] **UI Compose (si aplica):** `<qué prueba>`
- [ ] **Integración (si aplica):** `<qué prueba>`
- [ ] **QA funcional:** Caso de prueba documentado en el issue

## 10. Notas de implementación (técnicas)

- Capa/archivo donde vive la lógica: `<domain/caso/XxxCaso.kt>`
- Pantalla: `<presentation/xxx/XxxScreen.kt>` + `<XxxViewModel>`
- Colección Firestore: `<nombre-coleccion>`
- Reglas de seguridad: `<quién puede leer / escribir qué>`

---

*Este documento se queda en `docs/fuentes/cu-<NN>.md` como fuente original. La Issue en GitHub usa la plantilla `.github/ISSUE_TEMPLATE/caso-de-uso.md` que deriva de este formato.*
