# **CU-01 — Registrarse** 

# **ID** 

# **CU-01** 

# **Nombre** 

# **Registrarse** 

# **Objetivo** 

Permitir que una persona que aún no posee una cuenta cree una cuenta válida en PrestApp. 

# **Actor principal** 

# **Usuario no registrado** 

# **Actores secundarios** 

- Firebase Authentication 

- Cloud Firestore 

# **Precondiciones** 

1. El usuario no debe tener una cuenta registrada con el correo proporcionado. 

2. Debe disponer de los datos requeridos para el registro. 

El RF-001 establece como datos de entrada nombre real, apellido real, nombre mostrado, correo electrónico y contraseña. 

# **Postcondiciones** 

1. La cuenta queda creada. 

2. Se genera un **PrestApp ID único** . 

3. Se crea el perfil correspondiente en Firestore. 

4. El perfil queda asociado al UID generado por Firebase. 

5. El usuario puede autenticarse en PrestApp. 

# **Entradas** 

- Nombre real. 

- Apellido real. 

- Nombre mostrado. 

- Correo electrónico. 

- Contraseña. 

# **Salidas** 

- Cuenta creada. 

- PrestApp ID generado. 

- Acceso al sistema o confirmación de registro. 

- Mensaje de error cuando el registro no puede completarse. 

# **Flujo principal** 

1. El usuario selecciona **Registrarse** . 

2. PrestApp muestra el formulario de registro. 

3. El usuario introduce los datos requeridos. 

4. PrestApp valida los datos. 

5. PrestApp solicita a Firebase Authentication la creación de la cuenta. 

6. Firebase Authentication crea la cuenta y proporciona el UID. 

7. PrestApp genera el PrestApp ID. 

8. PrestApp crea el perfil del usuario en Cloud Firestore. 

9. PrestApp asocia el perfil con el UID. 

10. PrestApp confirma el registro. 

11. El usuario queda en condiciones de autenticarse. 

# **Flujos alternativos** 

# **FA-01 — Correo ya registrado** 

1. Firebase Authentication detecta que el correo ya está asociado a una cuenta. 

2. PrestApp rechaza el registro. 

3. Se informa al usuario. 

# **FA-02 — Datos inválidos** 

1. PrestApp detecta información inválida. 

2. No se crea la cuenta. 

3. Se informa al usuario qué dato debe corregirse. 

# **Flujos de excepción** 

# **FE-01 — Error de comunicación con Firebase** 

1. PrestApp intenta crear la cuenta. 

2. Se produce un error de comunicación. 

3. PrestApp informa que el registro no pudo completarse. 

4. No se presenta la operación como exitosa. 

# **Reglas de negocio relacionadas** 

- **RN-001** — Usuario registrado. 

- **RN-002** — Identificación única del usuario. 

- **RN-003** — Identidad y nombre mostrado. 

- **RN-004** — Correo electrónico único. 

# **Requisitos funcionales relacionados** 

- **RF-001** — Registrar usuario. 

# **Requisitos no funcionales relevantes** 

- **RNF-001** — Autenticación segura. 

- **RNF-003** — Protección de contraseñas. 

- **RNF-004** — Comunicación segura. 

- **RNF-005** — Minimización de datos personales. 

# **CU-02 — Iniciar sesión** 

# **ID** 

# **CU-02** 

# **Nombre** 

# **Iniciar sesión** 

# **Objetivo** 

Permitir que un usuario registrado se autentique y acceda a las funcionalidades protegidas de PrestApp. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Firebase Authentication** 

# **Precondiciones** 

1. El usuario debe poseer una cuenta registrada. 

2. Debe proporcionar correo y contraseña. 

# **Postcondiciones** 

1. Se establece una sesión autenticada. 

2. El usuario obtiene acceso a las funcionalidades autorizadas. 

# **Entradas** 

- Correo electrónico. 

- Contraseña. 

# **Salidas** 

- Acceso autorizado. 

- Sesión autenticada. 

- Mensaje de autenticación fallida cuando corresponda. 

# **Flujo principal** 

1. El usuario introduce su correo. 

2. Introduce su contraseña. 

3. PrestApp envía las credenciales a Firebase Authentication. 

4. Firebase Authentication valida las credenciales. 

5. Firebase Authentication confirma la autenticación. 

6. PrestApp establece la sesión. 

7. Se permite el acceso al contenido autorizado. 

# **Flujo alternativo** 

# **FA-01 — Credenciales incorrectas** 

1. Firebase Authentication rechaza las credenciales. 

2. PrestApp no establece la sesión. 

3. Se informa al usuario del fallo de autenticación. 

# **Flujos de excepción** 

# **FE-01 — Error de comunicación** 

1. PrestApp no puede completar la comunicación con Firebase Authentication. 

2. No se establece una sesión. 

3. Se informa al usuario. 

# **Reglas de negocio** 

- **RN-001** — Usuario registrado. 

# **Requisitos funcionales** 

- **RF-002** — Iniciar sesión. 

# **RNF relevantes** 

- **RNF-001** — Autenticación segura. 

- **RNF-003** — Protección de contraseñas. 

- **RNF-004** — Comunicación segura. 

# **CU-03 — Cerrar sesión** 

# **ID** 

# **CU-03** 

# **Nombre** 

# **Cerrar sesión** 

# **Objetivo** 

Permitir al usuario finalizar explícitamente su sesión autenticada. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Firebase Authentication** 

# **Precondición** 

El usuario debe tener una sesión activa. 

# **Postcondiciones** 

1. La sesión queda finalizada. 

2. El usuario deja de tener acceso a las funciones protegidas. 

3. La aplicación muestra la pantalla de inicio de sesión. 

# **Entradas** 

- Solicitud de cierre de sesión. 

# **Salidas** 

- Sesión finalizada. 

