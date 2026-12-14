# Aplicación Cobransas

la aplicación consiste en lo siguinente en donde mantenga un registro e inteccion con las personas que realizan un prestame entre sí, optimizando la productividad y llevando un registro desde un movil sin necesidad de llevar registros escritos o mentales.

## Posibles Módulos

módulo de contactos

## Pantallas

Aquí en las pantallas el boceto inicial panteado es el siguiente:

### Pantalla 1 Inicio de sesión  

-Correo  
-Contraseña  V
-Entrar  
-Registrarse  

### Pantalla 2 Inicio

Saludo  
Tarjetas de Resumen  
Nuevo prestamo

### Pantalla 3 Nuevo préstamo  

-Persona  
-Monto  
-Descripción  
-Fecha  
-Guardar  

### Pantalla 4 Préstamos que hice, Ejemplo

Pedro  
$10  
Pendiente  
Hace 3 días  

### Pantalla 5 Préstamos que debo  

Juan  
$10  
Botón  
He pagado

### Pantalla 6

Confirmación  
Pedro indica que ya pagó.  
Aceptar  
No he recibido  

### Pantalla 7 Historial  

Todos los préstamos.  
Nunca se eliminan.  
Solo cambian de estado.

### Pantalla 8 Perfil

Nombre  
Correo  
Cerrar sesión.

![Imagen de Referencia](imagenes/foto_ref_pres.jpg)

## Arquitectura

Dentro de la arquitectura de propone un modelo inicial pero estable

![Arquiectura Inicial](imagenes/arqui.png)

## Propuesta de avance del Pryecto

### Propuest 1

1. Definir los requisitos funcionales y no funcionales.  
2. Diseñar la arquitectura de la aplicación.  
3. Modelar la base de datos.  
4. Crear los diagramas UML (casos de uso, clases y secuencia).  
5. Diseñar la interfaz en Figma.  
6. Implementar la autenticación.  
7. Implementar el módulo de préstamos.  
8. Implementar las notificaciones.  
9. Probar la aplicación con dos usuarios reales.  
10. Publicarla para que puedas instalarla en cualquier teléfono Android.  

### Propuesta 2

1. Análisis de Requisitos (este prompt).
2. Arquitectura del Sistema (MVVM, paquetes, capas, Firebase, flujo de datos).
3. Diseño de Base de Datos Firestore (colecciones, documentos, relaciones y reglas de seguridad).
4. Diseño UI/UX en Figma (pantallas, navegación, componentes y Material Design 3).
5. Diagramas UML (casos de uso, clases, secuencia, actividades y estados).
6. Desarrollo Android (Kotlin + Jetpack Compose + MVVM).
7. Integración con Firebase (Authentication, Firestore y Cloud Messaging).
8. Pruebas (unitarias, integración y pruebas funcionales).
9. Despliegue y publicación (firmado del APK/AAB, Play Console y buenas prácticas).

## Propuesta 3

Orden recomendado para PrestApp:

1. Modelo de datos  
Entidades derivadas del UML.  
Relaciones.  
Atributos.  
Estados.  
Identificadores.  
Historial y trazabilidad.  

2. Diseño de Cloud Firestore  
Colecciones.  
Documentos.  
Subcolecciones, si aplican.  
Índices.  
Relaciones entre documentos.  
Estrategia de consultas.  

3. Reglas de seguridad de Firebase  
Quién puede leer/escribir cada información.  
Protección de préstamos.  
Inmutabilidad.  
Privacidad de usuarios.  
Validación de transiciones de estado.  

4. Arquitectura de Android  
Kotlin.  
Jetpack Compose.  
MVVM/Clean Architecture, según lo que haya quedado definido en UML.  
Capas y responsabilidades.  
Repository.  
Manejo de estado.  

5. Arquitectura offline  
Datos locales.  
Caché.  
Sincronización con Firestore.  
Qué operaciones se bloquean sin conexión.  

6. Diseño de navegación y pantallas  
Navegación entre las 9 pantallas.  
Flujos principales.  
Estados de UI.  
Errores y estados de carga.  

7. Implementación  
Crear proyecto Android.  
Configurar Firebase.  
Authentication.  
Firestore.  
FCM.  
Persistencia local.  
Implementar funcionalidades según los RF.  

## Propuesta de Diagrama Arquitectónico

![Propuesta de Diagrama Arquitectónico](imagenes/diagra_arqui.png)

## Flujo para enviar la solucituda

