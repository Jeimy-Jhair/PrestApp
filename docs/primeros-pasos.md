# Primeros pasos

Qué instalar, cómo preparar el entorno y cómo poner en marcha PrestApp.

## 1. Prerrequisitos

| Herramienta | Versión | Quién la necesita |
|---|---|---|
| Git | Reciente | Todos |
| Android Studio | Reciente | Desarrollo de la app |
| JDK | 17 o 21 | Compilar Android (el JDK 25 no es compatible con Android Gradle Plugin) |
| Android SDK | API 24 mínimo | Compilar y ejecutar |
| Firebase CLI | Reciente | Reglas, índices y emulador (`[POR CONFIRMAR]`) |

## 2. Clonar y preparar

```powershell
git clone <url-del-repositorio>
cd PrestApp
Copy-Item .env.example .env
# Edita .env solo si usas scripts locales
```

La app Android se configura con `google-services.json` y `local.properties`, no con `.env`. Ambos archivos son locales y están ignorados por Git.

## 3. Documentación del proyecto

1. Lee `docs/contexto/proyecto.md` y `docs/contexto/arquitectura.md`.
2. Revisa la documentación original en `docs/fuentes/` (idea, ERS y casos de uso).
3. Consulta `docs/contexto/matriz-trazabilidad.md` para ubicar cada requisito.
4. Sigue `docs/reglas/` para ramas, commits e issues.

## 4. Levantar

El proyecto Android todavía no existe en el repositorio. Cuando se cree:

- Android: `docs/android/ejecucion.md`
- Base de datos: `docs/db/ejecucion.md`
- Infraestructura: `docs/infra/ejecucion.md`

## 5. Verificar antes de terminar

Los comandos de verificación se definen cuando exista el proyecto Gradle y se documentan en `AGENTS.md` y `docs/android/ejecucion.md`:

```powershell
./gradlew lint testDebugUnitTest assembleDebug
```

## 6. Configuración recomendada de Windows

```powershell
git config --global core.longpaths true
Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned
```

Clona en una carpeta corta y **fuera de OneDrive** (ej: `C:\dev\`).

## 7. Errores comunes

- `SDK location not found` → define `ANDROID_HOME` o `local.properties`.
- Error de JDK → configura JDK 17/21 en Android Studio y `JAVA_HOME`.
- `google-services.json` faltante → descárgalo del proyecto Firebase (`docs/infra/ejecucion.md`).
- `Filename too long` → `git config --global core.longpaths true`.