- Pantalla de inicio de sesión. 

# **Flujo principal** 

1. El usuario selecciona **Cerrar sesión** . 

2. PrestApp solicita a Firebase Authentication finalizar la sesión. 

3. Firebase Authentication finaliza la sesión. 

4. PrestApp actualiza el estado de autenticación. 

5. PrestApp redirige al inicio de sesión. 

# **Flujo alternativo** 

No se define un flujo alternativo funcional en el ERS. 

# **Flujo de excepción** 

# **FE-01 — Error al finalizar sesión** 

Si se produce un error de comunicación, PrestApp no deberá presentar una operación no confirmada como exitosa. 

# **Reglas de negocio** 

- **RN-001** — Usuario registrado. 

# **Requisitos funcionales** 

- **RF-004** — Cerrar sesión. 

# **RNF relevantes** 

- **RNF-001** 

- **RNF-004** 

# **CU-04 — Gestionar perfil** 

Aquí aplicamos **tu decisión** : la contraseña queda fuera. 

# **ID** 

# **CU-04** 

# **Nombre** 

# **Gestionar perfil** 

# **Objetivo** 

Permitir al usuario consultar y modificar la información de perfil que PrestApp permite editar. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondición** 

El usuario debe estar autenticado. 

# **Postcondiciones** 

- La información del perfil queda disponible para consulta. 

- Si se realizó una modificación válida, el nombre mostrado queda actualizado. 

# **Entradas** 

Para consulta: 

- Solicitud de acceso al perfil. 

Para modificación: 

- Nuevo nombre mostrado. 

# **Salidas** 

- Información del perfil. 

- Perfil actualizado. 

- Mensaje de error si la actualización es inválida. 

# **Flujo principal — Consultar** 

1. El usuario accede a Perfil. 

2. PrestApp identifica al usuario autenticado. 

3. PrestApp recupera su información. 

4. Se muestra el perfil. 

# **Flujo principal — Actualizar** 

1. El usuario selecciona modificar perfil. 

2. PrestApp muestra los datos editables. 

3. El usuario modifica el nombre mostrado. 

4. PrestApp valida el nuevo valor. 

5. PrestApp actualiza la información correspondiente. 

6. PrestApp confirma la actualización. 

# **Flujos alternativos** 

# **FA-01 — Datos inválidos** 

1. PrestApp detecta que el nuevo nombre mostrado no es válido. 

2. Rechaza la modificación. 

3. Solicita al usuario corregir el dato. 

# **Reglas de negocio** 

- **RN-003** — Identidad y nombre mostrado. 

- **RN-002** — Identificación única del usuario. 

# **Requisitos funcionales** 

- **RF-006** — Consultar perfil. 

- **RF-007** — Actualizar perfil. 

# **RNF relevantes** 

- **RNF-002** — Control de acceso. 

- **RNF-005** — Minimización de datos. 

- **RNF-006** — Protección de información personal. 

# **CU-05 — Recuperar contraseña** 

Este es el caso de uso nuevo que acabamos de separar. 

# **ID** 

# **CU-05** 

# **Nombre** 

# **Recuperar contraseña** 

# **Objetivo** 

Permitir al usuario iniciar el proceso de recuperación de su contraseña mediante el correo electrónico asociado a su cuenta. 

# **Actor principal** 

# **Usuario** 

Aquí hay una pequeña precisión respecto al ERS: RF-005 dice "Usuario registrado", pero el flujo está pensado para iniciarse **desde la pantalla de autenticación** , por lo que no exigiremos una sesión activa. 

# **Actor secundario** 

# **Firebase Authentication** 

# **Precondiciones** 

1. El usuario debe proporcionar una dirección de correo válida. 

2. El proceso debe iniciarse desde la funcionalidad de recuperación de contraseña. 

# **No requiere una sesión autenticada.** 

Esto es precisamente lo que diferencia este CU de Cambiar contraseña. 

# **Postcondiciones** 

Cuando corresponda a una cuenta existente: 

- Firebase Authentication habrá enviado el mecanismo de recuperación. 

- El usuario podrá continuar el proceso de recuperación. 

# **Entradas** 

- Dirección de correo electrónico. 

# **Salidas** 

- Confirmación de solicitud. 

- Mensaje de error cuando corresponda. 

# **Flujo principal** 

1. El usuario se encuentra en la pantalla de inicio de sesión. 

2. Selecciona **¿Olvidaste tu contraseña?** 

3. PrestApp solicita el correo electrónico. 

4. El usuario introduce su correo. 

5. PrestApp valida el formato. 

6. PrestApp solicita a Firebase Authentication el mecanismo de recuperación. 

7. Firebase Authentication procesa la solicitud. 

8. PrestApp informa al usuario sobre la solicitud. 

# **Flujo alternativo** 

# **FA-01 — Correo no asociado** 

El mecanismo de recuperación no puede completarse para una cuenta inexistente y PrestApp informa el resultado correspondiente. 

Aquí debemos ser cuidadosos: **el ERS no especifica exactamente qué mensaje debe mostrarse para un correo inexistente** , por lo que no voy a inventar uno. 

# **Flujo de excepción** 

# **FE-01 — Error de comunicación con Firebase Authentication** 

1. PrestApp no puede completar la solicitud. 

2. No presenta la recuperación como realizada. 

3. Informa al usuario del error. 

# **Reglas de negocio relacionadas** 

- **RN-001** — Usuario registrado. 

- **RN-004** — Correo electrónico único. 

# **Requisitos funcionales** 

- **RF-005** — Recuperar contraseña. 

# **RNF relevantes** 

- **RNF-001** — Autenticación segura. 

- **RNF-003** — Protección de contraseñas. 

- **RNF-004** — Comunicación segura. 

# **CU-06 — Cambiar contraseña** 

# **Objetivo** 

