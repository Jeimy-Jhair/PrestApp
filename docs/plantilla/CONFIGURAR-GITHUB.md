# Guía: Configurar GitHub en un proyecto nuevo

Pasos para dejar listo el repositorio tras crearlo desde la plantilla.

## 1. Rama por defecto

En *Settings → General → Default branch*: cambia a **`develop`**.

> Necesario para que `Closes #<número>` funcione al fusionar en `develop` y para que los PR se abran hacia `develop` por defecto.

## 2. Labels (Etiquetas)

En *Issues → Labels → New label*, crea estas etiquetas base:

### Tipo
| Nombre | Color | Descripción |
|---|---|---|
| `caso-de-uso` | `#0075ca` | Caso de uso funcional |
| `bug` | `#d73a4a` | Defecto |
| `tarea` | `#006b75` | Tarea técnica |
| `calidad` | `#5319e7` | Requisito de calidad (RNF) |

### Área
| Nombre | Color | Descripción |
|---|---|---|
| `app` | `#1d76db` | App Android y navegación |
| `domain` | `#5319e7` | Dominio y casos de uso |
| `data` | `#fbca04` | Datos y Firebase |
| `ui` | `#e99695` | Pantallas y componentes |
| `db` | `#bfd4f2` | Firestore: modelo y reglas |
| `infra` | `#c2e0c6` | Infraestructura / CI |
| `docs` | `#bfdadc` | Documentación |
| `qa` | `#f9d0c4` | QA / Pruebas |

### Prioridad
| Nombre | Color | Descripción |
|---|---|---|
| `imprescindible` | `#b60205` | Debe estar en este incremento |
| `importante` | `#d93f0b` | Debería estar |
| `deseable` | `#fbca04` | Si hay tiempo |

### Severidad (solo defectos)
| Nombre | Color | Descripción |
|---|---|---|
| `sev:crítica` | `#b60205` | Bloquea flujo crítico o pierde datos |
| `sev:alta` | `#d93f0b` | Función no sirve, hay workaround |
| `sev:media` | `#fbca04` | Funciona mal o incómodo |
| `sev:baja` | `#0e8a16` | Detalle visual o de texto |

### Estado especial
| Nombre | Color | Descripción |
|---|---|---|
| `bloqueado` | `#666666` | No puede avanzar |
| `necesita-info` | `#fbca04` | Falta información para continuar |

> Puedes usar `gh label create` en batch si tienes muchos repos.

## 3. Milestones (Hitos)

En *Issues → Milestones → New milestone*, crea:

| Título | Descripción | Fecha límite |
|---|---|---|
| `Sprint 1` | Fundación técnica y primer flujo vertical | `[FECHA]` |
| `Sprint 2` | Identidad y acceso | `[FECHA]` |
| `Sprint 3` | Contactos y solicitudes | `[FECHA]` |
| `Sprint 4` | Núcleo de préstamos y dinero | `[FECHA]` |
| `Sprint 5` | Notificaciones y seguimiento | `[FECHA]` |
| `Sprint 6` | Integración, calidad y MVP | `[FECHA]` |
| `Cierre` | Entrega final / Release | `[FECHA]` |

## 4. GitHub Projects (Tablero Kanban)

1. En la org o perfil: *Projects → New project → Board*.
2. Nombre: `<Proyecto> - Kanban`.
3. Columnas (en orden):
   - **Backlog**
   - **Por hacer**
   - **En progreso**
   - **En revisión**
   - **En QA**
   - **Hecho**
4. En *Workflows → Item closed*: activa *Move to column "En QA"*.
5. En *Settings → Fields*: añade campo *Iteration* si quieres agrupar por milestone (opcional).

## 5. Rulesets (Protección de ramas)

En *Settings → Rules → Rulesets → New branch ruleset*, crea dos:

### Ruleset para `main`
- **Target:** `main` (Branch name pattern)
- **Restrict deletions:** ✓
- **Require a pull request before merging:** ✓
  - Required approvals: **0** (equipo de una persona; el autor puede fusionar su propio PR)
- **Require status checks to pass:** ✓
  - Busca y selecciona los checks de tu CI (ej: `CI`)
- **Block force pushes:** ✓
- **Block branch creation:** (opcional) ✓

### Ruleset para `develop`
- **Target:** `develop` (Branch name pattern)
- **Restrict deletions:** ✓
- **Require a pull request before merging:** ✓
  - Required approvals: **0** (equipo de una persona)
- **Require status checks to pass:** ✓
  - Mismos checks que `main`
- **Block force pushes:** ✓

> **Ojo:** Si tus workflows tienen `paths:` y son checks requeridos, un PR que no toca esas carpetas deja el check en "Expected" y **bloquea el merge**. Solución: agrega un job `ci` que siempre corra (aunque sea `run: echo "ok"`) en el workflow, o quita el `paths:` de los workflows requeridos.

## 6. Pull Request settings

En *Settings → General → Pull Requests*:
- ✓ Allow squash merging
- ✓ Allow merge commits
- ✗ Allow rebase merging
- ✓ Automatically delete head branches

## 7. Releases

Cuando haya una entrega:
1. En *Releases → Create a new release*:
   - Tag: `v0.1.0` (SemVer)
   - Target: `main`
   - Title: `Release v0.1.0 - Incremento 1`
   - Description: lista de casos de uso y cambios
   - ✓ Set as latest release
2. O desde CLI:
   ```bash
   gh release create v0.1.0 --title "Release v0.1.0" --notes "..."
   ```

## 8. Dependabot y CodeQL

En *Settings → Security & analysis*:
- ✓ Dependency graph
- ✓ Dependabot alerts
- ✓ Dependabot security updates
- ✓ Code scanning (CodeQL)
- ✓ Secret scanning
- ✓ Secret scanning push protection

Crea `.github/dependabot.yml` (ver `ADAPTAR-AL-STACK.md`).

## 9. Descripción y Topics del repo

En *Settings → General*:
- **Description:** `<Una línea: qué es el proyecto>`
- **Website:** (opcional)
- **Topics:** `android`, `kotlin`, `jetpack-compose`, `firebase`, `calidad-de-software`, etc. (según stack)

## 10. Verificación final

- [ ] Rama por defecto = `develop`
- [ ] Labels creadas
- [ ] Milestones creados
- [ ] Tablero Kanban con 6 columnas y workflow a "En QA"
- [ ] Rulesets en `main` y `develop` con checks requeridos
- [ ] PR settings correctos
- [ ] Dependabot + CodeQL + Secret scanning
- [ ] Descripción y topics
- [ ] Primer issue creado y en tablero

---

*Esta guía se ejecuta una vez por proyecto. Guárdala en `docs/plantilla/` para la próxima vez.*
