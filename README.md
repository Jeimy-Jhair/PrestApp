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

##Parte no automatizadas

- ☐ Verificar ramas: develop como default y crear main si falta
- ☐ gh auth refresh -s project (una vez por equipo, si vas a usar GitHub Projects)
- ☐ Labels: tipo, área, prioridad, severidad, estado
- ☐ Milestones: Incremento 1, 2, 3, Cierre (con fechas)
- ☐ Kanban (Projects): columnas Backlog / Por hacer / En progreso / En revisión / En QA / Hecho + workflow "Item closed → En QA"
- ☐ Rulesets en main y develop: PR obligatorio, checks requeridos, force push bloqueado
- ☐ PR settings: squash + merge commit, borrar rama al fusionar
- ☐ Dependabot alerts y security updates
- ☐ Dependabot: .github/dependabot.yml con tu stack
- ☐ Secret scanning + push protection (si tu plan lo permite)
- ☐ CodeQL (cuando exista código y tu plan lo permita)
- ☐ Workflows de CI reales + agregar esos checks a las rulesets
- ☐ Descripción y topics del repo nuevo (no se copian del template)
- ☐ Primer issue y moverlo a "Por hacer"
  
## Documentación

- [Documentación](docs/README.md)
- [Proyecto](docs/contexto/proyecto.md)
- [Arquitectura](docs/contexto/arquitectura.md)
- [Reglas de trabajo](docs/reglas/)

---

Desarrollado por Jeimy Sánchez.
