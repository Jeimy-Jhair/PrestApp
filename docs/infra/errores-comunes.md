# Infraestructura: errores comunes

## `google-services.json` de otro proyecto

**Causa:** el archivo corresponde a un paquete o proyecto Firebase distinto.
**Solución:** verificar que el paquete registrado sea `com.prestapp.app` y descargar el archivo del proyecto correcto (`dev` o `prod`).

## La app se conecta al proyecto equivocado

**Causa:** se mezclan `google-services.json` de `dev` y `prod`.
**Solución:** definir sabores de compilación (`debug`/`release`) o reemplazar el archivo de forma consciente. Nunca versionar el archivo.

## `Authentication failed: invalid API key`

**Causa:** clave de API restringida o proyecto deshabilitado.
**Solución:** revisar las restricciones de la clave en Google Cloud Console y el estado del proyecto.

## Las notificaciones no llegan

**Causas posibles:**
- No hay backend que envíe FCM (la app no puede usar credenciales de servidor).
- Token FCM ausente o vencido en `tokensFcm`.
- Permiso de notificaciones denegado en Android 13+.

**Solución:** revisar `docs/infra/estructura.md` y `docs/db/estructura.md`. Recordar que el estado del préstamo se consulta en Firestore aunque la notificación falle (RF-042).

## Error al firmar el release

**Causa:** keystore ausente, contraseña incorrecta o `keyAlias` mal configurado.
**Solución:** revisar la configuración local de firma (no se versiona) y las credenciales en `local.properties` o variables de entorno.

## Play Console rechaza el AAB

**Causa:** `versionCode` repetido, firma incorrecta, política de privacidad faltante o permisos declarados de más.
**Solución:** incrementar `versionCode`, usar la misma clave de firma y revisar la ficha y la declaración de seguridad de datos.

## SHA-1 no registrado

**Causa:** funciones de autenticación que lo requieren (por ejemplo, si se agrega Google Sign-In o App Check) o verificación de la app.
**Solución:** obtenerlo con `./gradlew signingReport` y registrarlo en Firebase. Para correo/contraseña no es obligatorio.
