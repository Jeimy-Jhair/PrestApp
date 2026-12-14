
**Sistema de Gestión de Préstamos (PrestApp)**

` `**Especificación de Requisitos de Software (ERS)**

**Versión 1.0**
|||
| :- | :- |
|||
|

**Tabla de Contenidos**

1. [**Introducción**	3](#_toc_250011)
   1. [Propósito	3](#_toc_250010)
   1. [Alcance	3](#_toc_250009)
   1. [Definiciones, Acrónimos y Abreviaturas	3](#_toc_250008)
1. [**Descripción General**	4](#_toc_250007)
   1. [Perspectiva del Producto	4](#_toc_250006)
   1. Funciones Principales	4
   1. Usuario del Sistema	5
   1. [Restricciones	5](#_toc_250005)
   1. Reglas del Dominio del Problema	6
1. [**Especificación de Requisitos**	7](#_toc_250004)
   1. [Interfaces Externas	7](#_toc_250003)
   1. [Requisitos Funcionales	8](#_toc_250002)
   1. [Requisitos No Funcionales	10](#_toc_250001)
   1. Reglas del Negocio	11
1. **Modelo de Análisis y Diseño**	11
   1. [Diagrama de Casos de Uso	11](#_toc_250000)
   1. Matriz de Trazabilidad	14
1. **Anexos**	14
1. **Referencias**	15



1. # <a name="_toc_250011"></a>**Introducción**
   1. ## <a name="_toc_250010"></a>**Propósito**
El propósito del presente documento es describir los requisitos funcionales y no funcionales, así como las características de los usuarios y las restricciones del Sistema de Gestión de Préstamos. El sistema está diseñado para gestionar un sistema de prestamos personales entre personas de un circulo social, que permite mantener un registro detallado de cada préstamo realizado.

Este documento proporcionara una visión común y clara de las funciones y características esperadas del sistema. Asimismo, permitirá mantener la trazabilidad entre los requisitos definidos, los modelos de análisis y diseño, y su posterior implementación en el código fuente. La información contenida en esta especificación constituye la base para el desarrollo del sistema y para la validación de que la solución implementada satisface las necesidades planteadas para el proyecto.  
1. ## **Alcance**
La presente aplicación Préstamos es un sistema móvil para Android la cual se centra en el préstamo de dinero entre usuarios registrados que mantienen una relación de “confianza” mediante contactos aceptamos mutuamente.

El sistema permitirá registrar prestamos, gestionar su ciclo de vida y mantener un historial permanente de todas las transacciones realizadas por el usuario. El proceso inicia con la creación del préstamo por parte del prestamista, la aceptación o rechazo por parte del deudor, el reporte de pago realizado y la confirmación final del pago por el prestamista.

Además, la aplicación incorporará un módulo de gestión de contactos, autenticación de usuarios mediante correo electrónico y contraseña, sincronización de la información en la nube y envío de notificaciones para informar eventos relevantes relacionados con contactos y préstamos.
1. ## <a name="_toc_250008"></a>**Definiciones, Acrónimos y Abreviaturas**
A continuación, se presentan los términos empleados a lo largo del presente documento:

- Prestamista: Usuario que registra un préstamo de dinero hacia otro usuario.
- Deudor: Usuario que recibe un préstamo y adquiere la obligación de devolver el dinero.
- Préstamo: Registro de una transacción de dinero entre dos usuarios que sigue un flujo de estados hasta su finalización.
- Contacto: Relación mutua entre dos usuarios que han aceptado una solicitud de contacto y pueden interactuar mediante préstamos.
- Solicitud de Contacto: Petición enviada por un usuario para establecer una relación de contacto con otro usuario registrado.
- Historial: Registro permanente de todos los préstamos realizados, rechazados, cancelados y pagados.
- Firebase Authentication: Servicio utilizado para autenticar usuarios mediante correo electrónico y contraseña.
- Claud Firestore: Base de datos NoSQL utilizada para almacenar la información de la aplicación.
- Firebase Cloud Messaging (FCM): Servicio utilizado para el envío de notificaciones push entre usuarios.
- MVP: Minimum Viable Product.
- ERS: Especificación de Requisitos de Software (Software Requirements Specification).
- IEEE: Estándar utilizado como guía para la elaboración de la Especificación de Requisitos de Software.
- UML: Lenguaje Unificado de Modelado (Unified Modeling Language).
- CU: Caso de Uso.
- RD: Regla del Dominio.


1. # <a name="_toc_250007"></a>**Descripción General**
   1. ## <a name="_toc_250006"></a>**Perspectiva del Producto**
**PrestApp** es una aplicación móvil desarrollada para la plataforma Android cuyo propósito es facilitar la gestión de préstamos personales de dinero entre usuarios registrados que mantienen una relación de confianza mediante contactos.

La aplicación funciona como un sistema independiente basado en una arquitectura cliente-servidor. El cliente corresponde a la aplicación móvil desarrollada en Kotlin utilizando Jetpack Compose, mientras que los servicios de autenticación, almacenamiento de información y notificaciones son proporcionados por la plataforma Firebase.

El sistema permite que los usuarios registren préstamos, gestionen su estado durante todo su ciclo de vida y mantengan un historial permanente de las transacciones realizadas. Asimismo, incorpora un mecanismo de validación mutua, en el cual tanto el prestamista como el deudor participan en las distintas etapas del proceso para garantizar la confiabilidad de la información registrada.

La interacción entre los componentes del sistema se realiza de la siguiente manera:

- La autenticación de usuarios se gestiona mediante Firebase Authentication. 
- La información de usuarios, contactos y préstamos se almacena en Cloud Firestore. 
- Las notificaciones de eventos relevantes se envían mediante Firebase Cloud Messaging (FCM). 
- La interfaz de usuario se implementa utilizando Jetpack Compose bajo una arquitectura MVVM, favoreciendo la separación de responsabilidades y la mantenibilidad del código.

De esta manera, PrestApp proporciona una plataforma centralizada para registrar, consultar y dar seguimiento a préstamos personales sin intervenir en la transferencia real del dinero, limitándose al registro y control del proceso entre las partes involucradas.
1. ## **Funciones del Producto**
El Sistema de Gestión de Cobranza contiene cinco funciones principales que están entrelazadas dentro de la lógica del sistema, PrestApp contiene estas funciones principales:

1) Gestión de usuarios
- Registro de nuevos usuarios mediante correo electrónico y contraseña. 
- Inicio y cierre de sesión. 
- Recuperación de contraseña. 
- Administración de la información del perfil. 
1) Gestión de contactos
- Búsqueda de usuarios registrados mediante correo electrónico. 
- Envío de solicitudes de contacto. 
- Recepción de solicitudes de contacto. 
- Aceptación o rechazo de solicitudes. 
- Consulta de la lista de contactos aceptados. 
- Eliminación de contactos cuando no existan préstamos activos entre las partes. 
1) Gestión de préstamos
- Creación de préstamos entre contactos aceptados. 
- Consulta de préstamos realizados. 
- Consulta de préstamos recibidos. 
- Aceptación o rechazo de préstamos. 
- Cancelación de préstamos pendientes de aceptación. 
- Reporte de pago por parte del deudor. 
- Confirmación del pago por parte del prestamista. 
- Actualización automática del estado del préstamo. 
1) Gestión del historial
- Consulta permanente de préstamos pagados. 
- Consulta de préstamos cancelados. 
- Consulta de préstamos rechazados. 
- Conservación del historial completo de préstamos. 
1) Gestión de notificaciones
- Notificación de solicitudes de contacto. 
- Notificación de aceptación de contactos. 
- Notificación de nuevos préstamos. 
- Notificación de aceptación o rechazo de préstamos. 
- Notificación del reporte de pago. 
- Notificación de la confirmación del pago.
  1. ## **Características de Usuario**
PrestApp cuenta con un único tipo de usuario: el **Usuario Registrado**. Dependiendo del contexto, este podrá asumir diferentes roles durante el ciclo de vida de un préstamo.

**Usuario Registrado**

Es toda persona que dispone de una cuenta activa en la aplicación y ha iniciado sesión correctamente. Tiene acceso a todas las funcionalidades permitidas por el sistema, de acuerdo con las reglas de negocio establecidas.

Durante la interacción con la aplicación, un usuario puede desempeñar los siguientes roles:

- Prestamista: usuario que registra un préstamo de dinero hacia uno de sus contactos. 
- Deudor: usuario que recibe un préstamo y posteriormente registra el pago correspondiente. 

Esta característica permite que cualquier usuario pueda actuar como prestamista o deudor en diferentes préstamos, sin necesidad de crear perfiles o permisos adicionales
1. ## <a name="_toc_250005"></a>**Restricciones**
Las restricciones PrestApp se dividen en tres secciones importantes. Entre ellas tenemos las restricciones tecnológicas, funcionales, operativas.

1. ### **Restricciones tecnológicas**
1. ### La aplicación será desarrollada para dispositivos con sistema operativo Android.
1. ### El lenguaje de programación será Kotlin.
1. ### La interfaz gráfica será implementada utilizando Jetpack Compose.
1. ### La arquitectura de software seguirá el patrón MVVM.
1. ### Firebase Authentication será utilizado para la autenticación.
1. ### Cloud Firestore será utilizado para el almacenamiento de información.
1. ### Firebase Cloud Messaging será utilizado para las notificaciones.
1. ### **Restricciones operativas**
- La aplicación requiere conexión a Internet para sincronizar información y enviar notificaciones.
- La confirmación del pago dependerá exclusivamente de la acción realizada por los usuarios involucrados.
  1. ### **Restricciones funcionales**
- Solo los usuarios registrados y autenticados podrán utilizar las funcionalidades protegidas del sistema.
- Los préstamos únicamente podrán realizarse entre contactos aceptados.
- Los préstamos no podrán modificarse una vez creados.
- Los préstamos no podrán eliminarse.
- No existirán pagos parciales.
- Los préstamos estarán expresados exclusivamente en dólares estadounidenses (USD).
- No se manejarán intereses.
- No existirán fechas de vencimiento.
- Las operaciones que modifiquen información requerirán conexión con los servicios backend.
- Cuando no exista conexión, la aplicación permitirá únicamente consultar información previamente sincronizada.
- Restricciones de privacidad y seguridad
- PrestApp deberá cumplir con la legislación ecuatoriana aplicable en materia de protección de datos personales.
- El sistema deberá limitar el acceso a la información de acuerdo con el usuario autenticado y su relación con los datos.
- Los datos personales recopilados deberán limitarse a aquellos necesarios para el funcionamiento de PrestApp.
- La información personal de los usuarios no deberá mostrarse a otros usuarios de manera innecesaria.
- La información de los préstamos solo podrá ser consultada por los usuarios que participan en ellos..
  1. # **Reglas del Dominio**
Las siguientes reglas describen las propiedades fundamentales del dominio Sokoban y constituyen la base para la especificación de los requisitos funcionales del sistema.

|**Código**|**Regla del dominio**|
| :-: | :-: |
|RD-01|Un préstamo involucra siempre a dos usuarios registrados: un prestamista y un deudor.|
|RD-02|Para que un préstamo pueda ser creado, ambos usuarios deben mantener una relación de contacto aceptada mutuamente.|
|RD-03|Todo préstamo requiere la aceptación del deudor antes de entrar en estado pendiente de pago.|
|RD-04|El pago de un préstamo debe ser reportado por el deudor y confirmado posteriormente por el prestamista.|
|RD-05|La aplicación registra el estado del préstamo, pero no verifica la transferencia física del dinero.|
|RD-06|El historial de préstamos constituye un registro permanente de las transacciones realizadas entre los usuarios.|
|RD-07|La confianza entre los participantes es un elemento esencial del dominio, razón por la cual el sistema implementa mecanismos de validación mutua en las distintas etapas del préstamo.|

1. ## <a name="_toc_250004"></a>**Especificación de Requisitos**
   1. ## <a name="_toc_250003"></a>**Interfaces Externas**
Esta sección especifica las interfaces mediante las cuales PrestApp interactuará con usuarios, dispositivos y servicios externos.
1. ### **Interfaz de Usuario**
PrestApp proporcionará una interfaz gráfica diseñada para dispositivos móviles Android, utilizando Jetpack Compose, La interfaz deberá diferenciar claramente la información propia del usuario de la información correspondiente a otros usuarios. Para identificar a otros usuarios, PrestApp utilizará principalmente el nombre mostrado y el PrestApp ID, evitando exponer innecesariamente información personal como el correo electrónico, cuando el dispositivo no disponga de conexión a Internet, la interfaz deberá indicar al usuario que se encuentra en modo de consulta y que las operaciones que modifiquen información se encuentran temporalmente deshabilitadas.

La aplicación contará inicialmente con las siguientes pantallas:

|**ID**|**Pantalla**|**Propósito**|
| :- | :- | :- |
|UI-01|Inicio de sesión|Permitir al usuario autenticarse en el sistema.|
|UI-02|Inicio|Mostrar un resumen de la situación actual de los préstamos y accesos principales.|
|UI-03|Nuevo préstamo|Permitir crear un préstamo dirigido a un contacto aceptado.|
|UI-04|Préstamos que hice|Mostrar los préstamos creados por el usuario como prestamista.|
|UI-05|Préstamos que debo|Mostrar los préstamos recibidos por el usuario como deudor.|
|UI-06|Confirmaciones|Mostrar acciones pendientes que requieren confirmación del usuario.|
|UI-07|Historial|Consultar préstamos que han alcanzado estados finales.|
|UI-08|Contactos|Gestionar solicitudes y contactos aceptados.|
|UI-09|Perfil|Consultar y administrar la información básica del usuario.|

La interfaz proporcionará información clara sobre:

- Estado de los préstamos. 
- Usuario involucrado. 
- Monto del préstamo. 
- Acciones disponibles. 
- Solicitudes pendientes. 
- Confirmaciones pendientes. 
- Notificaciones relevantes. 
  1. **Interfaz de Autenticación**

PrestApp utilizará **Firebase Authentication** para gestionar la autenticación de los usuarios.

La interfaz deberá permitir:

- Registro de una nueva cuenta. 

Durante el registro:

- Nombre real. 
- Apellido real. 
- Nombre mostrado. 
- Correo electrónico. 
- Contraseña.
- El sistema generará automáticamente un PrestApp ID único para cada cuenta.
- Inicio de sesión. 
- Cierre de sesión. 
- Recuperación de contraseña. 
- Manejo de credenciales incorrectas. 
- Identificación del usuario autenticado. 

El sistema no almacenará directamente las contraseñas de los usuarios en Cloud Firestore, sino que delegará su gestión al servicio de autenticación correspondiente.

1. ### **Interfaz con la Base de Datos**
PrestApp utilizará **Cloud Firestore** como sistema de almacenamiento de datos. Los datos almacenados deberán asociarse al identificador único del usuario correspondiente, evitando utilizar nombres, apellidos o nombres mostrados como identificadores de relaciones.

La aplicación deberá interactuar con Firestore para gestionar información relacionada con:

- Usuarios. 
- Contactos. 
- Solicitudes de contacto. 
- Préstamos. 
- Estados de los préstamos. 
- Historial. 
- Información necesaria para las notificaciones. 

La información deberá mantenerse sincronizada entre los usuarios involucrados en un préstamo, de manera que los cambios de estado realizados por una de las partes puedan reflejarse en la cuenta de la otra.
1. ### **Interfaz de Notificaciones**
PrestApp utilizará **Firebase Cloud Messaging (FCM)** para enviar notificaciones push a los dispositivos de los usuarios. Las notificaciones no contendrán información personal o financiera innecesaria. Cuando corresponda, la notificación podrá indicar que existe una acción pendiente y dirigir al usuario a PrestApp para consultar los detalles.

Las notificaciones estarán relacionadas con eventos relevantes del sistema, entre ellos:

- Recepción de una solicitud de contacto. 
- Aceptación de una solicitud de contacto. 
- Recepción de un nuevo préstamo. 
- Aceptación de un préstamo. 
- Rechazo de un préstamo. 
- Reporte de un pago. 
- Confirmación de un pago. 

Las notificaciones deberán permitir que el usuario conozca que existe una acción o información pendiente dentro de la aplicación.
1. ### **Interfaz de Red**
Las operaciones de consulta podrán utilizar información previamente sincronizada localmente cuando no exista conectividad. Las operaciones que impliquen creación, modificación, aceptación, rechazo, cancelación o cambio de estado requerirán conexión con Firebase.

Las operaciones que requieran comunicación con el backend deberán considerar situaciones como:

- Ausencia de conexión. 
- Conexión intermitente. 
- Tiempo de espera. 
- Error de comunicación con Firebase. 

El sistema deberá informar al usuario cuando una operación no pueda completarse debido a problemas de conectividad, evitando presentar una operación como exitosa cuando esta no haya sido confirmada por el backend.
1. ### **Interfaz del Dispositivo**
La aplicación podrá utilizar los mecanismos de almacenamiento local proporcionados por Firebase para conservar información previamente sincronizada y permitir su consulta cuando el dispositivo se encuentre temporalmente sin conexión. PrestApp utilizará capacidades estándar del dispositivo Android para:

- Mostrar notificaciones. 
- Detectar el estado de conectividad cuando sea necesario. 
- Almacenar localmente información temporal requerida por el funcionamiento de la aplicación. 

No se requerirá acceso a funcionalidades como:

- Cámara. 
- Micrófono. 
- Galería. 
- GPS. 
- Bluetooth. 
- Contactos nativos del teléfono. 
  1. ## <a name="_toc_250002"></a>**Requisitos Funcionales**
     ##
1. ## **Gestión de cuentas y autenticación**
   ##
   |<h2>RF-001 Registrar usuario</h2>||
   | :- | :- |
   |<h2>ID</h2>|<h2>RF-001</h2>|
   |<h2>Nombre</h2>|<h2>Registrar usuario</h2>|
   |<h2>Descripción</h2>|<h2>El sistema deberá permitir que una persona cree una cuenta en PrestApp utilizando una dirección de correo electrónico y una contraseña.</h2>|
   |<h2>Actor</h2>|<h2>Usuario no registrado</h2>|
   |<h2>Prioridad</h2>|<h2>Must</h2>|
   |<h2>Entradas</h2>|<p><h2>Nombre real. </h2></p><p><h2>Apellido real. </h2></p><p><h2>Nombre mostrado. </h2></p><p><h2>Correo electrónico. </h2></p><p><h2>Contraseña.</h2></p>|
   |<h2>Proceso</h2>|<p><h2>1. Validar los datos. </h2></p><p><h2>2. Crear la cuenta mediante Firebase Authentication. </h2></p><p><h2>3. Generar el identificador único del usuario. </h2></p><p><h2>4. Crear el perfil correspondiente en Firestore. </h2></p><p><h2>5. Asociar el perfil con el UID generado por Firebase.</h2></p>|
   |<h2>Salidas</h2>|<p><h2>Cuenta creada. </h2></p><p><h2>PrestApp ID generado. </h2></p><p><h2>Acceso al sistema o confirmación de registro.</h2></p>|
   |<h2>Precondiciones</h2>|<h2>El usuario no debe disponer de una cuenta registrada con el correo proporcionado.</h2>|
   |<h2>Postcondiciones</h2>|<h2>El usuario dispondrá de una cuenta válida y podrá autenticarse en PrestApp.</h2>|
   |<h2>Criterios de aceptación</h2>|<h2>1\. Un correo válido permite completar el registro. 2. Un correo ya registrado no puede utilizarse para crear otra cuenta. 3. Una contraseña que no cumpla las políticas definidas es rechazada. 4. Los errores se muestran claramente al usuario.</h2>|
   ##
   ##
   |<h2>RF-002  Iniciar sesión</h2>||
   | :- | :- |
   |<h2>ID</h2>|<h2>RF-002</h2>|
   |<h2>Nombre</h2>|<h2>Iniciar sesión</h2>|
   |<h2>Descripción</h2>|<h2>El sistema deberá permitir a un usuario registrado autenticarse mediante su correo electrónico y contraseña.</h2>|
   |<h2>Actor</h2>|<h2>Usuario registrado</h2>|
   |<h2>Prioridad</h2>|<h2>Must</h2>|
   |<h2>Entradas</h2>|<h2>Correo electrónico y contraseña.</h2>|
   |<h2>Proceso</h2>|<h2>PrestApp enviará las credenciales a Firebase Authentication para su validación.</h2>|
   |<h2>Salidas</h2>|<h2>Acceso autorizado a la aplicación o mensaje de autenticación fallida.</h2>|
   |<h2>Precondiciones</h2>|<h2>El usuario debe poseer una cuenta registrada.</h2>|
   |<h2>Postcondiciones</h2>|<h2>Se establecerá una sesión autenticada.</h2>|
   |<h2>Criterios de aceptación</h2>|<h2>1\. Credenciales válidas permiten acceder. 2. Credenciales incorrectas no permiten acceder. 3. El usuario recibe información clara cuando la autenticación falla.</h2>|
   ##
   |<h2>RF-003  Mantener sesión autenticada</h2>||
   | :- | :- |
   |<h2>ID</h2>|<h2>RF-003</h2>|
   |<h2>Nombre</h2>|<h2>Mantener sesión</h2>|
   |<h2>Descripción</h2>|<h2>El sistema deberá conservar la sesión autenticada del usuario mientras esta sea válida, evitando solicitar las credenciales en cada apertura de la aplicación.</h2>|
   |<h2>Actor</h2>|<h2>Usuario registrado</h2>|
   |<h2>Prioridad</h2>|<h2>Must</h2>|
   |<h2>Entradas</h2>|<h2>Estado de autenticación existente.</h2>|
   |<h2>Proceso</h2>|<h2>PrestApp verificará el estado de autenticación proporcionado por Firebase Authentication al iniciar la aplicación.</h2>|
   |<h2>Salidas</h2>|<h2>Acceso directo al contenido autorizado o redirección a inicio de sesión.</h2>|
   |<h2>Precondiciones</h2>|<h2>Debe existir una sesión válida.</h2>|
   |<h2>Postcondiciones</h2>|<h2>El usuario podrá acceder a la aplicación sin volver a introducir sus credenciales.</h2>|
   |<h2>Criterios de aceptación</h2>|<h2>Al cerrar y volver a abrir la aplicación con una sesión válida, el usuario no deberá autenticarse nuevamente.</h2>|
   ##
   ##
   |<h2>**RF-004  Cerrar sesión**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-004**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Cerrar sesión**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario cerrar su sesión de forma explícita.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitud de cierre de sesión.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp finalizará la sesión autenticada mediante Firebase Authentication.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Sesión finalizada y pantalla de inicio de sesión.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe tener una sesión activa.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario no podrá acceder a las funciones protegidas hasta volver a autenticarse.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Al cerrar sesión, intentar acceder a una pantalla protegida deberá requerir autenticación.**</h2>|
   ##
   |<h2>**RF-005  Recuperar contraseña**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-005**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Recuperar contraseña**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario solicitar la recuperación de su contraseña mediante el correo electrónico asociado a su cuenta.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Dirección de correo electrónico.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp solicitará a Firebase Authentication el envío del mecanismo de recuperación correspondiente.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Confirmación de solicitud o mensaje de error.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe proporcionar una dirección de correo válida.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Se habrá enviado el mecanismo de recuperación cuando la cuenta corresponda al correo proporcionado.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El usuario podrá iniciar el proceso de recuperación desde la pantalla de autenticación y recibirá información sobre el resultado de la solicitud.**</h2>|
   ##
   |<h2>**RF-006  Consultar perfil**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-006**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar perfil**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario consultar su información básica de perfil.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitud de acceso al perfil.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp recuperará la información correspondiente al usuario autenticado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Información del perfil mostrada en pantalla.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**La información del perfil queda disponible para consulta.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El sistema deberá mostrar correctamente la información asociada al usuario autenticado.**</h2>|
   ##
   |<h2>**RF-007 Actualizar perfil**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-007**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Actualizar información del perfil**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario modificar únicamente el nombre mostrado y la contraseña asociada a su cuenta.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Should**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Nueva información editable del perfil.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp validará la información y actualizará los datos correspondientes en Cloud Firestore.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Perfil actualizado o mensaje de error.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Usuario autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**La información modificada queda almacenada y disponible para futuras consultas.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Los datos válidos se actualizan correctamente y los datos inválidos son rechazados.**</h2>|
   ##
   |<h2><a name="_hlk237212761"></a>**RF-008 Identificar y buscar usuario**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-008**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Buscar usuario por correo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema permitirá localizar usuarios registrados mediante su PrestApp ID o mediante su dirección de correo electrónico exacta.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Dirección de correo electrónico.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp consultará si existe una cuenta asociada al correo proporcionado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Usuario encontrado o indicación de que no existe.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá iniciar una solicitud de contacto si se encuentra una cuenta válida.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Una búsqueda debe realizarse mediante coincidencia exacta del correo y no deberá mostrar una lista de usuarios registrados.**</h2>|
   ##
   |<h2>**RF-009 Enviar solicitud de contacto**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-009**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Enviar solicitud de contacto**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir a un usuario enviar una solicitud de contacto a otro usuario registrado que no mantenga actualmente una relación de contacto activa con él.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Usuario destinatario.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que ambos usuarios sean válidos y que no exista una relación activa o solicitud pendiente antes de registrar la solicitud.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Solicitud registrada y notificación al destinatario.**</h2>|
   |<h2>**Precondiciones**</h2>|<p><h2>**Ambos usuarios deben estar registrados y el destinatario no debe ser el mismo usuario que envía la solicitud.**</h2></p><p><h2>La solicitud deberá estar dirigida al usuario identificado mediante su cuenta, UID o PrestApp ID correspondiente, y no mediante coincidencia de nombre.</h2></p>|
   |<h2>**Postcondiciones**</h2>|<h2>**Existirá una solicitud de contacto pendiente.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El sistema no deberá permitir solicitudes duplicadas, solicitudes hacia el propio usuario ni solicitudes hacia contactos existentes.**</h2>|
   ##
   |<h2>**RF-010 Consultar solicitudes de contacto**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-010**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar solicitudes de contacto**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario visualizar las solicitudes de contacto pendientes recibidas.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitud de consulta.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp recuperará las solicitudes pendientes asociadas al usuario autenticado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Lista de solicitudes pendientes.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Usuario autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Las solicitudes pendientes estarán disponibles para su gestión.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El usuario deberá visualizar correctamente las solicitudes que tenga pendientes de respuesta.**</h2>|
   ##
   |<h2>**RF-012 Rechazar solicitud de contacto**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-012**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Rechazar solicitud de contacto**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al receptor rechazar una solicitud de contacto pendiente.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario receptor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitud pendiente.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp registrará el rechazo y evitará establecer la relación de contacto.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Solicitud rechazada.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Debe existir una solicitud pendiente.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**No existirá una relación de contacto entre los usuarios como consecuencia de esa solicitud.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El usuario solicitante no deberá aparecer como contacto del receptor después del rechazo.**</h2>|
   ##
   |<h2>**RF-013 Consultar contactos**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-013**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar contactos**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario visualizar los contactos con los que mantiene una relación aceptada, para cada contacto se mostrará como información principal su nombre mostrado y PrestApp ID.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitud de consulta.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp recuperará los contactos asociados al usuario.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Lista de contactos aceptados.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Usuario autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Los contactos estarán disponibles para consulta y selección al crear préstamos.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Solo deberán mostrarse relaciones de contacto aceptadas.**</h2>|
   ##
   |<h2>**RF-014 Eliminar contacto**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-014**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Eliminar contacto**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir eliminar una relación de contacto cuando no existan préstamos activos entre ambos usuarios.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Should**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Contacto seleccionado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que no existan préstamos activos entre ambos usuarios antes de eliminar la relación.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Contacto eliminado o mensaje indicando que la operación no está permitida.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Debe existir una relación de contacto activa.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Los usuarios dejarán de figurar como contactos y no podrán crear nuevos préstamos entre sí hasta establecer nuevamente la relación.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El sistema permitirá eliminar un contacto únicamente cuando no exista ningún préstamo activo entre ambos usuarios.**</h2>|
   ##
   |<h2>**RF-015 Controlar acceso a préstamos**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-015**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Controlar acceso a préstamos**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir que un usuario consulte únicamente los préstamos en los que participa como prestamista o deudor.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario registrado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Identidad del usuario autenticado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá identificar los préstamos asociados al usuario autenticado y limitar las consultas a dichos registros.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Lista de préstamos correspondientes al usuario.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá consultar únicamente información de préstamos en los que participe.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Un usuario no podrá visualizar los detalles, montos, estados o participantes de préstamos en los que no participe.**</h2>|
   ##
1. ## **Gestión de Préstamos**
   ##
   |<h2>**RF-016 Crear préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-016**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Crear préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al prestamista registrar un nuevo préstamo dirigido exclusivamente a uno de sus contactos aceptados.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Contacto destinatario y monto del préstamo.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el destinatario sea un contacto aceptado, que el monto sea válido y que exista conectividad con el backend. Posteriormente registrará el préstamo con estado inicial Pendiente de aceptación.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo creado y notificación enviada al deudor.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado, el destinatario debe ser un contacto aceptado y existir conexión con Firebase.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Se crea un registro de préstamo inmutable con estado Pendiente de aceptación.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**1. Solo se pueden crear préstamos hacia contactos aceptados. 2. El monto debe ser igual o superior a USD 0,01. 3. El préstamo se crea inicialmente como Pendiente de aceptación. 4. El sistema registra automáticamente la fecha y hora de creación. 5. El préstamo queda asociado exclusivamente al prestamista y al deudor.**</h2>|
   ##
   |<h2>**RF-017 Validar monto del préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-017**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Validar monto del préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá validar que el monto ingresado para un préstamo sea un valor monetario válido expresado en dólares estadounidenses.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Monto expresado en USD.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el monto sea numérico, positivo y tenga como mínimo un valor de USD 0,01. Se permitirán valores con hasta dos posiciones decimales.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Monto aceptado o mensaje de validación.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario se encuentra creando un préstamo.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Solo un monto válido podrá continuar hacia la creación del préstamo.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Se rechazarán valores iguales o inferiores a USD 0,00, valores negativos y valores con más de dos posiciones decimales. Se aceptarán valores como USD 0,01, USD 10,00 y USD 125,50.**</h2>|
   ##
   ##
   |<h2>**RF-018 Registrar préstamo de forma inmutable**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-018**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Mantener inmutabilidad del préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá garantizar que, una vez creado un préstamo, sus datos fundamentales no puedan ser modificados por los usuarios.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista / Deudor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitudes de modificación sobre un préstamo existente.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá impedir modificaciones sobre los datos originales del préstamo y permitir únicamente las transiciones de estado contempladas por las reglas del sistema.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Información original conservada o rechazo de la modificación solicitada.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Debe existir un préstamo registrado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Los datos originales permanecen intactos.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El sistema no permitirá modificar el monto, prestamista, deudor ni fecha y hora de creación de un préstamo existente.**</h2>|
   ##
   ##
   |<h2>**RF-019 Consultar detalle de préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-019**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar detalle de préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir a los participantes de un préstamo consultar su información correspondiente.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista / Deudor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Identificador del préstamo seleccionado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el usuario autenticado sea uno de los participantes y recuperará la información correspondiente.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Detalle del préstamo.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado y participar en el préstamo.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá visualizar la información autorizada del préstamo.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Un usuario que no participe en el préstamo no podrá consultar su información.**</h2>|
   ##
   ##
   |<h2>**RF-020 Aceptar préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-020**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Aceptar préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al deudor aceptar un préstamo que se encuentre en estado Pendiente de aceptación.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Deudor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Préstamo pendiente de aceptación y acción de aceptación.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el usuario sea el deudor y que el préstamo continúe en estado Pendiente de aceptación. Si las condiciones son válidas, cambiará el estado a Pendiente de pago y registrará automáticamente la fecha y hora de aceptación.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo en estado Pendiente de pago y notificación al prestamista.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe encontrarse en Pendiente de aceptación y existir conexión con Firebase.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo queda en estado Pendiente de pago.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Solo el deudor podrá aceptar el préstamo. Un préstamo aceptado no podrá volver a Pendiente de aceptación.**</h2>|
   ##
   |<h2>**RF-021 Rechazar préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-021**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Rechazar préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al deudor rechazar un préstamo que se encuentre pendiente de aceptación.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Deudor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Préstamo pendiente y acción de rechazo.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el usuario sea el deudor y que el préstamo continúe pendiente de aceptación. Posteriormente cambiará el estado a Rechazado y registrará la fecha y hora correspondiente.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo en estado Rechazado y notificación al prestamista.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe estar en Pendiente de aceptación y existir conexión.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo queda en estado final Rechazado.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Solo el deudor podrá rechazarlo y un préstamo rechazado no podrá ser aceptado posteriormente.**</h2>|
   ##
   |<h2>**RF-022 Cancelar préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-022**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Cancelar préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al prestamista cancelar un préstamo que aún no haya sido aceptado por el deudor.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Préstamo pendiente de aceptación y acción de cancelación.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el usuario sea el prestamista y que el préstamo continúe en estado Pendiente de aceptación. Si es válido, cambiará el estado a Cancelado y registrará la fecha y hora de cancelación.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo en estado Cancelado y notificación al deudor.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe encontrarse en Pendiente de aceptación y existir conexión.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo queda en estado final Cancelado.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**1. Solo el prestamista puede cancelar. 2. Un préstamo aceptado no puede cancelarse. 3. Un préstamo cancelado no puede volver a activarse.**</h2>|
   ##
   ##
   |<h2>**RF-023 Registrar aceptación o rechazo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-023**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Registrar respuesta al préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá registrar automáticamente la fecha y hora en que el deudor acepte o rechace un préstamo.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Acción de aceptación o rechazo.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**Al confirmarse la operación en el backend, PrestApp registrará la fecha y hora correspondiente.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Registro temporal asociado al evento.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe estar pendiente de aceptación.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**La fecha y hora de aceptación o rechazo quedarán asociadas al préstamo.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**La fecha y hora serán generadas por el sistema y no podrán ser introducidas ni modificadas manualmente por los usuarios.**</h2>|
   ##
   ##
   |<h2>**RF-024 Notificar cambios del préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-024**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Notificar cambios del préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá notificar al participante correspondiente cuando ocurra un evento que requiera su atención.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Cambio de estado del préstamo.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp generará una notificación mediante Firebase Cloud Messaging al participante correspondiente.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Notificación enviada al dispositivo del usuario.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Debe producirse un evento que requiera notificación.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El participante recibirá una notificación cuando el servicio de notificaciones esté disponible.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**La notificación no deberá ser la fuente de verdad del estado del préstamo; al abrir PrestApp, el sistema deberá consultar el estado persistido.**</h2>|
   ##
   |<h2>**RF-025 Reportar pago**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-025**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Reportar pago**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al deudor indicar que ha realizado el pago total del préstamo.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Deudor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Préstamo en estado Pendiente de pago y acción "He pagado".**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el usuario sea el deudor y que el préstamo se encuentre en estado Pendiente de pago. Si las condiciones son válidas, cambiará el estado a Pago reportado / pendiente de confirmación y registrará automáticamente la fecha y hora del reporte.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo en estado Pago reportado / pendiente de confirmación y notificación al prestamista.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe estar en estado Pendiente de pago y el usuario debe ser el deudor.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo queda pendiente de confirmación por parte del prestamista.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El deudor podrá reportar el pago una sola vez. El sistema no solicitará comprobantes, capturas, comentarios ni información bancaria.**</h2>|
   ##
   |<h2>**RF-026 Registrar fecha y hora del reporte de pago**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-026**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Registrar reporte de pago**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá registrar automáticamente la fecha y hora en que el deudor reporte el pago.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Confirmación de la acción "He pagado".**</h2>|
   |<h2>**Proceso**</h2>|<h2>**Una vez validada la operación, el sistema registrará automáticamente la fecha y hora correspondiente al evento.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Fecha y hora de reporte de pago almacenadas en el préstamo.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe encontrarse en Pendiente de pago.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo conservará permanentemente la fecha y hora del reporte.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**La fecha y hora serán generadas por el sistema y no podrán ser introducidas, alteradas o eliminadas manualmente por los usuarios.**</h2>|
   ##
   |<h2>**RF-027 Notificar pago reportado**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-027**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Notificar pago reportado**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá notificar al prestamista cuando el deudor reporte que ha realizado el pago.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Cambio del préstamo a Pago reportado / pendiente de confirmación.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp enviará una notificación mediante Firebase Cloud Messaging al prestamista asociado al préstamo.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Notificación dirigida al prestamista.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El pago debe haber sido reportado correctamente.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El prestamista será informado de que existe un pago pendiente de confirmación.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**La notificación deberá informar que existe un pago pendiente de confirmación y no deberá contener información financiera innecesaria.**</h2>|
   ##
   |<h2>**RF-028 Confirmar recepción del pago**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-028**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Confirmar recepción del pago**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al prestamista confirmar que recibió el pago reportado por el deudor.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Préstamo en estado Pago reportado / pendiente de confirmación y acción "Confirmar recepción".**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará que el usuario sea el prestamista y que el préstamo se encuentre en estado Pago reportado / pendiente de confirmación. Si las condiciones son válidas, cambiará el préstamo a Pagado y registrará la fecha y hora de confirmación.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo en estado Pagado.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe estar en Pago reportado / pendiente de confirmación y el usuario debe ser el prestamista.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo pasa a estado final Pagado.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Solo el prestamista podrá confirmar la recepción. La confirmación no requerirá comprobantes ni evidencias. Una vez confirmado, el préstamo no podrá volver a un estado anterior.**</h2>|
   ##
   |<h2>**RF-029 Registrar fecha y hora de confirmación**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-029**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Registrar confirmación de pago**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá registrar automáticamente la fecha y hora en que el prestamista confirme la recepción del pago.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Confirmación de recepción del pago.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**El sistema registrará automáticamente la fecha y hora correspondiente al momento en que se confirme la recepción.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Fecha y hora de confirmación almacenadas en el préstamo.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe encontrarse en Pago reportado / pendiente de confirmación.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo conservará permanentemente la fecha y hora de confirmación.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**La fecha y hora no podrán ser introducidas, modificadas o eliminadas manualmente.**</h2>|
   ##
   |<h2>**RF-030 Finalizar préstamo como pagado**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-030**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Finalizar préstamo como pagado**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá cambiar el estado del préstamo a Pagado cuando el prestamista confirme la recepción del pago.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Confirmación de recepción del pago.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp cambiará el estado de Pago reportado / pendiente de confirmación a Pagado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Préstamo en estado Pagado.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe encontrarse en Pago reportado / pendiente de confirmación.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo queda finalizado.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Un préstamo Pagado no podrá volver a Pendiente de pago ni a ningún otro estado.**</h2>|
   ##
   |<h2>**RF-031 Mantener historial permanente del préstamo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-031**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Mantener historial permanente del préstamo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá conservar los préstamos registrados independientemente de que alcancen un estado final.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Préstamos registrados.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp conservará los registros de los préstamos y sus eventos asociados después de alcanzar los estados Pagado, Rechazado o Cancelado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Registro histórico disponible para los participantes.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe haber sido registrado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo permanecerá disponible en el historial.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Los préstamos no podrán eliminarse como consecuencia de haber sido pagados, rechazados o cancelados.**</h2>|
   ##
   |<h2>**RF-032 Consultar préstamos realizados**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-032**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar préstamos que hice**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario consultar los préstamos en los que participa como prestamista.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Prestamista**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Identidad del usuario autenticado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp recuperará los préstamos asociados al usuario como prestamista y los organizará de acuerdo con su estado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Lista de préstamos realizados.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá consultar sus préstamos realizados.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Solo deberán aparecer préstamos en los que el usuario autenticado sea el prestamista.**</h2>|
   ##
   |<h2>**RF-033 Consultar préstamos que debo**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-033**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar préstamos que debo**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario consultar los préstamos en los que participa como deudor.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Deudor**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Identidad del usuario autenticado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp recuperará los préstamos asociados al usuario como deudor y los organizará de acuerdo con su estado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Lista de préstamos que debe.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá consultar sus préstamos pendientes y finalizados.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Solo deberán aparecer préstamos en los que el usuario autenticado sea el deudor.**</h2>|
   ##
   |<h2>**RF-034 Consultar historial**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-034**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar historial de préstamos**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario consultar los préstamos finalizados en los que haya participado.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Identidad del usuario autenticado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp recuperará los préstamos del usuario que se encuentren en estados finales: Pagado, Rechazado o Cancelado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Historial de préstamos.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe estar autenticado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá consultar sus préstamos finalizados.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El historial deberá incluir únicamente préstamos en los que participe el usuario autenticado y que se encuentren en un estado final.**</h2>|
   ##
   |<h2>**RF-035 Sincronizar información de préstamos**</h2>||
   | :- | :- |
   |<h2>ID</h2>|<h2>**RF-035**</h2>|
   |<h2>Nombre</h2>|<h2>**Sincronizar información de préstamos**</h2>|
   |<h2>Descripción</h2>|<h2>**El sistema deberá sincronizar los cambios válidos realizados sobre los préstamos entre los dispositivos de los usuarios participantes.**</h2>|
   |<h2>Actor</h2>|<h2>**Sistema**</h2>|
   |<h2>Prioridad</h2>|<h2>**Must**</h2>|
   |<h2>Entradas</h2>|<h2>**Cambios válidos registrados en Cloud Firestore.**</h2>|
   |<h2>Proceso</h2>|<h2>**PrestApp deberá detectar y reflejar los cambios realizados sobre un préstamo en los dispositivos de los usuarios que participan en él.**</h2>|
   |<h2>Salidas</h2>|<h2>**Información actualizada del préstamo en la aplicación del usuario.**</h2>|
   |<h2>Precondiciones</h2>|<h2>**El usuario debe estar autenticado y tener acceso al préstamo. Debe existir conectividad para obtener cambios remotos.**</h2>|
   |<h2>Postcondiciones</h2>|<h2>**El dispositivo del usuario dispondrá de la información más reciente disponible del préstamo.**</h2>|
   |<h2>Criterios de aceptación</h2>|<h2>**Si el deudor acepta un préstamo, el cambio a** Pendiente de pago **deberá reflejarse también en la vista del prestamista. Si el deudor reporta el pago, el prestamista deberá visualizar** Pago reportado / pendiente de confirmación**. Si el prestamista confirma, ambos participantes deberán visualizar** Pagado**.**</h2>|
   ##
   |<h2>**RF-036 Sincronizar cambios de estado**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-036**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Sincronizar cambios de estado**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá garantizar que los cambios de estado de un préstamo sean persistidos y posteriormente reflejados a los participantes autorizados.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Acción válida que produzca una transición de estado.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá validar la transición, persistir el nuevo estado en Firestore y permitir que los participantes autorizados reciban dicho estado actualizado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Estado actualizado del préstamo.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**La acción debe ser válida según el estado actual y el rol del usuario.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El nuevo estado queda almacenado como estado vigente del préstamo.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**No deberá existir un estado diferente entre el registro persistido y la información presentada por la aplicación después de una sincronización exitosa.**</h2>|
   ##
   |<h2>**RF-037 Actualizar automáticamente la información visible**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-037**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Actualizar información sincronizada**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá actualizar la información visible del préstamo cuando se detecten cambios realizados por el otro participante.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Información actualizada proveniente de Firestore.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá actualizar la información correspondiente al préstamo mostrado en pantalla o al volver a consultarlo.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Información actualizada en la interfaz.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe tener acceso al préstamo.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**La interfaz mostrará el estado actualizado disponible.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Cuando un cambio sea sincronizado correctamente, el usuario no deberá tener que modificar manualmente el préstamo para visualizar el nuevo estado.**</h2>|
   ##
   |<h2>**RF-038 Mantener la integridad durante la sincronización**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-038**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Mantener integridad durante la sincronización**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá impedir que la sincronización produzca modificaciones inválidas o inconsistencias en el ciclo de vida de un préstamo.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Operaciones realizadas por los participantes.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá validar el estado actual del préstamo antes de ejecutar una transición y permitir únicamente las transiciones definidas para dicho estado.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Cambio válido de estado o rechazo de la operación.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Debe existir un préstamo registrado.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El préstamo mantiene un estado válido dentro de su ciclo de vida.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**El sistema deberá impedir, por ejemplo, que un préstamo ya Pagado vuelva a Pendiente de pago, o que un préstamo Rechazado sea posteriormente aceptado.**</h2>|
   ##
   |<h2>**RF-039 Evitar procesamiento duplicado de operaciones**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-039**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Evitar operaciones duplicadas**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá impedir que una misma transición de estado sea procesada múltiples veces como consecuencia de acciones repetidas del usuario o problemas de comunicación.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Solicitudes repetidas para una misma transición.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**El sistema verificará el estado actual del préstamo antes de procesar la operación.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Una única transición válida.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe encontrarse en un estado compatible con la operación.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**La transición se ejecuta una sola vez.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Si el usuario intenta reportar dos veces el mismo pago, únicamente la primera operación válida deberá producir el cambio de estado.**</h2>|
   ##
   |<h2>**RF-040 Validar operaciones contra el estado actual**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-040**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Validar estado antes de ejecutar una operación**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá verificar que el préstamo conserve el estado esperado inmediatamente antes de ejecutar una transición.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Identificador del préstamo, usuario y operación solicitada.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá comprobar el estado actual y la participación del usuario antes de permitir la transición.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Operación ejecutada o rechazada.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe existir.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Solo se ejecutarán transiciones compatibles con el estado actual.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Si dos operaciones incompatibles intentan modificar el mismo préstamo, únicamente podrá ejecutarse aquella que sea válida según el estado vigente.**</h2>|
   ##
   |<h2>**RF-041 Sincronizar información de contactos**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-041**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Sincronizar contactos**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá sincronizar las relaciones de contacto entre los dispositivos de los usuarios involucrados.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Aceptación, rechazo o eliminación de una relación de contacto.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp deberá persistir el cambio en Firestore y reflejarlo en la información disponible para los usuarios correspondientes.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Lista de contactos actualizada.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**Los usuarios deben estar autenticados.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Los usuarios visualizarán el estado actualizado de la relación.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Cuando una solicitud sea aceptada, la relación deberá aparecer como contacto para ambos usuarios.**</h2>|
   ##
   |<h2>**RF-042 Sincronizar notificaciones con el estado real**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-042**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Mantener independencia entre notificaciones y estado**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá utilizar la información persistida en Cloud Firestore como fuente de verdad para determinar el estado de los préstamos, independientemente de la recepción de notificaciones.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Estado persistido del préstamo y notificaciones FCM.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**Al abrir o actualizar la información del préstamo, PrestApp consultará el estado persistido y no dependerá exclusivamente de la notificación recibida.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Estado real del préstamo mostrado al usuario.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El préstamo debe existir en Firestore.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**La aplicación mostrará el estado persistido disponible.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Si una notificación no es recibida, el cambio de estado deberá seguir estando disponible al consultar el préstamo posteriormente.**</h2>|
   ##
   |<h2>**RF-043 Consultar información previamente sincronizada sin conexión**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-043**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Consultar información previamente sincronizada sin conexión**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá permitir al usuario consultar información previamente sincronizada cuando el dispositivo no disponga de conexión a Internet.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario autenticado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Información almacenada localmente mediante los mecanismos de persistencia y caché disponibles en la aplicación.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp detectará la ausencia de conectividad y permitirá consultar la información disponible localmente que haya sido sincronizada previamente.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Información previamente sincronizada disponible para consulta.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El usuario debe haber iniciado sesión previamente y existir información disponible localmente.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario podrá consultar la información disponible sin realizar modificaciones sobre ella.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Sin conexión, el usuario podrá consultar: historial previamente sincronizado, préstamos previamente sincronizados y contactos previamente sincronizados.**</h2>|
   ##
   |<h2>**RF-044 Indicar modo de consulta offline**</h2>||
   | :- | :- |
   |<h2>**Campo**</h2>|<h2>**Especificación**</h2>|
   |<h2>**ID**</h2>|<h2>**RF-044**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Indicar modo de consulta offline**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá informar al usuario cuando la aplicación se encuentre sin conexión a Internet y opere en modo de consulta offline.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Sistema**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Estado de conectividad del dispositivo.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp detectará la pérdida de conexión y mostrará un indicador visual que informe al usuario que se encuentra en modo de consulta offline.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Indicador de estado de conexión.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El dispositivo no dispone de conexión con los servicios backend.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**El usuario conocerá que las operaciones que requieren sincronización están temporalmente deshabilitadas.**</h2>|
   ##
   |<h2>**RF-045 Bloquear operaciones de modificación sin conexión**</h2>||
   | :- | :- |
   |<h2>**ID**</h2>|<h2>**RF-045**</h2>|
   |<h2>**Nombre**</h2>|<h2>**Bloquear operaciones críticas sin conexión**</h2>|
   |<h2>**Descripción**</h2>|<h2>**El sistema deberá impedir la ejecución de operaciones que modifiquen información compartida mientras no exista conexión con Firebase.**</h2>|
   |<h2>**Actor**</h2>|<h2>**Usuario autenticado**</h2>|
   |<h2>**Prioridad**</h2>|<h2>**Must**</h2>|
   |<h2>**Entradas**</h2>|<h2>**Acción que implique modificación del estado o información compartida.**</h2>|
   |<h2>**Proceso**</h2>|<h2>**PrestApp verificará la conectividad antes de ejecutar la operación. Si no existe conexión, impedirá la operación y mostrará un mensaje informativo.**</h2>|
   |<h2>**Salidas**</h2>|<h2>**Operación bloqueada y mensaje al usuario.**</h2>|
   |<h2>**Precondiciones**</h2>|<h2>**El dispositivo no dispone de conexión a Internet.**</h2>|
   |<h2>**Postcondiciones**</h2>|<h2>**Ningún cambio será realizado sobre el préstamo o contacto.**</h2>|
   |<h2>**Criterios de aceptación**</h2>|<h2>**Sin conexión no será posible crear, aceptar, rechazar, cancelar, reportar pago ni confirmar recepción de un préstamo.**</h2>|
   ##
   1. ## <a name="_toc_250001"></a>**Requisitos No Funcionales**
Los requisitos no funcionales definirán las características de calidad que deberá cumplir PrestApp relacionadas con seguridad, privacidad, rendimiento, disponibilidad, usabilidad, mantenibilidad y compatibilidad.

|RNF-001 Autenticación segura||
| - | :- |
|ID|RNF-001|
|Categoría|Seguridad|
|Descripción|PrestApp deberá utilizar un mecanismo de autenticación seguro basado en correo electrónico y contraseña mediante Firebase Authentication.|
|Justificación|La aplicación maneja información personal y datos relacionados con préstamos, por lo que únicamente los usuarios autenticados deberán acceder a las funcionalidades protegidas.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de autenticación, intentando acceder a funcionalidades protegidas sin una sesión válida y verificando que el acceso sea rechazado.|

|RNF-002 Control de acceso a la información||
| - | :- |
|ID|RNF-002|
|Categoría|Seguridad|
|Descripción|PrestApp deberá restringir el acceso a la información de acuerdo con el usuario autenticado y su relación con los datos.|
|Justificación|Un usuario no deberá poder consultar o modificar préstamos, contactos u otra información privada perteneciente a terceros.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de acceso autorizado y no autorizado sobre información perteneciente a diferentes usuarios.|

|RNF-003 Protección de contraseñas||
| - | :- |
|ID|RNF-003|
|Categoría|Seguridad|
|Descripción|Las contraseñas de los usuarios no deberán almacenarse directamente en Cloud Firestore ni ser accesibles desde la aplicación.|
|Justificación|Las contraseñas constituyen credenciales de autenticación y su almacenamiento directo aumentaría el riesgo de exposición.|
|Prioridad|Must|
|Cómo se verificará|Mediante inspección de la configuración de Firebase Authentication y de los datos almacenados en Cloud Firestore.|

|RNF-004 Comunicación segura||
| - | :- |
|ID|RNF-004|
|Categoría|Seguridad|
|Descripción|La comunicación entre PrestApp y los servicios backend deberá utilizar mecanismos de comunicación seguros.|
|Justificación|La aplicación transmitirá credenciales, información personal y datos relacionados con préstamos.|
|Prioridad|Must|
|Cómo se verificará|Mediante inspección de las configuraciones de comunicación y pruebas de tráfico de red.|

|RNF-005 Minimización de datos personales||
| - | :- |
|ID|RNF-005|
|Categoría|Privacidad|
|Descripción|PrestApp deberá recopilar únicamente los datos personales necesarios para proporcionar las funcionalidades definidas en el sistema.|
|Justificación|La aplicación no requiere información como dirección, teléfono, documento de identidad o información bancaria para cumplir su objetivo.|
|Prioridad|Must|
|Cómo se verificará|Mediante revisión de los datos solicitados durante el registro y de la información almacenada en Firebase.|

|RNF-006 Protección de información personal||
| - | :- |
|ID|RNF-006|
|Categoría|Privacidad|
|Descripción|PrestApp deberá evitar la exposición innecesaria de información personal durante las operaciones de búsqueda, gestión de contactos y préstamos.|
|Justificación|Se busca proteger la privacidad de los usuarios y limitar la exposición de datos personales únicamente a los casos necesarios para el funcionamiento de la aplicación.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de las pantallas de búsqueda, contactos, perfil y préstamos, verificando la información visible para cada usuario.|

|RNF-007 Privacidad en notificaciones||
| - | :- |
|ID|RNF-007|
|Categoría|Privacidad|
|Descripción|Las notificaciones enviadas mediante Firebase Cloud Messaging no deberán exponer información personal o financiera innecesaria.|
|Justificación|Las notificaciones pueden visualizarse en la pantalla bloqueada del dispositivo.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de las notificaciones con el dispositivo bloqueado y revisión de su contenido.|

|RNF-008 Tiempo de respuesta de operaciones locales||
| - | :- |
|ID|RNF-008|
|Categoría|Rendimiento|
|Descripción|Las operaciones de navegación y consulta de información previamente disponible localmente deberán responder en un tiempo máximo objetivo de 2 segundos en condiciones normales de uso.|
|Justificación|PrestApp debe proporcionar una experiencia fluida al consultar préstamos, contactos e historial.|
|Prioridad|Should|
|Cómo se verificará|Mediante pruebas de rendimiento en dispositivos Android compatibles, midiendo el tiempo desde la acción del usuario hasta la presentación de la información.|

|RNF-009 Tiempo de actualización de información||
| - | :- |
|ID|RNF-009|
|Categoría|Rendimiento|
|Descripción|Cuando exista conectividad y los servicios backend estén disponibles, los cambios realizados sobre la información deberán reflejarse en los dispositivos participantes en un tiempo razonable para una operación de red.|
|Justificación|El flujo de PrestApp requiere que ambos participantes conozcan oportunamente los cambios de estado de los préstamos.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de sincronización entre dos dispositivos conectados a Internet.|

|RNF-010 Disponibilidad de información previamente sincronizada||
| - | :- |
|ID|RNF-010|
|Categoría|Disponibilidad|
|Descripción|PrestApp deberá permitir consultar información previamente sincronizada cuando temporalmente no exista conexión a Internet.|
|Justificación|El usuario debe poder revisar sus préstamos, contactos e historial aunque se encuentre temporalmente sin conexión.|
|Prioridad|Must|
|Cómo se verificará|Se sincronizará información con Internet, posteriormente se deshabilitará la conexión y se verificará que dicha información continúe disponible para consulta.|

|RNF-011 Integridad de los préstamos||
| - | :- |
|ID|RNF-011|
|Categoría|Confiabilidad / Integridad|
|Descripción|PrestApp deberá preservar la integridad de los datos fundamentales de los préstamos durante todo su ciclo de vida.|
|Justificación|La confianza mutua es uno de los objetivos principales de PrestApp y los datos originales de un préstamo no deben alterarse posteriormente.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas que intenten modificar el monto, participantes y fechas de un préstamo existente y verificando que dichas modificaciones sean rechazadas.|

|RNF-012 Interfaz intuitiva||
| - | :- |
|ID|RNF-012|
|Categoría|Usabilidad|
|Descripción|La interfaz deberá presentar las funcionalidades de manera clara y consistente, permitiendo al usuario identificar fácilmente las acciones disponibles sobre sus préstamos.|
|Justificación|El flujo de aceptación, pago y confirmación debe ser comprensible porque involucra acciones que modifican el estado del préstamo.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de usabilidad con usuarios, verificando que puedan completar las tareas principales sin asistencia.|

|**RNF-013 Visibilidad del estado del préstamo**||
| - | :- |
|ID|RNF-013|
|Categoría|Usabilidad|
|Descripción|El estado actual de cada préstamo deberá mostrarse claramente y utilizar las denominaciones definidas por PrestApp.|
|Justificación|El usuario necesita comprender rápidamente en qué etapa se encuentra cada préstamo.|
|Prioridad|Must|
|Cómo se verificará|Mediante inspección de las pantallas de préstamos y pruebas de usabilidad.|

|RNF-014 Prevención de acciones incorrectas||
| - | :- |
|ID|RNF-014|
|Categoría|Usabilidad|
|Descripción|La interfaz deberá habilitar únicamente las acciones compatibles con el estado actual del préstamo y el rol del usuario.|
|Justificación|Reduce errores y evita que un usuario intente realizar acciones que no corresponden al ciclo de vida del préstamo.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas de cada estado del préstamo y comprobación de las acciones disponibles para prestamista y deudor.|

|RNF-015 Compatibilidad con Android||
| - | :- |
|ID|RNF-015|
|Categoría|Compatibilidad|
|Descripción|PrestApp deberá funcionar correctamente en dispositivos con Android 7.0 (API 24) o superior.|
|Justificación|PrestApp será desarrollado como una aplicación móvil Android utilizando Kotlin y Jetpack Compose, por lo que es necesario establecer una versión mínima soportada.|
|Prioridad|Must|
|Cómo se verificará|Mediante pruebas en dispositivos físicos y/o emuladores que utilicen Android 7.0 (API 24) y versiones posteriores.|

|RNF-016 — Preparación para internacionalización||
| - | :- |
|ID|RNF-016|
|Categoría|Internacionalización|
|Descripción|PrestApp deberá utilizar una estructura que permita incorporar diferentes idiomas sin modificar la lógica principal de la aplicación.|
|Justificación|Aunque el idioma inicial será español, se desea incorporar inglés y mantener la posibilidad de agregar otros idiomas posteriormente.|
|Prioridad|Must|
|Cómo se verificará|Mediante revisión de los recursos de texto y cambio del idioma de la aplicación, verificando que los textos de la interfaz no dependan directamente de cadenas codificadas en la lógica.|

|RNF-017 — Idiomas soportados||
| - | :- |
|ID|RNF-017|
|Categoría|Internacionalización|
|Descripción|PrestApp deberá proporcionar inicialmente soporte para los idiomas español e inglés.|
|Justificación|El español será el idioma principal del proyecto y el inglés permitirá ampliar la accesibilidad de la aplicación a usuarios que utilicen dicho idioma.|
|Prioridad|Should|
|Cómo se verificará|Mediante pruebas de cambio de idioma y comprobación de que las pantallas, mensajes, estados y notificaciones disponibles estén correctamente traducidos.|

|RNF-018 Arquitectura mantenible||
| - | :- |
|ID|RNF-018|
|Categoría|Mantenibilidad|
|Descripción|PrestApp deberá utilizar una arquitectura que permita separar la interfaz de usuario, la lógica de presentación y el acceso a datos.|
|Justificación|Una arquitectura desacoplada facilitará el mantenimiento y la incorporación de futuras funcionalidades.|
|Prioridad|Must|
|Cómo se verificará|Mediante revisión de la arquitectura y estructura del código fuente.|

|RNF-019 Modularidad||
| - | :- |
|ID|RNF-019|
|Categoría|Mantenibilidad|
|Descripción|Los componentes de PrestApp deberán organizarse de manera que las funcionalidades puedan modificarse o ampliarse sin afectar innecesariamente otros componentes del sistema.|
|Justificación|Se contemplan futuras mejoras como pagos parciales, evidencias de pago y recordatorios.|
|Prioridad|Should|
|Cómo se verificará|Mediante revisión de la estructura del proyecto y análisis de las dependencias entre componentes.|

|RNF-020 Capacidad de crecimiento||
| - | :- |
|ID|RNF-020|
|Categoría|Escalabilidad|
|Descripción|La arquitectura deberá permitir incrementar el número de usuarios y préstamos sin requerir modificaciones fundamentales en la lógica principal de la aplicación.|
|Justificación|Aunque PrestApp inicialmente será de uso personal/familiar, Firebase permite que el sistema pueda crecer posteriormente.|
|Prioridad|Should|
|Cómo se verificará|Mediante revisión de la arquitectura, modelo de datos y mecanismos de acceso a Firebase.|

|RNF-021 — Legibilidad de la interfaz||
| - | :- |
|ID|RNF-021|
|Categoría|Usabilidad|
|Descripción|La interfaz deberá utilizar tamaños de texto, controles y elementos visuales que permitan una lectura y utilización adecuada de las funcionalidades principales de PrestApp.|
|Justificación|Los usuarios necesitan identificar correctamente montos, estados y acciones relacionadas con los préstamos para evitar errores.|
|Prioridad|Should|
|Cómo se verificará|Mediante pruebas visuales en diferentes tamaños de pantalla y configuraciones de tamaño de texto.|


1. ## **Reglas del Negocio**
   ##
Las siguientes reglas definen las condiciones, restricciones y políticas que regulan el funcionamiento de PrestApp y el ciclo de vida de los préstamos.

**3.4.1 Reglas relacionadas con los usuarios**

RN-001 — Usuario registrado

Para utilizar las funcionalidades principales de PrestApp, el usuario deberá estar registrado y autenticado en el sistema.

Justificación: Los préstamos son operaciones entre usuarios identificados dentro de la plataforma.

RN-002 — Identificación única del usuario

Cada usuario deberá poseer un PrestApp ID único, generado por el sistema y asignado permanentemente al usuario.

El PrestApp ID:

- Será visible dentro de la aplicación. 
- No podrá ser modificado por el usuario. 
- No podrá ser reutilizado por otro usuario. 
- Permitirá identificar inequívocamente a un usuario. 

RN-003 — Identidad y nombre mostrado

El usuario deberá proporcionar:

- Nombre real. 
- Apellido real. 
- Nombre mostrado. 

El nombre real y apellido real no podrán modificarse desde la aplicación, mientras que el nombre mostrado podrá modificarse.

Justificación: Se separa la identidad registrada del nombre utilizado para representar al usuario dentro de la aplicación.

RN-004 — Correo electrónico único

Cada cuenta deberá estar asociada a un correo electrónico único dentro de PrestApp.

El correo electrónico no podrá ser utilizado simultáneamente por dos cuentas.

Justificación: El correo electrónico forma parte del mecanismo de autenticación y permite identificar una cuenta.

-----
**3.4.2 Reglas relacionadas con contactos**

RN-005 — Usuarios registrados como requisito para contacto

Solo podrán establecerse relaciones de contacto entre usuarios que posean una cuenta registrada en PrestApp.

RN-006 — Identificación mediante PrestApp ID o correo

Un usuario podrá localizar a otro usuario mediante:

- Correo electrónico exacto. 
- PrestApp ID. 

La búsqueda deberá corresponder exactamente al identificador proporcionado.

Justificación: Evita confusiones derivadas de nombres iguales o similares.

RN-007 — Aceptación de contacto

Una relación de contacto deberá ser aceptada por el usuario receptor antes de considerarse establecida.

Justificación: PrestApp busca que las interacciones se realicen entre personas conocidas y aceptadas mutuamente.

RN-008 — Préstamos únicamente entre contactos

Un préstamo únicamente podrá establecerse entre usuarios que mantengan una relación de contacto válida dentro de PrestApp.

Justificación: Esta es una de las reglas fundamentales del modelo de confianza de la aplicación.

**3.4.3 Reglas relacionadas con los préstamos**

RN-009 — Préstamo entre dos usuarios

Cada préstamo deberá involucrar exactamente a dos participantes:

- Prestamista: usuario que entrega el dinero. 
- Deudor: usuario que recibe el dinero. 

Un usuario no podrá ser simultáneamente prestamista y deudor del mismo préstamo.

RN-010 — Monto mínimo

El monto de un préstamo deberá ser como mínimo:

USD 0,01

No se permitirán valores iguales a cero ni valores negativos.

RN-011 — Moneda

Todos los préstamos de PrestApp utilizarán exclusivamente:

Dólares estadounidenses (USD).

No existirá conversión entre monedas dentro del sistema.

RN-012 — Valores decimales

Los préstamos podrán utilizar valores con centavos.

Por ejemplo:

- USD 1,00 
- USD 5,50 
- USD 25,75 
- USD 100,99 

El sistema deberá manejar correctamente los valores monetarios definidos para dólares estadounidenses.

RN-013 — Sin intereses

Los préstamos registrados en PrestApp no generarán intereses.

El valor registrado del préstamo será el valor que deberá pagarse.

RN-014 — Sin fecha de vencimiento

Los préstamos no tendrán fecha límite o fecha de vencimiento obligatoria.

Por lo tanto, el sistema no deberá considerar el paso del tiempo como una condición para modificar automáticamente el estado de un préstamo.

RN-015 — Un único pago

Cada préstamo deberá liquidarse mediante un único pago.

No se permitirán pagos parciales.

Justificación: Los pagos parciales quedan fuera del alcance del MVP y podrán considerarse como una mejora futura.

**3.4.4 Reglas relacionadas con el ciclo de vida del préstamo**

RN-016 — Aceptación obligatoria

Un préstamo creado deberá ser aceptado por el deudor antes de que pueda pasar al estado Pendiente de pago.

RN-017 — Rechazo del préstamo

El deudor podrá rechazar un préstamo que se encuentre en estado Pendiente de aceptación.

Una vez rechazado, el préstamo pasará al estado:

Rechazado

y no podrá volver a aceptarse.

RN-018 — Cancelación del préstamo

El prestamista podrá cancelar un préstamo únicamente mientras este se encuentre en estado:

Pendiente de aceptación

Una vez aceptado, el préstamo no podrá ser cancelado.

Justificación: Una vez que ambas partes han aceptado la operación, el préstamo forma parte del compromiso registrado entre ellas.

RN-019 — Estados del préstamo

Un préstamo deberá encontrarse siempre en uno y solo uno de los siguientes estados:

Activos

1. Pendiente de aceptación. 
1. Pendiente de pago. 
1. Pago reportado / pendiente de confirmación. 

   Finales

4. Pagado. 
4. Rechazado. 
4. Cancelado. 

RN-020 — Transiciones válidas

Las transiciones permitidas serán:

Pendiente de aceptación

`        `│

`        `├── Aceptar ───────► Pendiente de pago

`        `│

`        `├── Rechazar ──────► Rechazado

`        `│

`        `└── Cancelar ──────► Cancelado


Pendiente de pagos

`        `│

`        `└── He pagado ─────► Pago reportado /

`                             `pendiente de confirmación


Pago reportado /

pendiente de confirmación

`        `│

`        `└── Confirmar ─────► Pagado

No podrán realizarse transiciones fuera de este flujo.

RN-021 — Confirmación del pago

El préstamo únicamente podrá pasar a Pagado cuando el prestamista confirme que recibió el dinero.

El hecho de que el deudor presione "He pagado" no será suficiente para considerar el préstamo pagado.

RN-022 — Reporte de pago

Cuando el deudor presione "He pagado", el préstamo pasará a:

Pago reportado / pendiente de confirmación

El sistema notificará al prestamista para que este pueda confirmar la recepción.

No será necesario adjuntar evidencia del pago.

RN-023 — Confirmación sin evidencia

El prestamista podrá confirmar la recepción del dinero directamente mediante la opción correspondiente.

PrestApp no requerirá fotografías, comprobantes bancarios ni otros documentos como evidencia de la recepción del pago.

Justificación: La aplicación se basa en la confianza mutua entre los usuarios.

-----
**3.4.5 Reglas de integridad e historial**

RN-024 — Inmutabilidad del préstamo

Una vez creado un préstamo, sus datos fundamentales no podrán ser modificados.

Entre estos datos se incluyen:

- Prestamista. 
- Deudor. 
- Monto. 
- Moneda. 
- Fecha y hora de creación. 

Justificación: La inmutabilidad garantiza la integridad y trazabilidad del registro.

RN-025 — Conservación de préstamos

Los préstamos no deberán eliminarse físicamente del sistema.

Incluso los préstamos:

- Rechazados. 
- Cancelados. 
- Pagados. 

  deberán conservarse en el historial.

RN-026 — Registro de fechas y horas

El sistema deberá registrar automáticamente las fechas y horas correspondientes a los principales acontecimientos del préstamo:

- Creación. 
- Aceptación. 
- Rechazo. 
- Reporte de pago. 
- Confirmación. 
- Cancelación. 

Estas fechas serán generadas por el sistema y no podrán ser modificadas por los usuarios.

RN-027 — Estados finales inmutables

Cuando un préstamo alcance cualquiera de los siguientes estados:

- Pagado. 
- Rechazado. 
- Cancelado. 

no podrá regresar a un estado anterior ni continuar su ciclo de vida.

Por ejemplo:

Pagado → ❌ Pendiente de pago

Rechazado → ❌ Pendiente de aceptación

Cancelado → ❌ Pendiente de aceptación

3\.4.6 Reglas de privacidad

RN-028 — Exposición limitada de información personal

El sistema no deberá mostrar de manera generalizada el nombre real, apellido real y correo electrónico de los usuarios.

La información visible deberá limitarse a la necesaria para cada funcionalidad.

Justificación: Mantener la privacidad de los usuarios y aplicar el principio de minimización de datos.

RN-029 — Identificación mediante PrestApp ID

El PrestApp ID será el identificador principal para distinguir inequívocamente a un usuario dentro de las interacciones de la plataforma.

Esto evitará depender exclusivamente del nombre mostrado.

**3.4.7 Reglas de sincronización**

RN-030 — Fuente de verdad

Cloud Firestore será la fuente de verdad para la información persistente de PrestApp.

Las notificaciones de Firebase Cloud Messaging no determinarán el estado real de un préstamo.

RN-031 — Sincronización de estados

Los cambios de estado de un préstamo deberán ser persistidos en Cloud Firestore antes de considerarse cambios válidos dentro del sistema.

RN-032 — Operaciones críticas requieren conexión

Las operaciones que modifiquen información compartida deberán requerir conexión con los servicios backend.

Esto incluye:

- Crear préstamo. 
- Aceptar. 
- Rechazar. 
- Cancelar. 
- Reportar pago. 
- Confirmar recepción. 
- Agregar contacto. 
- Modificar información permitida del perfil. 

RN-033 — Consulta offline

Cuando no exista conexión, PrestApp permitirá únicamente consultar información previamente sincronizada.

El usuario podrá consultar:

- Préstamos. 
- Historial. 
- Contactos. 

No podrá realizar operaciones que modifiquen información compartida.

**3.4.8 Regla de confianza mutua**

RN-034 — Confirmación por ambas partes

Las acciones relacionadas con el ciclo de vida del préstamo deberán respetar la participación de cada usuario.

En particular:

- El deudor confirma que realizó el pago mediante "He pagado". 
- El prestamista confirma que recibió el dinero mediante "Confirmar recepción". 
- El préstamo solo será considerado Pagado después de ambas acciones. 

  Esta regla representa directamente el principio fundamental de PrestApp:

Seguimiento y confianza mutua entre las partes.

1. # **Caso de Uso**
   1. ## <a name="_toc_250000"></a>**Diagrama de casos de uso**

**4.1 Diagrama de Casos de Uso**

**4.1.1 Actores del sistema**

A partir del ERS, identificamos los siguientes actores:

**Actor principal: Usuario**

El actor **Usuario** representa a cualquier persona registrada y autenticada que utiliza PrestApp.

Sin embargo, dentro de los préstamos, un mismo usuario puede asumir dos roles:

- **Prestamista** 
- **Deudor** 

No considero necesario crear dos actores independientes en UML porque una misma persona puede desempeñar ambos roles dependiendo del préstamo.

Por ejemplo:

`              `Usuario

`             `/       \

`            `/         \

`     `Prestamista     Deudor

Estos son **roles funcionales**, no necesariamente actores independientes.

-----
**Actor externo: Firebase Authentication**

Representa el servicio encargado de:

- autenticación; 
- inicio de sesión; 
- gestión de credenciales; 
- recuperación/cambio de contraseña según el flujo definido. 
-----
**Actor externo: Cloud Firestore**

Representa el backend encargado de:

- almacenar usuarios; 
- almacenar contactos; 
- almacenar préstamos; 
- almacenar estados; 
- almacenar fechas y horas; 
- sincronizar información. 
-----
**Actor externo: Firebase Cloud Messaging**

Representa el servicio encargado de enviar las notificaciones relacionadas con:

- nuevos préstamos; 
- cambios que requieren atención; 
- reporte de pago; 
- otros eventos definidos en los requisitos funcionales. 
-----
**4.1.2 Casos de uso principales**

A partir de los requisitos que hemos definido, podemos organizar los casos de uso en grupos.

**A. Autenticación y cuenta**

|**ID**|**Caso de uso**|
| :- | :- |
|CU-01|Registrarse|
|CU-02|Iniciar sesión|
|CU-03|Cerrar sesión|
|CU-04|Gestionar perfil|
|CU-05|Cambiar contraseña|

-----
**B. Contactos**

|**ID**|**Caso de uso**|
| :- | :- |
|CU-06|Buscar usuario|
|CU-07|Enviar solicitud de contacto|
|CU-08|Gestionar solicitud de contacto|
|CU-09|Consultar contactos|
|CU-10|Eliminar contacto|

-----
**C. Préstamos**

|**ID**|**Caso de uso**|
| :- | :- |
|CU-11|Crear préstamo|
|CU-12|Consultar préstamos|
|CU-13|Aceptar préstamo|
|CU-14|Rechazar préstamo|
|CU-15|Cancelar préstamo|
|CU-16|Reportar pago|
|CU-17|Confirmar recepción del pago|
|CU-18|Consultar historial|

-----
**D. Sincronización y notificaciones**

|**ID**|**Caso de uso**|
| :- | :- |
|CU-19|Sincronizar información|
|CU-20|Recibir notificación|
|CU-21|Consultar información offline|

-----
**4.1.3 Relaciones importantes entre casos de uso**

Aquí es donde debemos tener cuidado con UML.

Por ejemplo, **Crear préstamo** no debería ser un caso de uso completamente aislado.

Conceptualmente tenemos:

Usuario

`   `│

`   `▼

Crear préstamo

`   `│

`   `├── Validar contacto

`   `├── Validar monto

`   `├── Registrar préstamo

`   `└── Notificar receptor

Pero no necesariamente todos estos pasos deben aparecer como casos de uso independientes en el diagrama.

Para el diagrama principal recomiendo mantenerlo **limpio y entendible**, y dejar las validaciones como parte del flujo de cada caso de uso.

-----
**4.1.4 Flujo general de los casos de uso**

El núcleo de PrestApp queda representado así:

`                         `PRESTAPP

`                         `Usuario

`                            `│

`              `┌─────────────┼─────────────┐

`              `│             │             │

`              `▼             ▼             ▼

`        `Gestionar       Gestionar      Gestionar

`         `cuenta         contactos      préstamos



`                                          `│

`                    `┌─────────────────────┼────────────────────┐

`                    `│                     │                    │

`                    `▼                     ▼                    ▼

`              `Crear préstamo       Consultar préstamos   Historial

`                    `│

`                    `▼

`          `Pendiente de aceptación

`                    `│

`              `┌─────┴─────┐

`              `▼           ▼

`           `Aceptar      Rechazar

`              `│           │

`              `▼           ▼

`       `Pendiente pago   Rechazado

`              `│

`              `▼

`        `Reportar pago

`              `│

`              `▼

`    `Pago reportado / pendiente

`       `de confirmación

`              `│

`              `▼

`      `Confirmar recepción

`              `│

`              `▼

`            `Pagado

-----
**4.1.5 Relaciones con Firebase**

En el diagrama general también debemos mostrar que PrestApp depende de servicios externos.

Conceptualmente:

`                         `┌──────────────────────┐

`                         `│    Firebase Auth      │

`                         `└──────────▲───────────┘

`                                    `│

`                                    `│

┌──────────┐                ┌───────┴────────┐

│          │                │                │

│  Usuario ├───────────────►│    PrestApp    │

│          │                │                │

└──────────┘                └───┬────────┬───┘

`                                `│        │

`                         `┌──────▼───┐ ┌──▼─────────────┐

`                         `│Firestore │ │      FCM       │

`                         `└──────────┘ └────────────────┘

Esto es importante porque nuestro ERS ya estableció claramente la arquitectura tecnológica:

**Frontend**

Kotlin + Jetpack Compose

**Backend**

Firebase Authentication\
Cloud Firestore\
Firebase Cloud Messaging

1. # **Matriz de Trazabilidad**
La siguiente matriz vincula cada requisito funcional con los casos de uso que lo realizan y las reglas del dominio que lo fundamentan, garantizando la coherencia y completitud de la especificación.

|**Código RF**|**Nombre del Requisito Funcional**|**Caso de Uso Relacionado**|**Regla(s) del Dominio**|**Prioridad**|
| :- | :- | :- | :- | :-: |
|**RF-01**|Iniciar aplicación|CU-01 Iniciar juego|No aplica|Alta|
|**RF-02**|Mostrar menú principal|CU-01 Iniciar juego|No aplica|Alta|
|**RF-03**|Seleccionar nivel|CU-02 Seleccionar nivel|RD-12|Alta|
|**RF-04**|Cargar nivel|CU-02 Seleccionar nivel|RD-01, RD-02, RD-03, RD-12|Alta|
|**RF-05**|Controlar el movimiento del jugador|CU-03 Jugar nivel|RD-04, RD-05, RD-06|Alta|
|**RF-06**|Gestionar el movimiento de cajas|CU-03 Jugar nivel|RD-07, RD-08, RD-09|Alta|
|**RF-07**|Deshacer movimiento|CU-03 Jugar nivel|RD-04, RD-07|Media|
|**RF-08**|Reiniciar nivel|CU-04 Reiniciar nivel|RD-12|Media|
|**RF-09**|Contabilizar movimientos|CU-03 Jugar nivel|RD-05|Media|
|**RF-10**|Detectar bloqueo (Deadlock)|CU-03 Jugar nivel|RD-07, RD-09, RD-10|Alta|
|**RF-11**|Verificar la finalización del nivel|CU-03 Jugar nivel|RD-11|Alta|
|**RF-12**|Gestionar el progreso del jugador|CU-03 Jugar nivel|RD-11, RD-12|Alta|
|**RF-13**|Abandonar la partida actual|CU-05 Abandonar partida|RD-13|Media|