Permitir al usuario autenticado modificar su contraseña de acceso. 

# **Actor principal** 

# **Usuario registrado y autenticado** 

# **Actor secundario** 

# **Firebase Authentication** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. Debe existir una cuenta válida. 

# **Postcondiciones** 

1. La nueva contraseña queda establecida. 

2. La contraseña anterior deja de ser válida. 

3. La aplicación mantiene la cuenta protegida mediante Firebase Authentication. 

# **Entradas** 

- Contraseña actual, cuando el mecanismo de autenticación lo requiera. 

- Nueva contraseña. 

- Confirmación de nueva contraseña. 

# **Salidas** 

- Confirmación del cambio. 

- Mensaje de error si la operación falla. 

# **Flujo principal** 

1. El usuario accede a la opción **Cambiar contraseña** . 

2. PrestApp solicita la información necesaria. 

3. El usuario introduce la nueva contraseña. 

4. PrestApp valida los datos. 

5. PrestApp solicita a Firebase Authentication el cambio. 

6. Firebase Authentication procesa la operación. 

7. PrestApp informa que la contraseña fue actualizada. 

# **Flujos alternativos** 

# **FA-01 — Datos inválidos** 

1. PrestApp detecta que los datos no cumplen las condiciones requeridas. 

2. Rechaza la operación. 

3. Solicita corregir la información. 

# **Excepción** 

# **FE-01 — Error de Firebase Authentication** 

La aplicación informa que no fue posible completar el cambio. 

# **Reglas de negocio** 

- RN-001 — Usuario registrado. 

- RN-003 — Identidad y nombre mostrado. 

# **Requisitos funcionales** 

- **RF-007** , únicamente en lo referente al cambio de contraseña. 

# **RNF relevantes** 

- RNF-001 — Autenticación segura. 

- RNF-003 — Protección de contraseñas. 

- RNF-004 — Comunicación segura. 

# **CU-07 — Buscar usuario** 

# **Objetivo** 

Permitir localizar un usuario registrado mediante su **PrestApp ID o correo electrónico exacto** . 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. Debe proporcionar un identificador válido. 

# **Postcondiciones** 

- Se muestra el usuario encontrado si existe. 

- El usuario podrá iniciar una solicitud de contacto cuando corresponda. 

# **Entradas** 

- PrestApp ID, o 

- correo electrónico exacto. 

# **Salidas** 

- Usuario encontrado. 

- Indicación de que no existe. 

# **Flujo principal** 

1. El usuario accede a la búsqueda. 

2. Selecciona o introduce el identificador. 

3. Introduce el PrestApp ID o correo. 

4. PrestApp realiza una búsqueda exacta. 

5. Cloud Firestore devuelve el resultado correspondiente. 

6. PrestApp muestra la información permitida. 

7. Si el usuario es válido y puede establecerse una relación, se habilita la opción correspondiente. 

El RF-008 establece expresamente que **no se debe mostrar una lista de usuarios** , sino realizar coincidencia exacta. 

# **Flujos alternativos** 

# **FA-01 — Usuario inexistente** 

1. No se encuentra una cuenta coincidente. 

2. PrestApp informa que no existe un usuario correspondiente. 

# **FA-02 — Identificador inválido** 

1. El dato introducido no cumple el formato esperado. 

2. Se solicita una corrección. 

# **Reglas de negocio** 

- RN-002 — Identificación única mediante PrestApp ID. 

- RN-005 — Usuarios registrados como requisito para contacto. 

- RN-006 — Identificación mediante PrestApp ID o correo. 

# **Requisitos funcionales** 

- **RF-008 — Identificar y buscar usuario** 

# **RNF relevantes** 

- RNF-002 — Control de acceso. 

- RNF-005 — Minimización de datos personales. 

- RNF-006 — Protección de información personal. 

# **CU-08 — Gestionar contactos** 

Aquí tenemos un caso de uso más grande porque engloba las operaciones definidas para la relación de contactos. 

# **Objetivo** 

Permitir al usuario establecer, consultar, aceptar, rechazar y eliminar relaciones de contacto dentro de PrestApp. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. Para establecer una relación, el otro usuario debe estar registrado. 

3. Para eliminar un contacto, debe existir una relación activa. 

# **Postcondiciones** 

Dependiendo de la operación: 

- Se crea una solicitud pendiente. 

- Se acepta una solicitud y se establece la relación. 

- Se rechaza una solicitud. 

- Se elimina una relación existente. 

# **Operaciones incluidas** 

CU-08 Gestionar contactos 

│ 

- ├── Enviar solicitud 

- ├── Consultar solicitudes 

- ├── Aceptar solicitud 

- ├── Rechazar solicitud 

# ├── Consultar contactos 

# └── Eliminar contacto 

No vamos a convertir estas operaciones en seis casos de uso independientes en UML-1 porque el ERS las agrupó expresamente dentro de **CU-07 Gestionar contactos** —que en nuestra numeración corregida pasa a ser CU-08—. 

# **Flujo principal — Enviar solicitud** 

1. El usuario busca al destinatario. 

2. Selecciona al usuario encontrado. 

3. Solicita establecer contacto. 

4. PrestApp verifica que ambos sean usuarios válidos. 

5. Verifica que no exista una relación activa. 

6. Verifica que no exista una solicitud pendiente. 

7. Registra la solicitud. 

8. Se genera la notificación correspondiente. 

El RF-009 prohíbe solicitudes duplicadas, solicitudes al propio usuario y solicitudes hacia contactos existentes. 

# **Flujo alternativo — Aceptar solicitud** 

1. El receptor consulta sus solicitudes pendientes. 

2. Selecciona una solicitud. 

3. Acepta la solicitud. 

4. PrestApp registra la aceptación. 

5. Se establece la relación de contacto. 

6. Ambos usuarios podrán visualizar la relación. 

