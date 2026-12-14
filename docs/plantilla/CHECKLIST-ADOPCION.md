# Checklist: Adopción en proyecto existente

Sigue este checklist para adoptar el sistema de trabajo en un proyecto que ya tiene código y/o documentación.

## 1. Preparación

- [ ] Rama `chore/adopta-sistema-de-trabajo` creada desde la rama principal actual
- [ ] Copia selectiva de la **capa de proceso**:
  - [ ] `docs/reglas/` (4 archivos)
  - [ ] `AGENTS.md`
  - [ ] `CLAUDE.md`
  - [ ] `CONTRIBUTING.md`
  - [ ] `.github/ISSUE_TEMPLATE/` y `pull_request_template.md`
  - [ ] `.editorconfig`, `.gitattributes`, `.gitignore`, `.env.example`
  - [ ] `SECURITY.md`, `LICENSE`
- [ ] NO copies código de aplicación ni documentos de dominio

## 2. Documentación existente

- [ ] Coloca la documentación actual en `docs/fuentes/`:
  - [ ] Idea del proyecto
  - [ ] ERS / Especificación de requisitos
  - [ ] Casos de uso
  - [ ] Documentos del flujo de trabajo del equipo
  - [ ] Diagramas, glosarios, actas (en Markdown o texto)
- [ ] Si hay PDFs, conviértelos a `.md` antes de ponerlos ahí
- [ ] `docs/fuentes/README.md` leído y entendido

## 3. Síntesis con IA

- [ ] Pega `docs/plantilla/ADOPTAR-CON-IA.md` en tu asistente de IA
- [ ] La IA genera:
  - [ ] `docs/contexto/proyecto.md` (índice + síntesis, citando fuentes)
  - [ ] `docs/contexto/arquitectura.md` (stack real, capas, convenciones)
  - [ ] Tabla: adoptar / adaptar / no aplica (flujo de trabajo actual vs plantilla)
  - [ ] Marcas `[POR CONFIRMAR]` e `[INFERIDO]` donde corresponda
- [ ] Revisas y confirmas los cambios propuestos
- [ ] **No se borra, mueve ni reescribe** `docs/fuentes/` sin confirmación

## 4. Ajuste de reglas

- [ ] Compara tu flujo de trabajo actual con `docs/reglas/flujo-de-trabajo-git.md`
- [ ] Decide nivel de adopción:
  - Nivel 1 (Mínimo): Solo `AGENTS.md` + `docs/reglas/` + `CONTRIBUTING.md`
  - Nivel 2 (Documentado): + `proyecto.md` y `arquitectura.md`
  - Nivel 3 (Operativo): + `.github/` + labels + tablero + rulesets
- [ ] Documenta lo que se adapta y lo que no aplica en un ADR o en `docs/plantilla/ADOPCION.md`

## 5. GitHub (solo si Nivel 3)

- [ ] Labels creadas/actualizadas
- [ ] Milestones creados
- [ ] GitHub Projects (Kanban) configurado
- [ ] Rulesets en `main` y `develop`
- [ ] Dependabot y CodeQL

## 6. Verificación

- [ ] `docs/plantilla/ADOPTAR-CON-IA.md` completado y confirmado
- [ ] Primer issue creado con la nueva plantilla
- [ ] Rama de trabajo creada y primer commit
- [ ] CI pasa (adaptar workflows al stack existente)

## 7. Merge

- [ ] PR de `chore/adopta-sistema-de-trabajo` hacia rama principal
- [ ] Revisión y aprobación
- [ ] Merge con squash

---

**Firmado:** _______________ **Fecha:** _______________
