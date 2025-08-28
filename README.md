CleanApp

Descripción
Es una aplicación guiada desarrollada en Java EE con Spring Boot que sirve como base para construir proyectos con la arquitectira CleanArquitecture.
El proyecto se inicio mediante **SPRING INITIALIZR**, está estructurado siguiendo **Spring Boot** e integra dependencias mediante **Maven**

Su objetivo es proporcionar la arquitectura inicial que pueda extenderse para distintos propósitos, como: Aplicaciones de Web, Servicios API RESTful, Backend para aplicaciones móviles o web.

## Tecnologías utilizadas
- Java 21
- Spring Boot (Framework principal)
- Maven (Gestor de dependencias y construcción)
- JPA
- Thymeleaf
- Spring Validation
- Spring Web
- Devtools
- MySql Conncetor J
- Spring Test
- IntelliJ IDEA (IDE)

## Estructura del proyecto
- `pom.xml` → Archivo de configuración de Maven y dependencias.
- `src/main/java` → Código fuente principal (controladores, servicios, modelos).
- `src/main/resources` → Archivos de configuración y recursos (application.yml, plantillas).
- `src/test/java` → Pruebas unitarias.
- `HELP.md` → Documentación inicial generada por Spring Initializr.

### Pasos para ejecutar
1. Clonar el repositorio:
3. Compilar el proyecto:
4. Ejecutar la aplicación:
5. La aplicación se levantará en: http://localhost:8080

## 📖 Próximos pasos / Extensiones
- Conectar con una base de datos relacional (MySQL, PostgreSQL, etc.) en aplication.yml.
- Agregar capa de seguridad con **Spring Security**.