# **Flujo alternativo — Rechazar solicitud** 

1. El receptor consulta una solicitud. 

2. Selecciona rechazar. 

3. PrestApp registra el rechazo. 

4. No se crea ninguna relación. 

El RF-012 establece que después del rechazo el solicitante no debe aparecer como contacto. 

# **Flujo alternativo — Consultar contactos** 

1. El usuario solicita sus contactos. 

2. PrestApp recupera las relaciones aceptadas. 

3. Muestra los contactos disponibles. 

4. Se presenta principalmente nombre mostrado y PrestApp ID. 

El ERS establece que únicamente deben aparecer relaciones aceptadas. 

# **Flujo alternativo — Eliminar contacto** 

1. El usuario selecciona un contacto. 

2. PrestApp comprueba que no existan préstamos activos entre ambos. 

3. Si no existen, elimina la relación. 

4. Si existen, rechaza la operación e informa al usuario. 

El RF-014 establece expresamente esta restricción. 

# **Excepción** 

# **FE-01 — Sin conexión** 

Las operaciones que modifican la relación de contacto requieren conexión con Firebase. La regla RN-032 establece esta restricción. 

# **Reglas de negocio** 

- RN-005 — Usuarios registrados como requisito para contacto. 

- RN-006 — Identificación mediante PrestApp ID o correo. 

- RN-007 — Aceptación de contacto. 

- RN-028 — Eliminación de contacto. 

- RN-029 — Identificación mediante PrestApp ID. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- RF-009 — Enviar solicitud. 

- RF-010 — Consultar solicitudes. 

- RF-011 — Aceptar solicitud. 

- RF-012 — Rechazar solicitud. 

- RF-013 — Consultar contactos. 

- RF-014 — Eliminar contacto. 

# **CU-09 — Crear préstamo** 

Este es uno de los casos **más importantes de PrestApp** . 

# **Objetivo** 

Permitir al usuario registrar un nuevo préstamo dirigido exclusivamente a uno de sus contactos aceptados. 

# **Actor principal** 

# **Usuario registrado actuando como prestamista** 

# **Actores secundarios** 

- Cloud Firestore 

- Firebase Cloud Messaging 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. El destinatario debe ser un contacto aceptado. 

3. Debe existir conexión con Firebase. 

4. El monto debe ser válido. 

# **Entradas** 

- Contacto destinatario. 

- Monto del préstamo. 

# **Salidas** 

- Préstamo creado. 

- Estado: **Pendiente de aceptación** . 

- Fecha y hora de creación. 

- Notificación al deudor. 

# **Flujo principal** 

1. El prestamista selecciona **Nuevo préstamo** . 

2. PrestApp muestra sus contactos aceptados. 

3. El usuario selecciona al destinatario. 

4. Introduce el monto. 

5. PrestApp valida el monto. 

6. PrestApp verifica que el destinatario siga siendo un contacto válido. 

7. PrestApp verifica la conectividad. 

8. Se crea el préstamo. 

9. El sistema registra automáticamente fecha y hora. 

10. El estado inicial se establece como **Pendiente de aceptación** . 

11. Los datos fundamentales quedan inmutables. 

12. Se persiste el préstamo en Cloud Firestore. 

13. Se genera la notificación correspondiente al deudor. 

El RF-016 establece exactamente estas condiciones: préstamo hacia contacto aceptado, monto mínimo de USD 0,01, estado inicial Pendiente de aceptación y registro automático de fecha/hora. 

# **Flujos alternativos** 

# **FA-01 — Monto inválido** 

Se rechaza el préstamo. 

El monto debe: 

- ser positivo; 

- ser ≥ USD 0,01; 

- tener máximo dos decimales. 

# **FA-02 — El destinatario ya no es contacto** 

PrestApp rechaza la creación. 

# **FA-03 — Sin conexión** 

La operación no se ejecuta. 

# **Flujos de excepción** 

# **FE-01 — Error al persistir** 

Si Cloud Firestore no confirma correctamente la operación, PrestApp no deberá presentar el préstamo como creado. 

# **Reglas de negocio** 

- RN-008 — Préstamos únicamente entre contactos. 

- RN-009 — Aceptación del préstamo. 

- RN-010 — Monto mínimo USD 0,01. 

- RN-011 — Moneda USD. 

- RN-012 — Máximo dos decimales. 

- RN-013 — Fecha de creación automática. 

- RN-024 — Inmutabilidad. 

- RN-030 — Firestore como fuente de verdad. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- RF-016 — Crear préstamo. 

- RF-017 — Validar monto. 

- RF-018 — Mantener inmutabilidad del préstamo. 

# **RNF relevantes** 

- RNF-001 — Seguridad. 

- RNF-002 — Control de acceso. 

- RNF-005 — Minimización de datos. 

- RNF-006 — Protección de información personal. 

- RNF-009 — Tiempo de actualización. 

- RNF-011 — Integridad. 

# **CU-10 — Consultar préstamos** 

# **Objetivo** 

Permitir al usuario consultar únicamente los préstamos en los que participa. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. Debe existir información de préstamos asociada al usuario. 

# **Entradas** 

- Identidad del usuario autenticado. 

- Tipo de consulta, según corresponda. 

# **Salidas** 

- Lista de préstamos asociados al usuario. 

- Información organizada según su estado. 

# **Flujo principal** 

1. El usuario accede a sus préstamos. 

2. PrestApp identifica su cuenta. 

3. PrestApp recupera los préstamos donde participa. 

4. Se clasifican según la información correspondiente. 

5. Se muestran al usuario. 

El RF-015 establece que un usuario únicamente puede consultar préstamos donde participe como prestamista o deudor. 

# **Consultas contempladas** 

# **Préstamos que hice** 

Corresponden a aquellos donde el usuario es prestamista. 

# **Préstamos que debo** 

