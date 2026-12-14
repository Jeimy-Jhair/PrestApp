# Infraestructura: estructura

PrestApp no tiene servidores propios: la infraestructura es Firebase más la distribución de la app Android.

## Componentes

| Componente | Servicio | Responsabilidad |
|---|---|---|
| Proyecto Firebase `dev` | Firebase | Desarrollo y pruebas |
| Proyecto Firebase `prod` | Firebase | Producción (`[POR CONFIRMAR]` si se separa desde el inicio) |
| Autenticación | Firebase Authentication | Cuentas, sesión, recuperación y cambio de contraseña |
| Base de datos | Cloud Firestore | Fuente de verdad y caché offline |
| Notificaciones | Firebase Cloud Messaging | Entrega de push |
| Backend de notificaciones | Cloud Functions u otro (`[POR CONFIRMAR]`) | Enviar FCM con credenciales de servidor; la app no puede hacerlo de forma segura |
| Distribución | Play Console / APK directo | Publicación de la app |
| CI/CD | GitHub Actions (`[POR CONFIRMAR]`) | Compilar, probar y analizar |
| Observabilidad | `[POR CONFIRMAR]` | No definida en la ERS |

## Entornos

```text
dev  → proyecto Firebase de desarrollo + APK de depuración
prod → proyecto Firebase de producción + AAB firmado en Play Console
```

## Diagrama de contexto

```text
Usuario Android
      │
      ▼
  PrestApp ──► Firebase Authentication
      │
      ├──────► Cloud Firestore (fuente de verdad + caché offline)
      │
      └──────► FCM ◄── Cloud Functions / backend (envío de push)
```

## Qué NO forma parte de la infraestructura

- Servidores propios, Docker, Kubernetes o bases de datos relacionales.
- Almacenamiento de comprobantes o archivos.
- Servicios de cámara, GPS o contactos del dispositivo.
