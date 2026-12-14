# Checklist: Proyecto nuevo

Completa este checklist al iniciar un proyecto desde la plantilla.

## 1. Identidad del proyecto

- [ ] Nombre del proyecto
- [ ] Una línea de propósito
- [ ] ¿Es académico o producto?
- [ ] ¿Qué problema resuelve y para quién?

## 2. Stack y arquitectura

- [ ] Backend: lenguaje, framework, versión
- [ ] Frontend: framework, lenguaje, versión
- [ ] Base de datos: motor, versión
- [ ] Pruebas: herramientas por nivel
- [ ] Infraestructura: Docker, CI/CD, despliegue
- [ ] Estilo arquitectónico: monolito en capas, modular, hexagonal, microservicios
- [ ] Módulos principales y límites
- [ ] Reglas de dependencia

## 3. Dominio

- [ ] Actores y roles
- [ ] Conceptos principales y glosario
- [ ] Reglas de negocio no obvias
- [ ] Restricciones: legal, privacidad, accesibilidad, idioma

## 4. Documentación

- [ ] `docs/contexto/proyecto.md` completado
- [ ] `docs/contexto/arquitectura.md` completado
- [ ] Si hay documentos existentes: colocados en `docs/fuentes/`
- [ ] Documentos de área creados (`docs/backend/`, `docs/frontend/`, `docs/db/`) según stack

## 5. GitHub

- [ ] Repo creado desde template
- [ ] Rama por defecto: `develop`
- [ ] Labels creadas (tipo, área, prioridad, severidad)
- [ ] Milestones creados (Incremento 1, 2, 3, Cierre)
- [ ] GitHub Projects (Kanban) configurado con columnas: Backlog, Por hacer, En progreso, En revisión, En QA, Hecho
- [ ] Rulesets en `main` y `develop` (PR obligatorio, checks requeridos, force push bloqueado)
- [ ] Dependabot y CodeQL habilitados
- [ ] Descripción y topics en el repo

## 6. Primer issue

- [ ] Issue tipo "caso de uso" o "tarea" creado para el primer entregable
- [ ] Rama creada desde `develop`
- [ ] Primer commit con `chore: inicia proyecto`

## 7. Verificación

- [ ] `docs/plantilla/INICIO-CON-IA.md` pegado en la IA y completado
- [ ] Comandos de verificación definidos en `arquitectura.md`
- [ ] `.env` configurado localmente
- [ ] Proyecto levanta y pruebas pasan en local

---

**Firmado:** _______________ **Fecha:** _______________
