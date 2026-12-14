# Guía: Adaptar la plantilla al stack del proyecto

Esta guía explica cómo agregar la configuración específica del stack una vez definido en `docs/contexto/arquitectura.md`.

## 1. Documentos de área

Crea los documentos correspondientes a tu stack en `docs/`:

| Stack | Documentos a crear |
|---|---|
| Backend (Java/Spring) | `docs/backend/estructura.md`, `ejecucion.md`, `errores-comunes.md` |
| Frontend (React/Vite) | `docs/frontend/estructura.md`, `ejecucion.md`, `errores-comunes.md` |
| Base de datos | `docs/db/estructura.md`, `ejecucion.md`, `errores-comunes.md` |
| Infraestructura | `docs/infra/estructura.md`, `ejecucion.md`, `errores-comunes.md` |
| Móvil | `docs/mobile/estructura.md`, `ejecucion.md`, `errores-comunes.md` |

Usa como referencia los de `huertos-medicinales` y adapta nombres, comandos y convenciones.

## 2. Estructura de carpetas de código

Crea la estructura según la arquitectura definida. Ejemplos:

### Monolito Spring Boot + React (como huertos-medicinales)

```
backend/
├── src/main/java/com/<proyecto>/
│   ├── controller/
│   ├── service/ + impl/
│   ├── repository/
│   ├── model/
│   ├── dto/
│   ├── mapper/
│   ├── config/
│   └── exception/
├── src/main/resources/
│   ├── application.yml
│   ├── application-dev.yml
│   ├── application-prod.yml
│   └── db/migration/
├── src/test/
├── pom.xml
└── Dockerfile

frontend/
├── src/
│   ├── api/
│   ├── features/
│   ├── components/
│   ├── pages/
│   └── test/
├── package.json
├── vite.config.ts
├── Dockerfile
└── nginx.conf

docker-compose.yml
```

### Solo API (Spring Boot / Node / Go / Python)

```
src/
├── main/          # o cmd/, internal/, app/
├── test/
├── go.mod / pom.xml / package.json / requirements.txt
└── Dockerfile
```

### Solo Frontend (React / Vue / Svelte)

```
src/
├── api/
├── features/
├── components/
├── pages/
└── test/
package.json
vite.config.ts
Dockerfile
nginx.conf
```

## 3. GitHub Actions (CI)

Crea `.github/workflows/ci.yml` (o uno por área si es monorepo) basado en el stack.

### Backend Java (Maven)

```yaml
name: Backend
on:
  pull_request:
    branches: [main, develop]
    paths: ["backend/**", ".github/workflows/backend.yml"]
  push:
    branches: [main, develop]
    paths: ["backend/**", ".github/workflows/backend.yml"]
jobs:
  test:
    runs-on: ubuntu-latest
    defaults:
      run:
        working-directory: backend
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: "21"
          cache: maven
      - run: ./mvnw -B verify
```

### Frontend (Node + npm)

```yaml
name: Frontend
on:
  pull_request:
    branches: [main, develop]
    paths: ["frontend/**", ".github/workflows/frontend.yml"]
  push:
    branches: [main, develop]
    paths: ["frontend/**", ".github/workflows/frontend.yml"]
jobs:
  test:
    runs-on: ubuntu-latest
    defaults:
      run:
        working-directory: frontend
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-node@v4
        with:
          node-version: "22"
          cache: npm
          cache-dependency-path: frontend/package-lock.json
      - run: npm ci
      - run: npm run lint
      - run: npm run test:run
      - run: npm run build
```

> **Importante:** Si usas `paths:` en workflows requeridos, agrega un job `ci` que siempre corra (aunque sea `echo "ok"`) para evitar que los checks se queden en "Expected" y bloqueen el merge cuando el PR no toca esa carpeta.

## 4. Dependabot

Crea `.github/dependabot.yml` cuando existan gestores de dependencias:

```yaml
version: 2
updates:
  - package-ecosystem: "maven"
    directory: "/backend"
    schedule:
      interval: "weekly"
  - package-ecosystem: "npm"
    directory: "/frontend"
    schedule:
      interval: "weekly"
  - package-ecosystem: "github-actions"
    directory: "/"
    schedule:
      interval: "weekly"
```

## 5. Docker Compose

Si el proyecto usa múltiples servicios, crea `docker-compose.yml` con:

- Base de datos
- API
- Front (si aplica)
- Volúmenes persistentes
- Healthchecks
- Variables desde `.env`

## 6. Verificación local

Actualiza `docs/contexto/arquitectura.md` con los comandos exactos:

```markdown
## Comandos de verificación

- Levantar: `docker compose up -d --build` / `./mvnw spring-boot:run` / `npm run dev`
- Verificar (antes de terminar): `./mvnw verify` / `npm run lint && npm run test:run && npm run build`
- Pruebas: `./mvnw test` / `npm run test:run`
```

Y actualiza `AGENTS.md` con esos mismos comandos.

## 7. Primer issue técnico

Crea una tarea (`TAREA:`) para:

- Configurar el esqueleto del stack
- Agregar los workflows de CI
- Configurar Dependabot
- Verificar que el CI pasa en verde

Después, el primer caso de uso funcional.

---

*Esta guía se usa una vez por proyecto. Después, la arquitectura documentada en `arquitectura.md` es la fuente de verdad.*
