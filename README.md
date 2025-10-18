# Biblioteca API

## Descripción
`biblioteca-api` es un proyecto desarrollado en **Spring Boot** que simula la gestión de una biblioteca. Permite manejar libros, usuarios y autenticación mediante **JWT**. La API está documentada con **Swagger / OpenAPI** para probar los endpoints directamente desde el navegador.

---

## Tecnologías
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA
- Spring Security con JWT
- MySQL como base de datos
- Hibernate Validator
- Springdoc OpenAPI (Swagger UI)
- Maven como gestor de dependencias

---

## Requisitos
- Java 17
- Maven 3.8+
- MySQL 8+
- Git

---

## Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/tu_usuario/biblioteca-api.git
cd biblioteca-api
Configurar la base de datos en application.properties:

properties
Copiar código
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca
spring.datasource.username=root
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=update
Construir el proyecto con Maven:

bash
Copiar código
mvn clean install
Ejecutar la aplicación:

bash
Copiar código
mvn spring-boot:run
La aplicación estará disponible en http://localhost:8080.

Documentación de API
Swagger UI está disponible en:

bash
Copiar código
http://localhost:8080/swagger-ui.html
Aquí puedes probar todos los endpoints, incluyendo autenticación con JWT.

Endpoints principales
Autenticación: /auth/login

Libros: /libros

Usuarios: /usuarios

⚠️ Nota: Algunos endpoints requieren un token JWT válido en la cabecera Authorization: Bearer <token>.

Estructura del proyecto
bash
Copiar código
src/main/java/com/biblioteca/biblioteca_api
├── seguridad          # JWT, SecurityConfig, filtros
├── controllers        # Controladores REST
├── services           # Lógica de negocio
├── repositories       # Repositorios JPA
├── models             # Entidades y DTOs
└── BibliotecaApiApplication.java
Autor
Pablo Andres Correa Rojas

