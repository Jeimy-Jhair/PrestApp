# PrestApp

Aplicación Android para registrar y dar seguimiento a préstamos de dinero entre personas de confianza, sin necesidad de llevar cuentas escritas o mentales.

PrestApp permite gestionar contactos, crear préstamos entre contactos aceptados, seguir su ciclo de vida (aceptación, reporte de pago y confirmación) y conservar un historial permanente. Se apoya en Firebase: Authentication para las cuentas, Cloud Firestore como fuente de verdad y Cloud Messaging para las notificaciones.

## Estado

En diseño y documentación. Todavía no existe código de la aplicación en este repositorio.

## Stack

- Android nativo: Kotlin + Jetpack Compose (Material 3), MVVM.
- Firebase: Authentication, Cloud Firestore y Cloud Messaging.
- Mínimo soportado: Android 7.0 (API 24).

## Uso

### Proyecto nuevo

Este repositorio ya fue adoptado: la documentación original está en `docs/fuentes/`.

Para retomar el trabajo:

1. Lee `docs/contexto/proyecto.md` y `docs/contexto/arquitectura.md`.
2. Revisa `docs/fuentes/` (idea, ERS y casos de uso).
3. Sigue `docs/reglas/` para ramas, commits e issues.

## Estructura

```text
.
├── .github/                  plantillas de issues y Pull Requests
├── docs/
│   ├── contexto/             proyecto, arquitectura y decisiones
│   ├── fuentes/              documentación original del proyecto
│   ├── android/              documentación del área Android
│   ├── db/                   modelo Firestore y reglas de seguridad
│   ├── infra/                Firebase, CI y despliegue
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
- [Trazabilidad](docs/contexto/matriz-trazabilidad.md)
- [Reglas de trabajo](docs/reglas/)

---

Desarrollado por Jeimy Sánchez.
