# Biblioteca API

API REST para la gestión de una biblioteca, desarrollada con Java y Spring Boot.

El sistema permite administrar libros, usuarios y préstamos, utilizando autenticación mediante JWT y control de acceso basado en roles.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.0.7
- Spring Data JPA
- Spring Security
- JWT
- MySQL
- Maven
- Swagger / OpenAPI
- Spring Boot Actuator
- Git y GitHub

## Funcionalidades

### Autenticación

El sistema utiliza JWT para autenticar a los usuarios.

Se manejan dos roles:

- ADMIN
- USUARIO

### Gestión de libros

El administrador puede:

- Registrar libros.
- Consultar libros.
- Actualizar libros.
- Eliminar libros.

Los usuarios autenticados pueden consultar los libros disponibles.

### Gestión de préstamos

Los usuarios pueden:

- Registrar préstamos.
- Consultar préstamos.
- Consultar un préstamo por ID.
- Devolver libros.

Al realizar un préstamo, la cantidad de ejemplares disponibles disminuye.

Al devolver un libro, la cantidad disponible aumenta nuevamente.

## Estructura del proyecto

```text
src/main/java/com/biblioteca/api
│
├── config
│   ├── DataInitializer.java
│   └── OpenApiConfig.java
│
├── controller
│   ├── AuthController.java
│   ├── LibroController.java
│   ├── PrestamoController.java
│   └── UsuarioController.java
│
├── dto
│   ├── LibroRequest.java
│   ├── LoginRequest.java
│   ├── LoginResponse.java
│   ├── PrestamoRequest.java
│   └── UsuarioRequest.java
│
├── entity
│   ├── Libro.java
│   ├── Prestamo.java
│   ├── Rol.java
│   └── Usuario.java
│
├── exception
│   └── GlobalExceptionHandler.java
│
├── repository
│   ├── LibroRepository.java
│   ├── PrestamoRepository.java
│   ├── RolRepository.java
│   └── UsuarioRepository.java
│
├── security
│   ├── CustomUserDetailsService.java
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── SecurityConfig.java
│
└── service
    ├── LibroService.java
    ├── PrestamoService.java
    └── UsuarioService.java
    