# PrestApp

Aplicación Android para registrar y dar seguimiento a préstamos de dinero entre personas de confianza, sin necesidad de llevar cuentas escritas o mentales.

PrestApp permite gestionar contactos, crear préstamos entre contactos aceptados, seguir su ciclo de vida (aceptación, reporte de pago y confirmación) y conservar un historial permanente. Se apoya en Firebase: Authentication para las cuentas, Cloud Firestore como fuente de verdad y Cloud Messaging para las notificaciones.

## Estado

En desarrollo. Ya existe el proyecto Android en `app/` con el registro de usuario, el inicio de sesión y la conservación de la sesión.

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

### Comandos

```bash
./gradlew assembleDebug testDebugUnitTest lint
```

En Windows usa `.\gradlew.bat`. Para ejecutar la app, ábrela en Android Studio o usa `installDebug` con un dispositivo o emulador conectado.

## Estructura

```text
.
├── .github/                  plantillas de issues y Pull Requests
├── app/                      código de la aplicación Android
├── docs/
│   ├── contexto/             proyecto, arquitectura y trazabilidad
│   ├── fuentes/              documentación original del proyecto
│   ├── android/              documentación del área Android
│   ├── db/                   modelo Firestore y reglas de seguridad
│   ├── infra/                Firebase, CI y despliegue
│   ├── scrum/                transición a Scrum y artefactos de sprint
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
- [Trazabilidad](docs/contexto/matriz-trazabilidad.md)
- [Reglas de trabajo](docs/reglas/)

---

Desarrollado por Jeimy Sánchez.
