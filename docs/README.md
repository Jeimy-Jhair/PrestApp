# Documentación

## Para empezar

- [Primeros pasos](primeros-pasos.md): instalación, configuración y puesta en marcha.
- [Proyecto](contexto/proyecto.md): qué es PrestApp, dominio y reglas de negocio.
- [Arquitectura](contexto/arquitectura.md): stack, capas, módulos y convenciones.

## Por área

| Área | Estructura | Ejecución | Errores comunes |
|---|---|---|---|
| Android | [estructura](android/estructura.md) | [ejecución](android/ejecucion.md) | [errores comunes](android/errores-comunes.md) |
| Base de datos | [estructura](db/estructura.md) | [ejecución](db/ejecucion.md) | [errores comunes](db/errores-comunes.md) |
| Infraestructura | [estructura](infra/estructura.md) | [ejecución](infra/ejecucion.md) | [errores comunes](infra/errores-comunes.md) |

> El proyecto Android aún no existe en el repositorio; estos documentos describen lo acordado y se completan al implementar.

## Reglas de trabajo

- [Flujo de trabajo con Git](reglas/flujo-de-trabajo-git.md): ramas, Pull Requests, revisión y cierre de incrementos.
- [Estándar de commits](reglas/estandar-commits.md): formato de los mensajes y de los títulos de PR.
- [Estándar de GitHub Issues](reglas/estandar-issues.md): tipos, etiquetas, hitos, tablero y definición de terminado.
- [Uso de IA para escribir código](reglas/uso-de-ia.md): cómo debe quedar el código generado con IA.
- [Plan de transición a Scrum](scrum/plan-de-transicion.md): sprints, eventos y artefactos.

## Contexto del proyecto

- [Proyecto](contexto/proyecto.md): qué es, para quién, dominio y reglas de negocio.
- [Arquitectura](contexto/arquitectura.md): stack, capas, módulos y convenciones técnicas.
- [Matriz de trazabilidad](contexto/matriz-trazabilidad.md): RF ↔ CU ↔ RN ↔ UI.
- [Decisiones](contexto/decisiones/): ADRs.

## Documentación existente

- [Fuentes](fuentes/): documentación original del proyecto.
  - [Idea](fuentes/idea.md)
  - [ERS](fuentes/ers.md)
  - [Casos de uso](fuentes/casos-de-uso.md)

## Plantillas

- [Checklist proyecto nuevo](plantilla/CHECKLIST-NUEVO.md)
- [Checklist adopción](plantilla/CHECKLIST-ADOPCION.md)
- [Inicio con IA](plantilla/INICIO-CON-IA.md)
- [Adoptar con IA](plantilla/ADOPTAR-CON-IA.md)
- [Adaptar al stack](plantilla/ADAPTAR-AL-STACK.md)
- [Configurar GitHub](plantilla/CONFIGURAR-GITHUB.md)
- [Idea](plantilla/IDEA.md)
- [ERS](plantilla/ERS.md)
- [Caso de uso](plantilla/CASO-DE-USO.md)

## Estructura de esta carpeta

```
docs/
├── README.md                 este índice
├── primeros-pasos.md
├── fuentes/                  documentación original (no se edita)
│   ├── idea.md
│   ├── ers.md
│   └── casos-de-uso.md
├── contexto/
│   ├── proyecto.md
│   ├── arquitectura.md
│   ├── matriz-trazabilidad.md
│   └── decisiones/
│       ├── ADR-0001-registro-de-decisiones.md
│       └── ADR-0002 ... ADR-0008
├── android/
│   ├── estructura.md
│   ├── ejecucion.md
│   └── errores-comunes.md
├── db/
│   ├── estructura.md
│   ├── reglas-seguridad.md
│   ├── ejecucion.md
│   └── errores-comunes.md
├── infra/
│   ├── estructura.md
│   ├── ejecucion.md
│   └── errores-comunes.md
├── reglas/
│   ├── flujo-de-trabajo-git.md
│   ├── estandar-commits.md
│   ├── estandar-issues.md
│   └── uso-de-ia.md
├── scrum/
│   └── plan-de-transicion.md
└── plantilla/
    ├── CHECKLIST-NUEVO.md
    ├── CHECKLIST-ADOPCION.md
    ├── INICIO-CON-IA.md
    ├── ADOPTAR-CON-IA.md
    ├── ADAPTAR-AL-STACK.md
    ├── CONFIGURAR-GITHUB.md
    ├── IDEA.md
    ├── ERS.md
    └── CASO-DE-USO.md
```
