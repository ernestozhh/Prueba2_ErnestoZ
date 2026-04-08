# Uso de IA en el desarrollo

## Prompt inicial:
- Usuario proporcionó enun ciado completo del examen.
- IA generó plan detallado por capas (aprobado).

## Prompts utilizados y contribuciones:
1. **Plan general**: IA creó estructura paso a paso respetando arquitectura capas, persistencia .txt, validaciones.
   - Ajustes manuales: Ninguno aún.
   - Justificación: Acelera diseño arquitectónico manteniendo control humano en implementación.

Actualizaciones por paso:

**v1.0 Entidades** (completado por IA):
- Prompt implícito en plan: Generar clases Usuario y Acceso con enum Rol, LocalDateTime, fromString/toString para CSV persistencia.
- Ajustes manuales: Ninguno.
- Justificación: Estandariza entidades con serialización simple para .txt, prepara para DAOs.

**v1.1 AccesoDatos** (completado por IA):
- Prompt: Generar DAOs para Usuario y Acceso con CRUD, getUltimoAcceso, persistencia CSV en data/*.txt usando NIO.
- Ajustes manuales: Ninguno.
- Justificación: Manejo robusto de archivos con creación de dirs, filtros para updates únicos.

**v1.2 LogicaNegocio** (completado por IA):
- Prompt: Services Usuario/Acceso con validaciones ID unique, estado accesos (no double/sin prev), tiempo total.
- Ajustes manuales: Ninguno.
- Justificación: Capa business estricta, sin acceso directo DAO desde UI.

**v1.3 Presentacion** (completado por IA):
- Prompt: Menú consola Main.java usando solo services.
- Ajustes manuales: Ninguno.
- Justificación: UI simple, respeta capas.

**v1.4 fix input** (IA): Robustez Main.java (leerOpcion, loops, try-catch parse/rol, empty checks).
- Ajustes: Ninguno.
- Justificación: Previene crashes, UX mejor.

**Documentación**: Completa + capas.txt ASCII.

