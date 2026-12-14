# ADR-0003: MVVM por capas

**Estado:** Aceptado

## Contexto

La ERS exige el patrón MVVM con Kotlin y Jetpack Compose. Hay que definir cómo se separan la interfaz, la lógica de presentación y el acceso a datos para que la app sea mantenible y probable.

## Decisión

Usar **MVVM con capas**: `UI (Compose) → ViewModel → Dominio (casos de uso) → Datos (repositorios) → Firebase`. El dominio es Kotlin puro, sin dependencias de Android ni Firebase, y expone interfaces de repositorio que datos implementa.

## Consecuencias

### Positivas
- La lógica de negocio (transiciones, montos, roles) se prueba sin emulador ni Firebase.
- La UI solo consume estado y emite acciones.
- Cambiar un datasource no afecta pantallas ni reglas.

### Negativas
- Más archivos y mapeos entre documentos Firestore y modelos de dominio.
- Curva inicial mayor para un equipo pequeño.

### Riesgos
- Sobre-ingeniería si se crean capas vacías. Mitigación: cada caso de uso existe solo si tiene lógica o lo comparten varias pantallas.

## Alternativas consideradas

| Alternativa | Por qué no |
|---|---|
| MVVM "plano" con ViewModel llamando a Firestore | Acopla la UI a Firebase y dificulta las pruebas; no cumple la separación pedida. |
| Arquitectura hexagonal completa con muchos módulos | Excesiva para una sola app en el MVP. |
| MVI estricto | La ERS pide MVVM; se puede usar estado unidireccional dentro de MVVM. |

## Enlaces

- docs/fuentes/ers.md#2.1, #2.4
- docs/contexto/arquitectura.md
- docs/android/estructura.md