Corresponden a aquellos donde el usuario es deudor. 

# **Flujo alternativo** 

# **FA-01 — Sin préstamos** 

El sistema muestra que no existen préstamos asociados disponibles para consulta. 

# **Excepción** 

# **FE-01 — Usuario no autorizado** 

Si el préstamo no pertenece al usuario autenticado, PrestApp no debe mostrar su información. 

# **Reglas de negocio** 

- RN-019 — Estados del préstamo. 

- RN-024 — Inmutabilidad. 

- RN-030 — Firestore como fuente de verdad. 

- RN-033 — Consulta offline, cuando corresponda. 

# **Requisitos funcionales** 

- RF-015 — Controlar acceso a préstamos. 

- RF-019 — Consultar detalle. 

- RF-032 — Consultar préstamos que hice. 

- RF-033 — Consultar préstamos que debo. 

# **CU-11 — Aceptar préstamo** 

# **Objetivo** 

Permitir al deudor aceptar un préstamo que se encuentra pendiente de aceptación. 

# **Actor principal** 

# **Usuario registrado actuando como deudor** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. El usuario debe ser el deudor del préstamo. 

3. El préstamo debe encontrarse en estado **Pendiente de aceptación** . 

4. El préstamo debe existir y ser accesible para el usuario. 

# **Postcondiciones** 

1. El préstamo pasa a **Pendiente de pago** . 

2. Se registra automáticamente la fecha y hora de aceptación. 

3. El cambio de estado se persiste en Cloud Firestore. 

4. Se genera la notificación correspondiente al prestamista. 

# **Entradas** 

- Identificación del préstamo. 

- Acción **Aceptar** . 

# **Salidas** 

- Estado actualizado a **Pendiente de pago** . 

- Fecha/hora de aceptación. 

- Confirmación de la operación. 

# **Flujo principal** 

1. El deudor consulta sus préstamos pendientes. 

2. Selecciona el préstamo. 

3. PrestApp muestra el detalle. 

4. El usuario selecciona **Aceptar préstamo** . 

5. PrestApp verifica que el usuario sea el deudor. 

6. PrestApp verifica que el estado actual sea **Pendiente de aceptación** . 

7. PrestApp registra la aceptación. 

8. Se registra automáticamente la fecha y hora. 

9. El estado cambia a **Pendiente de pago** . 

10. Se persiste el cambio en Firestore. 

11. Se notifica al prestamista. 

El ERS establece que la aceptación solo puede realizarse cuando el préstamo está pendiente de aceptación y que el nuevo estado es Pendiente de pago. 

# **Flujos alternativos** 

# **FA-01 — Préstamo ya procesado** 

Si el préstamo ya no está en Pendiente de aceptación, la operación se rechaza. 

# **FA-02 — Usuario no autorizado** 

Si el usuario no es el deudor, la operación se rechaza. 

# **Excepciones** 

# **FE-01 — Error de persistencia** 

Si Firestore no confirma el cambio, PrestApp no debe mostrar la aceptación como completada. 

# **Reglas de negocio** 

- RN-009 — Aceptación del préstamo. 

- RN-014 — Registro de aceptación/rechazo. 

- RN-019 — Estados del préstamo. 

- RN-030 — Firestore como fuente de verdad. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- **RF-020 — Aceptar préstamo** 

- **RF-023 — Registrar aceptación/rechazo** 

- **RF-024 — Registrar fecha/hora de aceptación/rechazo** 

# **CU-12 — Rechazar préstamo** 

# **Objetivo** 

Permitir al deudor rechazar un préstamo que se encuentra pendiente de aceptación. 

# **Actor principal** 

# **Usuario registrado actuando como deudor** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. Usuario autenticado. 

2. El usuario debe ser el deudor. 

3. El préstamo debe estar en **Pendiente de aceptación** . 

# **Postcondiciones** 

1. El estado pasa a **Rechazado** . 

2. Se registra la fecha y hora del rechazo. 

3. El préstamo pasa a un estado final. 

4. Se notifica al prestamista. 

# **Flujo principal** 

1. El deudor consulta el préstamo. 

2. Selecciona **Rechazar préstamo** . 

3. PrestApp verifica identidad y participación. 

4. Verifica que el estado sea Pendiente de aceptación. 

5. Registra el rechazo. 

6. Registra automáticamente fecha y hora. 

7. Cambia el estado a **Rechazado** . 

8. Persiste el cambio en Firestore. 

9. Notifica al prestamista. 

El RF-021 establece que el rechazo solo procede desde Pendiente de aceptación y cambia el préstamo a Rechazado. 

# **Flujos alternativos** 

# **FA-01 — Estado incompatible** 

El préstamo ya no está pendiente de aceptación. 

# **FA-02 — Usuario no autorizado** 

El usuario no corresponde al deudor. 

# **Excepción** 

# **FE-01 — Error de persistencia** 

El sistema informa que no pudo completar el rechazo. 

# **Reglas de negocio** 

- RN-009 — Aceptación del préstamo. 

- RN-014 — Registro de aceptación/rechazo. 

- RN-019 — Estados del préstamo. 

- RN-030 — Firestore como fuente de verdad. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- **RF-021 — Rechazar préstamo** 

- **RF-023 — Registrar aceptación/rechazo** 

- **RF-024 — Registrar fecha/hora de aceptación/rechazo** 

# **CU-13 — Cancelar préstamo** 

Este caso tiene una restricción especialmente importante. 

# **Objetivo** 

Permitir al prestamista cancelar un préstamo **únicamente mientras se encuentre pendiente de aceptación** . 

# **Actor principal** 

# **Usuario registrado actuando como prestamista** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. Usuario autenticado. 

2. El usuario debe ser el prestamista. 

3. El préstamo debe encontrarse en **Pendiente de aceptación** . 

