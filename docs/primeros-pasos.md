# Primeros pasos

Qué instalar, cómo clonar, configurar el `.env` y levantar el proyecto.

## 1. Prerrequisitos

| Herramienta | Versión | Quién la necesita |
|---|---|---|
| Git | Reciente | Todos |
| Docker Desktop | Reciente, con WSL 2 | Si el proyecto usa Docker |
| JDK | Según stack | Backend JVM |
| Node.js | LTS | Frontend / Tooling |

## 2. Clonar y preparar

```powershell
gh repo create mi-proyecto --template <usuario>/plantilla-proyecto --private --clone
cd mi-proyecto
Copy-Item .env.example .env
# Edita .env con tus valores
```

## 3. Completar la plantilla

### Proyecto nuevo

1. Abre `docs/plantilla/CHECKLIST-NUEVO.md` y complétalo.
2. Pega `docs/plantilla/INICIO-CON-IA.md` en tu asistente de IA.
3. La IA te pregunta el stack, la arquitectura y el dominio.
4. Completa `docs/contexto/proyecto.md` y `docs/contexto/arquitectura.md`.
5. Crea la estructura del stack y el primer issue.
6. Configura GitHub con `docs/plantilla/CONFIGURAR-GITHUB.md`.

### Proyecto existente

1. Sigue `docs/plantilla/CHECKLIST-ADOPCION.md`.
2. Coloca la documentación existente en `docs/fuentes/`.
3. Pega `docs/plantilla/ADOPTAR-CON-IA.md` en tu asistente de IA.
4. La IA genera `proyecto.md` y `arquitectura.md` citando fuentes.
5. Confirma y crea issues desde los casos de uso.

## 4. Levantar

El comando depende del stack. Ver `docs/contexto/arquitectura.md` o la guía del área correspondiente:

- Back: `docs/backend/ejecucion.md`
- Front: `docs/frontend/ejecucion.md`
- Base de datos: `docs/db/ejecucion.md`

Si usa Docker Compose:

```powershell
docker compose up -d --build
```

## 5. Verificar antes de terminar

Corre los comandos de verificación de tu stack (los define `docs/contexto/arquitectura.md`):

```powershell
# Ejemplos
./mvnw verify                # Backend Java
npm run lint && npm run test:run && npm run build  # Frontend
```

## 6. Configuración recomendada de Windows

```powershell
git config --global core.longpaths true
Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned
```

Clona en una carpeta corta y **fuera de OneDrive** (ej: `C:\dev\`).

## 7. Errores comunes

- `docker` no reconocido → abre Docker Desktop y espera a que inicie.
- Puerto ocupado → cambia el puerto en `.env` o libera el que usa.
- `Filename too long` → `git config --global core.longpaths true`.
