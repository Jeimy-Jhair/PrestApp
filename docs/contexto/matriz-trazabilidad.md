# Matriz de trazabilidad

Relaciona cada requisito funcional (RF) de la ERS con su caso de uso (CU), las reglas de negocio aplicables (RN) y la pantalla (UI) donde se usa.

## Criterios de esta matriz

- **La ERS es la fuente canónica para RF y RN** (docs/fuentes/ers.md#3.2, #3.4).
- **La numeración de CU es la del documento detallado** (docs/fuentes/casos-de-uso.md), que consolida 19 casos. La lista de la ERS#4.1.2 tiene 21 CU y difiere en algunos IDs; se conserva como referencia.
- La ERS trae una matriz de trazabilidad heredada de **Sokoban** ("Iniciar juego", RD-12, etc.). Esta matriz la reemplaza.
- Los casos de uso citan RN con una numeración distinta a la ERS. Aquí se usan los RN de la ERS.

## Matriz

| RF | Nombre | CU | RN / RNF relacionados | UI |
|---|---|---|---|---|
| RF-001 | Registrar usuario | CU-01 | RN-001, RN-002, RN-003, RN-004 | UI-01 |
| RF-002 | Iniciar sesión | CU-02 | RN-001 | UI-01 |
| RF-003 | Mantener sesión | CU-02 | RN-001 | UI-01 |
| RF-004 | Cerrar sesión | CU-03 | RN-001 | UI-09 |
| RF-005 | Recuperar contraseña | CU-05 | RN-004 | UI-01 |
| RF-006 | Consultar perfil | CU-04 | RN-002, RN-003, RN-028 | UI-09 |
| RF-007 | Actualizar perfil | CU-04, CU-06 | RN-003, RNF-003 | UI-09 |
| RF-008 | Identificar y buscar usuario | CU-07 | RN-006, RN-028, RN-029 | UI-08 |
| RF-009 | Enviar solicitud de contacto | CU-08 | RN-005, RN-007 | UI-08 |
| RF-010 | Consultar solicitudes | CU-08 | RN-007 | UI-08 |
| RF-011 | Aceptar solicitud de contacto | CU-08 | RN-007 | UI-08 |
| RF-012 | Rechazar solicitud de contacto | CU-08 | RN-007 | UI-08 |
| RF-013 | Consultar contactos | CU-08 | RN-007, RN-029 | UI-08 |
| RF-014 | Eliminar contacto | CU-08 | RN-008 | UI-08 |
| RF-015 | Controlar acceso a préstamos | CU-10 | RN-030, RNF-002 | UI-04, UI-05 |
| RF-016 | Crear préstamo | CU-09 | RN-008, RN-009, RN-010, RN-011, RN-024 | UI-03 |
| RF-017 | Validar monto | CU-09 | RN-010, RN-012 | UI-03 |
| RF-018 | Inmutabilidad del préstamo | CU-09 | RN-024 | UI-03 |
| RF-019 | Consultar detalle de préstamo | CU-10 | RN-030 | UI-04, UI-05, UI-06 |
| RF-020 | Aceptar préstamo | CU-11 | RN-016, RN-020 | UI-05, UI-06 |
| RF-021 | Rechazar préstamo | CU-12 | RN-017, RN-020 | UI-05, UI-06 |
| RF-022 | Cancelar préstamo | CU-13 | RN-018, RN-020 | UI-04 |
| RF-023 | Registrar aceptación o rechazo | CU-11, CU-12 | RN-026 | UI-05 |
| RF-024 | Notificar cambios del préstamo | CU-19 | RN-030 | Notificación |
| RF-025 | Reportar pago | CU-14 | RN-019, RN-020, RN-022 | UI-05 |
| RF-026 | Registrar fecha del reporte de pago | CU-14 | RN-026 | UI-05 |
| RF-027 | Notificar pago reportado | CU-19 | RN-022 | Notificación |
| RF-028 | Confirmar recepción del pago | CU-15 | RN-021, RN-023 | UI-06 |
| RF-029 | Registrar fecha de confirmación | CU-15 | RN-026 | UI-06 |
| RF-030 | Finalizar préstamo como pagado | CU-15 | RN-021, RN-027 | UI-06, UI-07 |
| RF-031 | Mantener historial permanente | CU-16 | RN-025 | UI-07 |
| RF-032 | Consultar préstamos que hice | CU-10 | RN-030 | UI-04 |
| RF-033 | Consultar préstamos que debo | CU-10 | RN-030 | UI-05 |
| RF-034 | Consultar historial | CU-16 | RN-025, RN-033 | UI-07 |
| RF-035 | Sincronizar información de préstamos | CU-17 | RN-030, RN-031 | Global |
| RF-036 | Sincronizar cambios de estado | CU-17 | RN-031 | Global |
| RF-037 | Actualizar información visible | CU-17 | RN-030 | Global |
| RF-038 | Mantener integridad durante la sincronización | CU-17 | RN-020, RN-027 | Global |
| RF-039 | Evitar procesamiento duplicado | CU-17 | RN-020 | Global |
| RF-040 | Validar operaciones contra el estado actual | CU-17 | RN-020 | Global |
| RF-041 | Sincronizar información de contactos | CU-17 | RN-007 | Global |
| RF-042 | Independencia entre notificaciones y estado | CU-19 | RN-030 | Notificación |
| RF-043 | Consultar información previamente sincronizada | CU-18 | RN-033 | Global |
| RF-044 | Indicar modo de consulta offline | CU-18 | RN-033 | Global |
| RF-045 | Bloquear operaciones de modificación sin conexión | CU-18 | RN-032 | Global |

## Casos de uso

| CU | Nombre | RF relacionados |
|---|---|---|
| CU-01 | Registrarse | RF-001 |
| CU-02 | Iniciar sesión | RF-002, RF-003 |
| CU-03 | Cerrar sesión | RF-004 |
| CU-04 | Gestionar perfil | RF-006, RF-007 |
| CU-05 | Recuperar contraseña | RF-005 |
| CU-06 | Cambiar contraseña | RF-007 |
| CU-07 | Buscar usuario | RF-008 |
| CU-08 | Gestionar contactos | RF-009 a RF-014 |
| CU-09 | Crear préstamo | RF-016 a RF-018 |
| CU-10 | Consultar préstamos | RF-015, RF-019, RF-032, RF-033 |
| CU-11 | Aceptar préstamo | RF-020, RF-023, RF-024 |
| CU-12 | Rechazar préstamo | RF-021, RF-023, RF-024 |
| CU-13 | Cancelar préstamo | RF-022 |
| CU-14 | Reportar pago | RF-025 a RF-027 |
| CU-15 | Confirmar recepción del pago | RF-028 a RF-030 |
| CU-16 | Consultar historial | RF-031, RF-034 |
| CU-17 | Sincronizar información | RF-035 a RF-041 |
| CU-18 | Consultar información offline | RF-043 a RF-045 |
| CU-19 | Recibir notificaciones | RF-024, RF-027, RF-042 |

## Brechas e inconsistencias detectadas

| # | Hallazgo | Tratamiento |
|---|---|---|
| 1 | **RF-011 (Aceptar solicitud de contacto)** no está definido en el cuerpo de la ERS: pasa de RF-010 a RF-012. El caso de uso CU-08 sí lo menciona. | Se registra como RF-011 `[POR CONFIRMAR]`; se toma del CU-08. |
| 2 | La matriz de trazabilidad de la ERS corresponde a **Sokoban** (RF-01 "Iniciar juego", RD-12, CU-01 "Iniciar juego"). | Reemplazada por esta matriz. |
| 3 | Los CU citan una numeración de RN distinta a la de la ERS (por ejemplo, RN-013 "fecha de creación" vs. RN-013 "Sin intereses"). | La ERS es canónica; no se editan los documentos fuente. |
| 4 | La lista de CU de la ERS#4.1.2 (21) no coincide con el documento detallado (19 CU). | Se adopta la numeración del documento detallado. |
| 5 | La ERS#2.5 dice "dominio Sokoban" antes de las reglas RD-01 a RD-07 de préstamos. | Texto heredado; las reglas se interpretan para PrestApp `[POR CONFIRMAR]`. |
| 6 | El ERS deja RNF sin criterios de accesibilidad y sin herramientas de pruebas u observabilidad. | Marcados `[POR DEFINIR]` / `[POR CONFIRMAR]`. |
