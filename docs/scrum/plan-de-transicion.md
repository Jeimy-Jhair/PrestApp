# **PLAN DE TRANSICIÓN E IMPLEMENTACIÓN CON SCRUM** 

### **Proyecto PrestApp** 

Versión 1.0 | Fecha de elaboración: 13 de diciembre de 2026 | Calendario propuesto: 4 de enero – 26 de marzo de 2027 

## **1. Propósito y enfoque** 

Este documento establece cómo pasar del enfoque de análisis secuencial utilizado hasta ahora a una forma de trabajo ágil basada en Scrum. La transición no elimina el trabajo realizado: el ERS, el UML y las decisiones de dominio aprobadas se conservan como línea base y se refinan cuando el desarrollo y la retroalimentación lo requieran. 

Se propone Scrum ligero: mantener los eventos, responsabilidades y artefactos esenciales, evitando reuniones o documentación que no aporten valor. El objetivo es entregar incrementos funcionales y probados de PrestApp al final de cada sprint. 

## **2. Supuestos de planificación** 

- Inicio del calendario: lunes 4 de enero de 2027. 

- Duración de cada sprint: 2 semanas (10 días laborables). 

- Cantidad: 6 sprints; duración total: 12 semanas (60 días laborables). 

- Jornada de planificación: 5 días por semana. No se programan actividades regulares los sábados ni domingos. 

- La duración diaria de trabajo se ajusta a la disponibilidad real del equipo; las reuniones Scrum se mantienen breves. 

- El plan supone un equipo pequeño. Si una sola persona asume varios roles, debe separar las responsabilidades aunque las desempeñe la misma persona. 

- Las fechas son una propuesta inicial y deben ajustarse si cambian la disponibilidad, el alcance o las dependencias. 

## **3. Calendario general** 

|**Iteración**|**Inicio**|**Fin**|**Objetivo**|**Resultado esperado**|
|---|---|---|---|---|
|**Sprint 1**|04/01/2027|15/01/2027|Fundación técnica y<br>primer flujo vertical|Proyecto ejecutable,<br>estructura base,<br>repositorio, configuración<br>y primer flujo mínimo<br>probado.|
|||||Flujos de registro/inicio|
|**Sprint 2**|18/01/2027|29/01/2027|Identidad y acceso|de sesión y gestión básica<br>de cuenta, según alcance<br>priorizado.|
|||||Gestión de contactos y|
|**Sprint 3**|01/02/2027|12/02/2027|Contactos y solicitudes|solicitudes de contacto,<br>conforme al modelo de<br>dominio aprobado.|
|**Sprint 4**|15/02/2027|26/02/2027|Núcleo de préstamos y<br>dinero|Flujo principal<br>relacionado con<br>préstamos, montos y<br>estados, con reglas de<br>negocio verificadas.<br>i|
|||||Notificaciones<br>l|
|**Sprint 5**|01/03/2027|12/03/2027|Notificaciones y<br>seguimiento|persistidas y flujo de<br>seguimiento integrado<br>con las funcionalidades<br>anteriores.|
|**Sprint 6**|15/03/2027|26/03/2027|Integración,calidady|Corrección de defectos,|



PrestApp | Plan de transición a Scrum 

||pruebas integrales,|
|---|---|
|entrega MVP|documentación mínima y<br>versión MVP<br>demostrable.|



## **4. Etapa de transición previa** 

No se agrega un Sprint 0 independiente para no extender innecesariamente el calendario. Las actividades de preparación se realizan en los primeros días del Sprint 1 y no deben impedir que se entregue un incremento. 

|**Fecha**|**Actividad**|
|---|---|
|**04/01/2027**|Reunión de inicio; confirmar visión, alcance MVP,<br>interesados y responsabilidades Scrum.<br>i|
|**05/01/2027**|Revisar ERS y UML existentes; identificar requisitos<br>vigentes, dudas y decisiones pendientes.|
|**06/01/2027**|Crear Product Backlog inicial; convertir requisitos en<br>épicas e historias de usuario.<br>i|
|**07/01/2027**|Priorizar historias por valor, riesgo y dependencias; definir<br>criterios de aceptación.<br>i|
|**08/01/2027**|Acordar Definition of Done, tablero, repositorio, estrategia<br>de ramasyherramientas de seguimiento.|



## **5. Organización Scrum** 

|**Responsabilidad**|**Funciones**|
|---|---|
|**Product Owner**|Ordena y prioriza el Product Backlog, comunica el valor|
||esperado y acepta o rechaza resultados según criterios|
||acordados.|
|**Scrum Master**|Facilita Scrum, ayuda a eliminar impedimentos y protege|
||al equipo de interrupciones. No actúa como jefe de tareas.|
|**Developers**|Diseñan, implementan, prueban e integran el incremento.|
||Se autoorganizanpara cumplir el Sprint Goal.|



