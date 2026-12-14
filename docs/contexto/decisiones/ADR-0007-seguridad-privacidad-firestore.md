# ADR-0007: Seguridad y privacidad en Firestore

**Estado:** Aceptado

## Contexto

PrestApp maneja datos personales (nombre real, apellido, correo) e información financiera entre dos partes. La ERS exige que cada usuario acceda solo a lo suyo o a los préstamos en los que participa, que no se expongan datos personales innecesariamente y que las contraseñas no se almacenen en Firestore.

## Decisión

Separar los datos en un **perfil privado** (`usuarios/{uid}`, solo el dueño) y un **perfil público mínimo** (`perfilesPublicos/{uid}` con PrestApp ID y nombre mostrado). La búsqueda exacta usa `indicesUsuarios/{clave}` con `get` permitido y `list` denegado. Las reglas de Firestore validan propiedad, participación, inmutabilidad y transiciones de estado. Las contraseñas quedan solo en Firebase Authentication.

## Consecuencias

### Positivas
- Un usuario no puede listar ni leer correos, nombres reales o préstamos ajenos.
- La privacidad por minimización queda reflejada en el modelo, no solo en la UI.
- Las reglas son la última barrera aunque la app sea modificada.

### Negativas
- Duplicar nombre mostrado y PrestApp ID en dos colecciones exige mantenerlas consistentes.
- Las reglas son más complejas y requieren pruebas con el emulador.

### Riesgos
- Alguna validación no se puede hacer con reglas (contacto existente, préstamos activos). Mitigación: transacciones en la app y evaluar Cloud Functions.
- Índices de búsqueda que permitan enumerar usuarios. Mitigación: negar `list` y no incluir datos sensibles en el índice.

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| Un solo documento de usuario legible por todos | Expone correo y nombre real (viola RN-028). |
| Todo el control en la app | Un cliente modificado podría leer o escribir datos ajenos. |
| Backend propio con autorización | Fuera del alcance del MVP (ADR-0002). |

## Enlaces

- docs/fuentes/ers.md RNF-001 a RNF-007, RN-028, RN-029
- docs/db/estructura.md
- docs/db/reglas-seguridad.md
