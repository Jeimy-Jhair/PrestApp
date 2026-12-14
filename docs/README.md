# Documentación

## Para empezar

- [Primeros pasos](primeros-pasos.md): instalación, `.env`, levantar el proyecto.

## Por área

| Área | Estructura | Ejecución | Errores comunes |
|---|---|---|---|
| Back | `docs/backend/estructura.md` | `docs/backend/ejecucion.md` | `docs/backend/errores-comunes.md` |
| Front | `docs/frontend/estructura.md` | `docs/frontend/ejecucion.md` | `docs/frontend/errores-comunes.md` |
| Base de datos | `docs/db/estructura.md` | `docs/db/ejecucion.md` | `docs/db/errores-comunes.md` |

> Los documentos por área se crean cuando el proyecto tiene ese stack. Ver `docs/contexto/arquitectura.md`.

## Reglas de trabajo

- [Flujo de trabajo con Git](reglas/flujo-de-trabajo-git.md): ramas, Pull Requests, revisión y cierre de incrementos.
- [Estándar de commits](reglas/estandar-commits.md): formato de los mensajes y de los títulos de PR.
- [Estándar de GitHub Issues](reglas/estandar-issues.md): tipos, etiquetas, hitos, tablero y definición de terminado.
- [Uso de IA para escribir código](reglas/uso-de-ia.md): cómo debe quedar el código generado con IA.

## Contexto del proyecto

- [Proyecto](contexto/proyecto.md): qué es, para quién, dominio y reglas de negocio.
- [Arquitectura](contexto/arquitectura.md): stack, capas, módulos y convenciones técnicas.

## Documentación existente

- [Fuentes](fuentes/): documentación original del proyecto (idea, ERS, casos de uso, flujos de trabajo).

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
├── fuentes/                  documentación existente del proyecto
├── contexto/
│   ├── proyecto.md
│   ├── arquitectura.md
│   └── decisiones/
│       └── ADR-0001-registro-de-decisiones.md
├── reglas/
│   ├── flujo-de-trabajo-git.md
│   ├── estandar-commits.md
│   ├── estandar-issues.md
│   └── uso-de-ia.md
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
