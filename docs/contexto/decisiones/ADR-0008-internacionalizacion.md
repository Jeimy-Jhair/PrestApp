# ADR-0008: Internacionalización es/en

**Estado:** Aceptado

## Contexto

La ERS exige que PrestApp esté preparado para internacionalización: español como idioma inicial e inglés como segundo idioma, sin cambiar la lógica de la aplicación.

## Decisión

Usar los recursos de Android: `res/values/strings.xml` para español (idioma por defecto) y `res/values-en/strings.xml` para inglés. Ningún texto visible se escribe en el código; también se traducen mensajes de error de dominio, estados del préstamo y notificaciones.

## Consecuencias

### Positivas
- Cambio de idioma sin tocar lógica.
- Fácil agregar otros idiomas creando otra carpeta `values-xx`.

### Negativas
- Toda cadena nueva debe agregarse en dos archivos.
- Los nombres de los estados guardados en Firestore no se traducen: se traduce su etiqueta visible.

### Riesgos
- Textos olvidados en el código. Mitigación: revisión y lint (`HardcodedText`).

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| Solo español | No cumple RNF-016/RNF-017. |
| Librería externa de i18n | Innecesaria: Android ya lo resuelve. |

## Enlaces

- docs/fuentes/ers.md RNF-016, RNF-017
- docs/android/estructura.md
