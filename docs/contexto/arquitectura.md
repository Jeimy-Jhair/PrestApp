# Arquitectura: <Nombre del proyecto>

<Una línea: estilo, stack principal y decisión clave.>

---

## 1. Stack

| Capa | Tecnología | Versión | Notas |
|---|---|---|---|
| Backend | `[POR DEFINIR]` | | |
| Frontend | `[POR DEFINIR]` | | |
| Base de datos | `[POR DEFINIR]` | | |
| Pruebas | `[POR DEFINIR]` | | |
| Infraestructura | `[POR DEFINIR]` | | |
| Observabilidad | `[POR DEFINIR]` | | |

## 2. Estilo y capas

- **Estilo:** `[Monolito en capas / Modular / Hexagonal / Microservicios / Serverless]`
- **Capas principales:**
  1. `[Capa 1]` → `[Responsabilidad]`
  2. `[Capa 2]` → `[Responsabilidad]`
  3. `[Capa 3]` → `[Responsabilidad]`

> Ejemplo monolito en capas: `Controller → Service → Repository → DB`.

## 3. Módulos y límites

| Módulo | Responsabilidad | Qué NO hace |
|---|---|---|
| `[Módulo 1]` | `[Qué gestiona]` | `[Qué delega]` |

## 4. Reglas de dependencia

- `[Regla 1]` (ej: Controller no accede a Repository).
- `[Regla 2]` (ej: Una feature no importa de otra).
- `[Regla 3]` (ej: Entidades no se exponen en la API).

## 5. Convenciones

| Aspecto | Convención |
|---|---|
| Nombres del dominio | Español (`registrarComunidad`) |
| Sufijos técnicos | Inglés (`Controller`, `Service`, `Request`, `Response`) |
| DTOs | `record` (o equivalente) |
| Validación | Bean Validation / Zod / equivalente |
| Errores | `ProblemDetail` (RFC 9457) / `ApiError` unificado |
| Configuración | Archivos por entorno + variables de entorno (`.env`) |
| Secretos | Solo en `.env`, nunca en código ni repo |
| Inyección | Constructor (`@RequiredArgsConstructor` / DI nativa) |
| Logging | Logger estructurado, no `System.out` / `console.log` |
| Fechas | `Clock` inyectable para pruebas |

## 6. Datos

| Aspecto | Decisión |
|---|---|
| Modelo | `[Diagrama o referencia a ERS]` |
| Migraciones | Flyway / Liquibase / scripts versionados |
| Esquema | `ddl-auto: validate` (Hibernate no crea) |
| Entornos | `dev`, `test`, `prod` con configs separadas |
| Datos de catálogo | Migraciones de `INSERT` separadas de estructura |

## 7. API

| Aspecto | Decisión |
|---|---|
| Estilo | REST / GraphQL / gRPC |
| Contrato | OpenAPI 3 / Schema |
| Versionado | URL (`/api/v1/`) / Header |
| Errores | `ProblemDetail` con `detail`, `errores` por campo |
| Seguridad | JWT / OAuth2 / Session + `@PreAuthorize` |
| Roles | `[Lista de roles]` |

## 8. Pruebas

| Nivel | Herramientas | Qué prueba |
|---|---|---|
| Unitaria | JUnit 5 + Mockito / Vitest | Reglas de negocio, sin Spring / sin BD |
| Controller / API | `@WebMvcTest` / Supertest | Rutas, validaciones, códigos HTTP, seguridad |
| Integración | `@SpringBootTest` + Testcontainers / Playwright | Flujo completo contra BD real |
| E2E | Playwright / Cypress | Flujos críticos de usuario |
| Cobertura mínima | JaCoCo ≥ 80% / Vitest ≥ 75% | Configurada en CI |

## 9. Despliegue

| Aspecto | Decisión |
|---|---|
| Contenedores | Docker / Docker Compose / Kubernetes |
| CI/CD | GitHub Actions / GitLab CI |
| Entornos | `dev` → `staging` → `prod` |
| Puertos | Definidos en `.env` |
| Observabilidad | Actuator + Prometheus / Logs / Traces |
| Healthchecks | `/actuator/health` + probes |

## 10. Decisiones (ADRs)

- [ADR-0001: Registro de decisiones](decisiones/ADR-0001-registro-de-decisiones.md)

## 11. Cómo describir algo nuevo (Instrucciones para la IA)

**Nueva pieza técnica:**
- Capa donde vive y responsabilidad única.
- Entradas (request, parámetros, dependencias) y salidas (response, eventos, efectos).
- Dependencias permitidas (qué importa, qué NO importa).
- Archivos exactos que se crean o modifican.
- Prueba que la cubre (nivel, herramienta, caso).

**Nuevo patrón o regla:**
- Se registra en esta sección o en la que corresponda.
- Se crea un ADR en `decisiones/ADR-NNN.md`.

**Cambio de regla existente:**
- Se actualiza este documento.
- Se actualiza `AGENTS.md` si afecta a la IA.
- Se crea ADR si es decisión arquitectónica.

**Principios:**
- No se agregan dependencias ni capas sin acordarlo en el issue.
- Reutiliza lo que existe antes de crear.
- Cita la decisión o convención que aplica.

## 12. Documentos por área (se crean cuando exista el stack)

- `docs/backend/estructura.md`, `ejecucion.md`, `errores-comunes.md`
- `docs/frontend/estructura.md`, `ejecucion.md`, `errores-comunes.md`
- `docs/db/estructura.md`, `ejecucion.md`, `errores-comunes.md`
- `docs/infra/estructura.md`, `ejecucion.md`, `errores-comunes.md`
