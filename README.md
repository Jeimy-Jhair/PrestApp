# plantilla-proyecto

Plantilla base para iniciar proyectos con el sistema de trabajo documentado: reglas de Git, commits, issues, tablero Kanban, QA, uso de IA y contexto para asistentes.

No incluye código de aplicación: el stack se agrega en cada proyecto y se documenta en `docs/contexto/arquitectura.md`.

## Uso

### Proyecto nuevo

```powershell
gh repo create mi-proyecto --template <usuario>/plantilla-proyecto --private --clone
```

Después:

1. Completa `docs/plantilla/CHECKLIST-NUEVO.md`.
2. Pega `docs/plantilla/INICIO-CON-IA.md` en tu asistente de IA.
3. Configura GitHub con `docs/plantilla/CONFIGURAR-GITHUB.md`.

### Proyecto existente

1. Sigue `docs/plantilla/CHECKLIST-ADOPCION.md`.
2. Coloca la documentación existente en `docs/fuentes/`.
3. Pega `docs/plantilla/ADOPTAR-CON-IA.md` en tu asistente.

## Estructura

```text
.
├── .github/                  plantillas de issues y Pull Requests
├── docs/
│   ├── contexto/             proyecto y arquitectura
│   ├── fuentes/              documentación existente del proyecto
│   ├── plantilla/            guías y plantillas de documentos
│   └── reglas/               flujo de Git, commits, issues y uso de IA
├── AGENTS.md                 reglas para asistentes de IA
├── CLAUDE.md                 adaptador para Claude Code
├── CONTRIBUTING.md           enlaces a las reglas de trabajo
└── SECURITY.md               cómo reportar un problema de seguridad
```

## Documentación

- [Documentación](docs/README.md)
- [Proyecto](docs/contexto/proyecto.md)
- [Arquitectura](docs/contexto/arquitectura.md)
- [Reglas de trabajo](docs/reglas/)

---

Desarrollado por Jeimy Sánchez.