# **Postcondiciones** 

1. El estado pasa a **Cancelado** . 

2. Se registra automáticamente fecha y hora de cancelación. 

3. El préstamo queda en estado final. 

4. Se notifica al deudor, cuando corresponda. 

# **Flujo principal** 

1. El prestamista consulta sus préstamos. 

2. Selecciona un préstamo pendiente de aceptación. 

3. Selecciona **Cancelar préstamo** . 

4. PrestApp verifica que sea el prestamista. 

5. Comprueba que el estado sea Pendiente de aceptación. 

6. Registra la cancelación. 

7. Registra fecha y hora. 

8. Cambia el estado a **Cancelado** . 

9. Persiste el cambio en Firestore. 

10. Se genera la notificación correspondiente. 

El RF-022 establece que la cancelación únicamente es posible antes de que el deudor acepte o rechace el préstamo. 

# **Flujos alternativos** 

# **FA-01 — Préstamo ya aceptado** 

La cancelación se rechaza. 

# **FA-02 — Préstamo ya rechazado** 

La cancelación se rechaza. 

# **Excepción** 

# **FE-01 — Error de persistencia** 

No se presenta la cancelación como realizada hasta que se confirme el cambio. 

# **Reglas de negocio** 

- RN-015 — Cancelación del préstamo. 

- RN-019 — Estados del préstamo. 

- RN-024 — Inmutabilidad. 

- RN-030 — Firestore como fuente de verdad. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- **RF-022 — Cancelar préstamo** 

- **RF-031 — Registrar fecha/hora de cancelación** 

# **CU-14 — Reportar pago** 

Este caso representa una transición fundamental: 

Pendiente de pago 

↓ 

Reportar pago 

↓ 

Pago reportado / 

pendiente de confirmación 

# **Objetivo** 

Permitir al deudor informar que ha realizado el pago correspondiente al préstamo. 

# **Actor principal** 

# **Usuario registrado actuando como deudor** 

# **Actores secundarios** 

- Cloud Firestore 

- Firebase Cloud Messaging 

# **Precondiciones** 

1. Usuario autenticado. 

2. Debe ser el deudor. 

3. El préstamo debe estar en **Pendiente de pago** . 

# **Postcondiciones** 

1. El estado pasa a **Pago reportado / pendiente de confirmación** . 

2. Se registra fecha y hora del reporte. 

3. Se persiste el cambio. 

4. Se notifica al prestamista. 

# **Entradas** 

- Identificación del préstamo. 

- Acción **He pagado** . 

# **Salidas** 

- Estado actualizado. 

- Fecha/hora del reporte. 

- Confirmación de la operación. 

# **Flujo principal** 

1. El deudor consulta sus préstamos pendientes de pago. 

2. Selecciona el préstamo. 

3. Selecciona **He pagado** . 

4. PrestApp verifica que el usuario sea el deudor. 

5. Verifica que el estado sea Pendiente de pago. 

6. Registra el reporte. 

7. Registra automáticamente la fecha y hora. 

8. Cambia el estado a **Pago reportado / pendiente de confirmación** . 

9. Persiste la información en Firestore. 

10. Notifica al prestamista. 

El RF-025 define esta transición y establece que el reporte debe registrar automáticamente fecha y hora. 

# **Importante** 

# **No se solicita evidencia de pago.** 

No tendremos: 

- fotografía; 

- comprobante; 

- archivo; 

- número de transferencia. 

El usuario únicamente declara que realizó el pago. 

# **Flujos alternativos** 

# **FA-01 — Estado incorrecto** 

Si el préstamo no está en Pendiente de pago, no puede reportarse el pago. 

# **FA-02 — Usuario no autorizado** 

Si el usuario no es el deudor, la operación se rechaza. 

# **Excepción** 

# **FE-01 — Error de persistencia** 

La operación no se considera realizada hasta que el cambio sea confirmado. 

# **Reglas de negocio** 

- RN-016 — Reporte de pago. 

- RN-019 — Estados del préstamo. 

- RN-020 — Pago único. 

- RN-030 — Firestore como fuente de verdad. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- **RF-025 — Reportar pago** 

- **RF-026 — Registrar fecha/hora del reporte de pago** 

- **RF-027 — Actualizar estado tras reporte** 

# **CU-15 — Confirmar recepción del pago** 

Este es el segundo paso del proceso de pago. 

# **Objetivo** 

Permitir al prestamista confirmar que recibió el pago reportado por el deudor. 

# **Actor principal** 

# **Usuario registrado actuando como prestamista** 

# **Actores secundarios** 

- Cloud Firestore 

- Firebase Cloud Messaging 

# **Precondiciones** 

1. Usuario autenticado. 

2. Debe ser el prestamista. 

3. El préstamo debe estar en **Pago reportado / pendiente de confirmación** . 

# **Postcondiciones** 

1. El préstamo pasa a **Pagado** . 

2. Se registra fecha y hora de confirmación. 

3. El estado final queda persistido. 

4. Se notifica al deudor. 

# **Entradas** 

- Identificación del préstamo. 

- Acción **Confirmar recepción** . 

# **Salidas** 

- Estado Pagado. 

- Fecha/hora de confirmación. 

- Confirmación de la operación. 

# **Flujo principal** 

1. El prestamista consulta los préstamos con pago reportado. 

2. Selecciona el préstamo. 

3. Revisa la información. 

4. Selecciona **Confirmar recepción** . 

5. PrestApp verifica que sea el prestamista. 

6. Verifica que el estado sea Pago reportado / pendiente de confirmación. 

7. Registra la confirmación. 

8. Registra automáticamente fecha y hora. 

9. Cambia el estado a **Pagado** . 

10. Persiste el cambio en Firestore. 

11. Notifica al deudor. 

El RF-028 establece que el préstamo solo pasa a Pagado cuando el prestamista confirma la recepción. 

