# Seguridad

## Cómo reportar un problema

No abras un issue público con el detalle de la vulnerabilidad. Escribe al correo de contacto del proyecto: `[CORREO]`.

Incluye:

- Qué componente está afectado.
- Cómo reproducirlo.
- Impacto esperado.
- Versión o commit donde lo encontraste.

## Versiones soportadas

| Versión | Soportada |
|---|---|
| `[POR DEFINIR]` | Sí |

## Prácticas del proyecto

- Las claves y contraseñas van en `.env`, nunca en el código ni en el repositorio.
- `.env` está en `.gitignore`.
- Si una clave se subió por error, se rota de inmediato y se revisa el historial.
- Revisa `docs/reglas/uso-de-ia.md` antes de aceptar código generado.