![Propuesta de Diagrama Arquitectónico](imagenes/buscar_contacto.png)

## Ciclo de vida de un préstamo

![Propuesta de Diagrama Arquitectónico](imagenes/ciclo_prestamo.png)

## Matriz de comportamiento Offline

![Propuesta de Diagrama Arquitectónico](imagenes/matriz_offline.png)

## PrestApp deberá estar preparado para soportar internacionalización. El idioma inicial del sistema será español y se contempla inglés como segundo idioma.

## Flujo completo de lso casos de uso   que estan realizados  

![Propuesta de Diagrama Arquitectónico](imagenes/flujo_CU.png)

## Diagrama de Actividades

Dentro de los diagramas de actividades estan que se van a dividir en:
1. Autenticación y acceso -> Alta  
2. Gestion de contactos -> Alta
3. Gestión de Prestamo -> Muy Alta
4. Gestion de pago -> Muy Alta
5. Sincronización y modo offline -> Alta

## DIagrama UML Final

![Propuesta de Diagrama Arquitectónico](imagenes/UML.png)

## Diagramas de Componentes

### Arquitectura

![alt text](image.png)

## 2. Componentes definitivos
A. Aplicación Android
### <<component>> Interfaz de Usuario

Tecnologías:

Kotlin
Jetpack Compose

Responsabilidad:

Mostrar pantallas.
Recibir acciones del usuario.
Mostrar estados de préstamos.
Mostrar contactos.
Mostrar notificaciones.
Mostrar historial.
### <<component>> Autenticación

Responsabilidad:

Registro.
Inicio de sesión.
Cierre de sesión.
Recuperación de contraseña.
Cambio de contraseña.

Usa:

Firebase Authentication
### <<component>> Gestión de Usuarios

Responsabilidad:

Consultar usuario.
Gestionar perfil.
Consultar PrestApp ID.
Buscar mediante correo exacto o PrestApp ID.

Relacionado con la clase Usuario.

### <<component>> Gestión de Contactos

Responsabilidad:

Buscar usuarios.
Enviar solicitud.
Aceptar solicitud.
Rechazar solicitud.
Eliminar contacto.
Validar restricción de eliminación cuando existen préstamos activos.

Relacionado con:

Usuario
Contacto
SolicitudContacto
### <<component>> Gestión de Préstamos

Responsabilidad:

Crear préstamo.
Validar monto.
Aceptar préstamo.
Rechazar préstamo.
Cancelar préstamo.
Consultar préstamos.

Relacionado con:

Prestamo
EstadoPrestamo
Moneda
### <<component>> Gestión de Pagos

Responsabilidad:

Reportar pago.
Confirmar recepción.
Cambiar estado:
PENDIENTE_PAGO
        ↓
PAGO_REPORTADO
        ↓
PAGADO

Relacionado con Prestamo.

### <<component>> Consultas e Historial

Responsabilidad:

Consultar préstamos.
Consultar préstamos activos.
Consultar préstamos finalizados.
Consultar historial.

El historial no necesita convertirse en una clase del UML-5.

Es una funcionalidad de consulta sobre Prestamo.

### <<component>> Sincronización

Responsabilidad:

Detectar conectividad.
Sincronizar información.
Mantener información previamente sincronizada disponible offline.
Impedir operaciones que requieren conexión cuando está offline.

Importante:

No agregar Room porque todavía no está definido en el proyecto.

Firebase/Firestore ya proporciona persistencia offline en Android.

### <<component>> Notificaciones

Responsabilidad:

Generar/gestionar notificaciones de eventos.
Recibir notificaciones push.
Mostrar notificaciones al usuario.

Relacionado con:

Notificacion
TipoNotificacion

## 3. Componentes externos
### <<component>> Firebase Authentication

Servicio externo.

Responsable de:

Registro
Inicio de sesión
Recuperación de contraseña
Cambio de contraseña
### <<component>> Cloud Firestore

Servicio externo.

Responsable de almacenar:

Usuario
Contacto
SolicitudContacto
Prestamo
Notificacion

Y sus estados/timestamps.

### <<component>> Firebase Cloud Messaging

Servicio externo.

Responsable de:

Notificaciones push

## 4. Dependencias

![alt text](image-1.png)

## 5. Estructura final para dibujarlo en StarUML

![alt text](image-2.png)

![alt text](image-3.png)

## 6. Interfaces recomendadas

![alt text](image-4.png)

## 7. Versión final que recomiendo

![alt text](image-5.png)