# **Flujos alternativos** 

# **FA-01 — Pago todavía no reportado** 

Si el estado continúa en Pendiente de pago, no se permite confirmar. 

# **FA-02 — Usuario no autorizado** 

Si quien intenta confirmar no es el prestamista, se rechaza la operación. 

# **Excepción** 

# **FE-01 — Error de persistencia** 

El préstamo no se presenta como Pagado hasta que Firestore confirme la operación. 

# **Reglas de negocio** 

- RN-017 — Confirmación de recepción. 

- RN-018 — Estado Pagado. 

- RN-019 — Estados del préstamo. 

- RN-020 — Pago único. 

- RN-030 — Firestore como fuente de verdad. 

- RN-032 — Operaciones críticas requieren conexión. 

# **Requisitos funcionales** 

- **RF-028 — Confirmar recepción** 

- **RF-029 — Registrar fecha/hora de confirmación** 

- **RF-030 — Actualizar estado a Pagado** 

# **CU-16 — Consultar historial** 

# **Objetivo** 

Permitir al usuario consultar los préstamos que han finalizado y forman parte de su historial. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. Debe existir información histórica asociada al usuario, o el sistema debe poder determinar que no existen registros. 

# **Postcondiciones** 

- El usuario visualiza los préstamos históricos en los que participa. 

- No se modifica ningún préstamo. 

# **Entradas** 

- Identidad del usuario autenticado. 

- Solicitud de consulta del historial. 

# **Salidas** 

- Lista de préstamos históricos. 

- Detalle del préstamo seleccionado. 

# **Flujo principal** 

1. El usuario accede a **Historial** . 

2. PrestApp identifica al usuario autenticado. 

3. PrestApp consulta los préstamos históricos en los que participa. 

4. El sistema recupera los registros correspondientes. 

5. Se muestran los préstamos históricos. 

6. El usuario puede seleccionar un préstamo. 

7. PrestApp muestra su información histórica. 

# **Flujos alternativos** 

# **FA-01 — Historial vacío** 

1. PrestApp determina que no existen préstamos históricos. 

2. Se informa al usuario que no existen registros disponibles. 

# **Excepciones** 

# **FE-01 — Error de consulta** 

Si no es posible recuperar la información, PrestApp informa que la consulta no pudo completarse. 

# **Reglas de negocio** 

- RN-019 — Estados del préstamo. 

- RN-021 — Historial. 

- RN-024 — Inmutabilidad. 

- RN-030 — Firestore como fuente de verdad. 

- RN-033 — Consulta offline. 

# **Requisitos funcionales** 

- **RF-031 — Consultar historial** . 

# **CU-17 — Sincronizar información** 

Este caso es importante porque conecta el funcionamiento online con la información local de PrestApp. 

# **Objetivo** 

Mantener actualizada la información local de PrestApp con los datos almacenados en Cloud Firestore cuando exista conectividad. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Cloud Firestore** 

# **Precondiciones** 

1. El usuario debe estar autenticado. 

2. Debe existir conectividad con Firebase. 

# **Postcondiciones** 

1. La información previamente sincronizable queda actualizada localmente. 

2. Los cambios realizados desde otros dispositivos o por otros usuarios pueden reflejarse en el dispositivo. 

# **Entradas** 

- Estado de autenticación. 

- Conectividad disponible. 

- Información almacenada en Cloud Firestore. 

# **Salidas** 

- Datos sincronizados. 

- Estado local actualizado. 

# **Flujo principal** 

1. PrestApp detecta que existe conexión. 

2. PrestApp obtiene la información correspondiente desde Cloud Firestore. 

3. Compara la información remota con los datos locales. 

4. Actualiza los datos locales que correspondan. 

5. Mantiene disponibles los datos sincronizados. 

6. Finaliza la sincronización. 

# **Flujos alternativos** 

# **FA-01 — No existe conexión** 

1. PrestApp detecta que no existe conectividad. 

2. No ejecuta la sincronización remota. 

3. El usuario continúa pudiendo consultar la información previamente sincronizada. 

# **FA-02 — No existen cambios** 

1. PrestApp consulta la información remota. 

2. Determina que no existen cambios relevantes. 

3. Mantiene la información local. 

# **Excepción** 

# **FE-01 — Error durante la sincronización** 

Si ocurre un error de comunicación o sincronización, PrestApp no debe presentar información no confirmada como sincronizada. 

# **Reglas de negocio** 

- RN-030 — Firestore como fuente de verdad. 

- RN-031 — Sincronización automática. 

- RN-032 — Operaciones críticas requieren conexión. 

- RN-033 — Consulta offline. 

- RN-035 — Consistencia de datos. 

# **Requisitos funcionales** 

- **RF-035** — Sincronizar automáticamente al iniciar sesión. 

- **RF-036** — Sincronizar al recuperar conexión. 

- **RF-037** — Sincronizar cambios relevantes. 

- **RF-038** — Mantener información previamente sincronizada. 

- **RF-039** — Gestionar conflictos de sincronización. 

- **RF-040** — Mantener consistencia. 

- **RF-041** — Registrar operaciones realizadas. 

- **RF-042** — Evitar duplicados. 

El ERS establece que Firestore funciona como fuente central de verdad y que la sincronización debe producirse al iniciar sesión y al recuperar conectividad. 

# **Observación importante** 

No vamos a crear casos de uso separados como: 

- "Gestionar conflictos" 

- "Evitar duplicados" 

- "Registrar operaciones" 

porque son **comportamientos internos de la sincronización** , no objetivos independientes del usuario. 

# **CU-18 — Consultar información offline** 

# **Objetivo** 

Permitir al usuario consultar información que haya sido previamente sincronizada cuando el dispositivo no tenga conexión. 

# **Actor principal** 

# **Usuario registrado** 