En un proyecto individual, una misma persona puede cubrir varios roles, pero debe mantener separadas las perspectivas: priorizar valor, facilitar el proceso y ejecutar el trabajo. 

## **6. Eventos Scrum y duración** 

|**Evento**|**Cuándo**|**Duracióny propósito**|
|---|---|---|
|**Sprint Planning**|Inicio de cada sprint|2 horas máximo. Definir Sprint Goal,<br>seleccionar historias y acordar el plan<br>de trabajo.|
|**Daily Scrum**<br>**i**|Cada día laborable|15 minutos. Inspeccionar avance<br>hacia el Sprint Goal y adaptar el plan<br>de las próximas 24 horas.|
|**Backlog Refinement**|Mitad de cada sprint|45–60 minutos. Aclarar, dividir,<br>estimar y preparar historias futuras.<br>Es una actividad continua, no un<br>evento formal obligatorio.|
|**Sprint Review**|Último día del sprint|60–90 minutos. Demostrar el<br>incremento, recoger comentarios y<br>adaptar el Product Backlog.<br>i|
|**Sprint Retrospective**|Después de la Review|45–60 minutos. Identificar una o dos<br>mejoras concretas para el siguiente<br>sprint.|



PrestApp | Plan de transición a Scrum 

## **7. Actividades diarias de cada sprint** 

La siguiente cadencia se repite en los seis sprints. Los días de Review y Retrospective corresponden al último día laborable de cada iteración. La Daily Scrum se realiza también esos días, antes de los eventos de cierre. 

|**Día del sprint**|**Actividades**|
|---|---|
|**Día 1 – lunes**|Sprint Planning; confirmar Sprint Goal; seleccionar<br>historias; revisar criterios de aceptación; descomponer<br>trabajo técnico.|
|**Día 2 – martes**|Desarrollo de historias prioritarias; pruebas unitarias;<br>actualizar tablero; registrar impedimentos.|
|**Día 3 – miércoles**|Continuar desarrollo; integrar cambios; revisar diseño y<br>modelo solo si una historia lo requiere.|
|**Día 4 – jueves**|Desarrollo y pruebas; validar criterios de aceptación;<br>revisión de código o auto-revisión técnica.<br>i|
|**Día 5 – viernes**|Integración; pruebas; refinamiento del Product Backlog;<br>revisar riesgos y ajustar el plan.|
|**Día 6 – lunes**|Daily; continuar historias; resolver dependencias;<br>comprobar que el incremento siga integrable.|
|**Día 7 – martes**|Desarrollo; pruebas de componentes; actualización de<br>documentación técnica necesaria.|
|**Día 8 – miércoles**|Completar funcionalidades; pruebas de aceptación;<br>preparar demostración; refinamiento breve.|
|**Día 9 – jueves**|Congelar alcance nuevo; corregir defectos; ejecutar<br>pruebas de regresión; preparar versión demostrable.|
|**Día 10 – viernes**|Daily; Sprint Review; demostración; recoger feedback;<br>Sprint Retrospective;definir acciones de mejora.|



## **8. Fechas exactas de los eventos por sprint** 

|**Sprint**|**Planning**|**Refinement**|**Review**|**Retrospective**|
|---|---|---|---|---|
|**Sprint 1**|04/01/2027|08/01/2027|15/01/2027|15/01/2027|
|**Sprint 2**|18/01/2027|22/01/2027|29/01/2027|29/01/2027|
|**Sprint 3**|01/02/2027|05/02/2027|12/02/2027|12/02/2027|
|**Sprint 4**|15/02/2027|19/02/2027|26/02/2027|26/02/2027|
|**Sprint 5**|01/03/2027|05/03/2027|12/03/2027|12/03/2027|
|**Sprint 6**|15/03/2027|19/03/2027|26/03/2027|26/03/2027|



## **9. Documentos y artefactos necesarios** 

Documentos existentes que se conservan: 

- ERS_PresApp.docx 

- UML.md 

- Modelo de dominio UML 

- Registro de decisiones de diseño 

Documentos nuevos que se deben crear: 

- Visión del producto 

- Product Backlog 

- Historias de usuario 

- Criterios de aceptación 

- Definition of Done 

- Sprint Backlog 

- Plan de pruebas 

PrestApp | Plan de transición a Scrum 

- Registro de impedimentos 

- Registro de riesgos 

- Sprint Review 

- Sprint Retrospective 

- Registro de cambios del modelo 

- Notas de versión 

- Manual técnico 

- Manual de usuario 

Los nombres anteriores son los nombres propuestos de los documentos; no se exige crear un archivo separado para cada elemento si pueden mantenerse de forma ordenada dentro de un único espacio de trabajo. 

