# Especificación de Requisitos de Software (ERS)

Proyecto: `<Nombre>`
Versión: `0.1`
Fecha: `<FECHA>`
Estado: `Borrador / Validado / En desarrollo`

---

## 1. Introducción

### 1.1 Propósito
<Qué cubre este documento y para quién.>

### 1.2 Alcance
<Qué funcionalidades y subsistemas incluye. Qué NO incluye.>

### 1.3 Definiciones, acrónimos y abreviaturas
| Término | Definición |
|---|---|
| `[Término]` | `[Definición]` |

### 1.4 Referencias
- `[Documento 1]`
- `[Estándar / Norma]`

### 1.5 Resumen
<Visión general de la estructura del documento.>

---

## 2. Descripción general

### 2.1 Perspectiva del producto
<Si es independiente, parte de un sistema mayor, reemplaza a otro, etc.>

### 2.2 Funciones del producto
<Lista de alto nivel de lo que hace el sistema.>

### 2.3 Características de los usuarios
| Perfil | Conocimiento técnico | Frecuencia de uso |
|---|---|---|
| `[Perfil]` | `[Nivel]` | `[Frecuencia]` |

### 2.4 Restricciones generales
- Hardware, software, red, seguridad, privacidad, regulatorias, idiomas.

### 2.5 Suposiciones y dependencias
- `[Suposición 1]`
- `[Dependencia 1]`

---

## 3. Requisitos funcionales

> Cada requisito: ID único, descripción, prioridad, criterios de aceptación.

### 3.1 `<Módulo 1>`

| ID | Requisito | Prioridad | Criterios de aceptación |
|---|---|---|---|
| `RF-01` | `<Descripción>` | Imprescindible/Importante/Deseable | `[CA-01]`, `[CA-02]` |

### 3.2 `<Módulo 2>`
...

---

## 4. Requisitos no funcionales (Calidad)

Trazables a ISO/IEC 25010:2023.

| ID | Característica | Subcaracterística | Requisito | Prioridad | Verificación |
|---|---|---|---|---|---|
| `RNF-01` | Seguridad | Confidencialidad | `<Regla concreta>` | Imprescindible | `[Prueba / Evidencia]` |

---

## 5. Interfaces

### 5.1 Interfaces de usuario
- Pantallas, flujos, mockups, estándares de usabilidad, accesibilidad (WCAG).

### 5.2 Interfaces de hardware
- Si aplica.

### 5.3 Interfaces de software (API)
- Endpoints, contratos, protocolos, formatos, autenticación, versionado.

### 5.4 Interfaces de comunicación
- Red, puertos, protocolos, timeouts.

---

## 6. Modelo de datos

### 6.1 Entidades principales
| Entidad | Atributos clave | Relaciones |
|---|---|---|
| `[Entidad]` | `[Atributos]` | `[Relaciones]` |

### 6.2 Diagrama Entidad-Relación
<Enlace a diagrama o PlantUML en `docs/fuentes/`.>

### 6.3 Diccionario de datos
| Tabla | Columna | Tipo | Nullable | Clave | Descripción |
|---|---|---|---|---|---|
| `[Tabla]` | `[Columna]` | `[Tipo]` | Sí/No | PK/FK/UK | `[Desc]` |

---

## 7. Casos de uso

| ID | Nombre | Actor principal | Descripción breve |
|---|---|---|---|
| `CU-01` | `[Nombre]` | `[Actor]` | `[Qué hace]` |

> El detalle de cada caso de uso va en `docs/fuentes/cu-XX.md` o en la Issue correspondiente.

---

## 8. Requisitos de migración / transición
- Datos existentes, compatibilidad, capacitación, despliegue escalonado.

---

## 9. Anexos

- Glosario completo
- Matriz de trazabilidad (RF → CU → Pruebas)
- Actas de validación

---

*Este documento se queda en `docs/fuentes/ers.md` como fuente original. La síntesis de reglas de negocio y alcance va en `docs/contexto/proyecto.md`.*