# **Precondición** 

1. El usuario debe haber iniciado sesión previamente. 

2. Debe existir información almacenada localmente producto de una sincronización anterior. 

3. El dispositivo puede encontrarse sin conexión. 

# **Postcondiciones** 

- El usuario puede consultar información previamente sincronizada. 

- No se modifica información remota. 

# **Información consultable offline** 

Según el alcance definido: 

- Préstamos previamente sincronizados. 

- Historial previamente sincronizado. 

- Contactos previamente sincronizados. 

# **Información que NO puede modificarse offline** 

No se permiten operaciones críticas como: 

- Crear préstamo. 

- Aceptar préstamo. 

- Rechazar préstamo. 

- Cancelar préstamo. 

- Reportar pago. 

- Confirmar recepción. 

- Modificar información que requiera sincronización. 

# **Flujo principal** 

1. El usuario abre PrestApp sin conexión. 

2. PrestApp detecta el estado offline. 

3. El sistema activa el modo de consulta offline. 

4. El usuario accede a la información disponible. 

5. PrestApp recupera los datos almacenados localmente. 

6. Se muestran los datos previamente sincronizados. 

7. El sistema identifica la información como no actualizada en tiempo real. 

# **Flujos alternativos** 

# **FA-01 — Información no disponible localmente** 

1. El usuario solicita información que nunca fue sincronizada. 

2. PrestApp no puede obtenerla desde Firestore. 

3. Se informa que la información no está disponible sin conexión. 

# **FA-02 — Usuario intenta una operación crítica** 

1. El usuario intenta realizar una operación que requiere conexión. 

2. PrestApp bloquea la operación. 

3. Se informa que necesita conexión para realizarla. 

# **Excepción** 

# **FE-01 — Datos locales no disponibles** 

Si el almacenamiento local no puede accederse correctamente, PrestApp informa que la información offline no está disponible. 

# **Reglas de negocio** 

- RN-032 — Operaciones críticas requieren conexión. 

- RN-033 — Consulta offline. 

- RN-034 — Estado offline visible. 

- RN-035 — Consistencia de datos. 

# **Requisitos funcionales** 

- **RF-043** — Permitir consulta offline. 

- **RF-044** — Indicar estado offline. 

- **RF-045** — Bloquear operaciones críticas offline. 

# **CU-19 — Recibir notificaciones** 

# **Objetivo** 

Permitir que el usuario reciba notificaciones relacionadas con eventos relevantes de PrestApp. 

# **Actor principal** 

# **Usuario registrado** 

# **Actor secundario** 

# **Firebase Cloud Messaging** 

# **Precondiciones** 

1. El usuario debe tener una cuenta registrada. 

2. El dispositivo debe estar configurado para recibir las notificaciones correspondientes. 

3. PrestApp debe poder utilizar Firebase Cloud Messaging. 

# **Postcondiciones** 

- El usuario recibe una notificación cuando ocurre un evento que requiere informarle. 

# **Eventos que generan notificación** 

Entre los principales: 

Solicitud de contacto 

↓ 

Solicitud aceptada/rechazada 

Nuevo préstamo 

↓ 

Aceptación/rechazo 

# Cancelación 

# Reporte de pago 

↓ 

Confirmación de recepción 

# **Flujo principal** 

1. Ocurre un evento relevante en PrestApp. 

2. El sistema registra el cambio correspondiente. 

3. PrestApp solicita el envío de una notificación. 

4. Firebase Cloud Messaging procesa el mensaje. 

5. El dispositivo recibe la notificación. 

6. El usuario visualiza la notificación. 

# **Flujos alternativos** 

# **FA-01 — Usuario no está utilizando la aplicación** 

La notificación puede recibirse mediante el mecanismo de notificaciones del dispositivo. 

# **FA-02 — Notificación no disponible** 

Si el servicio de notificaciones no puede entregar el mensaje, el cambio de estado del préstamo **no debe revertirse** . 

Esto es importante: la notificación informa sobre el cambio, pero **no constituye la fuente de verdad** . 

# **Excepción** 

# **FE-01 — Falla de FCM** 

El evento permanece registrado en Firestore aunque la notificación no pueda entregarse. 

# **Reglas de negocio** 

- RN-030 — Firestore como fuente de verdad. 

- RN-036 — Notificaciones de eventos relevantes. 

# **Requisitos funcionales** 

- Los requisitos funcionales relacionados con notificaciones definidos en el ERS. 

- Particularmente, las notificaciones asociadas a los cambios de estado y operaciones relevantes. 

# **RNF relevantes** 

- RNF-001 — Seguridad. 

- RNF-009 — Rendimiento. 

- RNF-010 — Disponibilidad. 

# **CU Caso de uso RF principales** 

CU-01 Registrarse RF-001 CU-02 Iniciar sesión RF-002, RF-003 CU-03 Cerrar sesión RF-004 CU-04 Gestionar perfil RF-006, RF-007 CU-05 Recuperar contraseña RF-005 CU-06 Cambiar contraseña RF-007 CU-07 Buscar usuario RF-008 CU-08 Gestionar contactos RF-009–RF-014 

# **CU Caso de uso RF principales** 

CU-09 Crear préstamo RF-016–RF-018 CU-10 Consultar préstamos RF-015, RF-019, RF-032, RF-033 CU-11 Aceptar préstamo RF-020, RF-023, RF-024 CU-12 Rechazar préstamo RF-021, RF-023, RF-024 CU-13 Cancelar préstamo RF-022 CU-14 Reportar pago RF-025–RF-027 CU-15 Confirmar recepción RF-028–RF-030 CU-16 Consultar historial RF-031 CU-17 Sincronizar información RF-035–RF-042 CU-18 Consultar información offline RF-043–RF-045 CU-19 Recibir notificaciones Notificaciones de eventos 