## **10. Cómo construir el Product Backlog** 

1. Agrupar requisitos del ERS por capacidades del producto y convertirlos en épicas. 

2. Dividir cada épica en historias pequeñas que puedan completarse y probarse dentro de un sprint. 

3. Redactar historias con el formato: Como [tipo de usuario], quiero [capacidad], para [beneficio]. 

4. Añadir criterios de aceptación verificables y reglas de negocio relevantes. 

5. Priorizar por valor para el usuario, riesgo, dependencias y esfuerzo. 

6. No comprometer todas las historias de antemano: seleccionar en Planning según capacidad y Sprint Goal. 

7. Revisar el backlog en cada sprint; el alcance puede cambiar, pero el objetivo del sprint debe mantenerse estable. 

## **11. Definition of Ready y Definition of Done**

Las definiciones de listo y terminado son las de `docs/reglas/estandar-issues.md` §5 y §6.

## **12. Reglas de trabajo y control** 

- El Product Backlog es la única lista priorizada de trabajo pendiente del producto. 

- El Sprint Backlog contiene el Sprint Goal, las historias seleccionadas y el plan del equipo. 

- El tablero es el definido en `docs/reglas/estandar-issues.md` §4 (Backlog, Por hacer, En progreso, En revisión, En QA, Hecho).

- Limitar el trabajo en curso: evitar iniciar muchas historias simultáneamente.

- Límite WIP: máximo 1 historia en *En progreso* y 2 en *En revisión*.

- No considerar terminada una historia solo porque el código compila; debe cumplir la Definition of Done. 

- Los cambios al ERS o UML se registran cuando afecten requisitos, entidades, relaciones o reglas de negocio; no se actualiza el modelo por cambios cosméticos. 

PrestApp | Plan de transición a Scrum 

- Los defectos encontrados se registran y priorizan en el Product Backlog, salvo que impidan completar el objetivo del sprint. 

- Al cerrar cada sprint, conservar un incremento integrado y potencialmente entregable. 

## **13. Métricas recomendadas** 

Usar pocas métricas para aprender y mejorar, no para evaluar individualmente a las personas: 

- Objetivo del sprint cumplido: sí/no y explicación. 

- Historias terminadas frente a comprometidas. 

- Defectos abiertos, cerrados y reabiertos. 

- Tiempo de ciclo de las historias. 

- Resultado de pruebas y estabilidad del incremento. 

- Acciones de retrospectiva completadas. 

No usar velocidad como cuota ni comparar productividad entre personas. Tras varios sprints, puede servir únicamente para que el propio equipo mejore sus previsiones. 

## **14. Riesgos de la transición y mitigaciones** 

|**Riesgo**|**Mitigación**<br>i|
|---|---|
|**Backlog demasiado grande o ambiguo**|Empezar con el alcance MVP; refinar solo lo próximo a<br>desarrollarse.<br>i|
|**Volver a intentar diseñar todo antes de programar**|Mantener una arquitectura suficiente y evolucionar el UML<br>con evidencia.|
|**Sprints sin incremento funcional**|Elegir historias pequeñas de extremo a extremo y exigir<br>pruebas en la Definition of Done.|
|**Cambios constantes de prioridad**|El Product Owner ordena el backlog; proteger el Sprint<br>Goal durante la iteración.|
|**Scrum convertido en reuniones sin valor**|Respetar timeboxes y cancelar actividades que no ayuden<br>a inspeccionar o adaptar.|
|**Documentación desactualizada**|Actualizar solo los documentos afectados como parte de<br>la Definition of Done.|



## **15. Criterios de éxito al finalizar los seis sprints** 

- Existe una versión MVP ejecutable de PrestApp. 

- Los flujos incluidos en el alcance MVP cumplen sus criterios de aceptación. 

- Las funcionalidades están integradas y cuentan con pruebas pertinentes. 

- El ERS y el UML reflejan las decisiones relevantes tomadas durante el desarrollo. 

- Existe un Product Backlog priorizado para la siguiente etapa. 

- El equipo ha realizado seis Reviews y seis Retrospectives y ha aplicado mejoras al proceso. 

## **16. Recomendación final** 

Adoptar Scrum de forma gradual y pragmática. No desechar el análisis realizado ni intentar completar toda la documentación antes de programar. El ERS y el UML pasan a ser referencias vivas; el Product Backlog organiza el trabajo; cada sprint debe producir software integrado, probado y demostrable. Al terminar el Sprint 6, revisar el alcance real del MVP y decidir la siguiente etapa con base en resultados, no en supuestos. 

Nota: las funcionalidades asignadas a cada sprint son una secuencia inicial sugerida, no un compromiso inamovible. La priorización definitiva debe realizarse al construir el Product Backlog. 

PrestApp | Plan de transición a Scrum 

