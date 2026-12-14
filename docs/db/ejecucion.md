# Base de datos: ejecución

Cómo preparar Cloud Firestore para PrestApp. El proyecto Firebase aún no existe; estos pasos se ejecutan en la fase de implementación.

## 1. Crear el proyecto Firebase

1. Entrar a la consola de Firebase y crear un proyecto (por ejemplo `prestapp-dev`).
2. Registrar una app Android con el paquete `com.prestapp.app`.
3. Descargar `google-services.json` y guardarlo en `app/` (ignorado por Git).

## 2. Habilitar servicios

| Servicio | Configuración |
|---|---|
| Authentication | Habilitar proveedor **Correo electrónico/contraseña** |
| Cloud Firestore | Crear base de datos en modo producción, región cercana (por ejemplo `southamerica-east1`) |
| Cloud Messaging | Se habilita con el proyecto; requiere backend para enviar (ver `docs/infra/estructura.md`) |

## 3. Aplicar el modelo

El modelo está documentado en `docs/db/estructura.md`. Firestore no requiere scripts de creación de esquema: las colecciones aparecen con el primer documento.

## 4. Reglas e índices

Cuando se implementen:

```powershell
firebase login
firebase use prestapp-dev
firebase deploy --only firestore:rules
firebase deploy --only firestore:indexes
```

Los archivos previstos son `firestore.rules` y `firestore.indexes.json` en la raíz del proyecto.

## 5. Emulador local (recomendado para pruebas)

Requiere Firebase CLI y Java:

```powershell
firebase emulators:start --only auth,firestore
```

La app se conecta al emulador durante las pruebas (`[POR DEFINIR]` la configuración exacta en Gradle).

## 6. Datos de prueba

No se precargan datos de catálogo. Para pruebas se crean usuarios y préstamos desde la app o desde el emulador.

> Estado actual: pendiente. No hay proyecto Firebase ni código que consuma Firestore.
