# Sistema de Control de Acceso a Laboratorio

## Descripcion
Aplicacion Java con arquitectura por capas para gestionar usuarios y accesos a laboratorio. Persistencia en archivos .txt, validaciones business, menu consola.

## Como ejecutarlo
1. NetBeans: Abrir proyecto, Run (F6) o ant run.
2. CLI: `ant clean jar` luego `java -jar ${jarname}.jar` (actualizar build.xml para main-class si needed).

## Estructura
```
src/
├── Entidades/ Usuario.java, Acceso.java
├── AccesoDatos/ DAOs *.txt en data/
├── LogicaNegocio/ Services (validaciones)
└── Presentacion/ Main.java (menu)
```
Docs: README, CHANGELOG, IA_USO, TODO.

## Tecnologias
- Java 8+ (java.time)
- NIO Files
- NetBeans/Ant

![Capas](capas.png) <!-- Crear manual --> 

