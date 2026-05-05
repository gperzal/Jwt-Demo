# JWT Demo - Spring Boot

Proyecto educativo desarrollado con **Spring Boot**, **Spring Security**, **JWT**, **PostgreSQL**, **JPA/Hibernate**, **Lombok** y **DTOs con records**.

El objetivo principal de este proyecto es demostrar cómo implementar autenticación con JWT en una API REST, aplicando una estructura limpia por paquetes y una relación básica entre entidades.

---

## 🎯 Objetivo del proyecto

Este proyecto permite practicar:

- Creación de usuarios.
- Autenticación con email y contraseña.
- Generación de token JWT.
- Protección de endpoints con Spring Security.
- Uso de roles mediante `enum`.
- Relación entre entidades usando JPA.
- Uso de DTOs con `record`.
- Uso de Lombok para reducir código repetitivo.
- Separación por capas: `controller`, `service`, `repository`, `dto`, `mapper`, `model` y `security`.

---

## 🧱 Tecnologías utilizadas

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- Spring Security
- PostgreSQL
- Hibernate
- Lombok
- JSON Web Token
- Maven
- Bruno / Postman / Insomnia para pruebas

---

## 📁 Estructura del proyecto

```txt
src/main/java/com/jwtdemo
│
├── JwtdemoApplication.java
│
├── auth
│   ├── controller
│   │   └── AuthController.java
│   ├── dto
│   │   ├── AuthRequestDto.java
│   │   ├── AuthResponseDto.java
│   │   └── RegisterRequestDto.java
│   └── service
│       └── AuthService.java
│
├── user
│   ├── controller
│   │   └── UserController.java
│   ├── dto
│   │   └── UserResponseDto.java
│   ├── mapper
│   │   └── UserMapper.java
│   ├── model
│   │   ├── Role.java
│   │   └── UserEntity.java
│   ├── repository
│   │   └── UserRepository.java
│   └── service
│       └── UserService.java
│
├── task
│   ├── controller
│   │   └── TaskController.java
│   ├── dto
│   │   ├── TaskRequestDto.java
│   │   └── TaskResponseDto.java
│   ├── mapper
│   │   └── TaskMapper.java
│   ├── model
│   │   └── TaskEntity.java
│   ├── repository
│   │   └── TaskRepository.java
│   └── service
│       └── TaskService.java
│
└── security
    ├── config
    │   └── SecurityConfig.java
    ├── filter
    │   └── JwtAuthenticationFilter.java
    └── service
        ├── CustomUserDetailsService.java
        └── JwtService.java
```

---

## 🧠 Conceptos principales

### Entity

Representa una tabla en la base de datos.

```java
@Entity
@Table(name = "users")
public class UserEntity {
    // atributos
}
```

### DTO

Un DTO representa los datos que entran o salen de la API.  
En este proyecto se usan `record` para los DTOs.

```java
public record UserResponseDto(
        Long id,
        String fullName,
        String email,
        Role role
) {
}
```

### Repository

Permite comunicarse con la base de datos usando Spring Data JPA.

```java
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
}
```

### Service

Contiene la lógica de negocio.

### Controller

Expone los endpoints REST de la API.

### Mapper

Convierte entidades en DTOs.

```java
public static UserResponseDto toResponseDto(UserEntity user) {
    return new UserResponseDto(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole()
    );
}
```

### Security

Contiene la configuración de seguridad, filtros JWT y servicios necesarios para autenticar usuarios.

---

## 🔐 Funcionamiento general del JWT

El flujo de autenticación es el siguiente:

```txt
1. El usuario se registra.
2. La contraseña se guarda encriptada con BCrypt.
3. El usuario inicia sesión.
4. El servidor valida las credenciales.
5. El servidor genera un token JWT.
6. El cliente usa ese token en cada petición protegida.
7. Spring Security valida el token antes de permitir el acceso.
```

---

## 🗃️ Modelo de datos

Este proyecto tiene dos entidades principales:

- `UserEntity`
- `TaskEntity`

La relación es:

```txt
UserEntity 1 ---- N TaskEntity
```

Es decir:

- Un usuario puede tener muchas tareas.
- Una tarea pertenece a un solo usuario.

---

## 🧩 Diagrama ER

```mermaid
erDiagram
    USERS ||--o{ TASKS : has

    USERS {
        bigint id PK
        varchar full_name
        varchar email
        varchar password
        varchar role
    }

    TASKS {
        bigint id PK
        varchar title
        varchar description
        boolean completed
        bigint user_id FK
    }
```

---

## 🔑 Roles disponibles

```java
public enum Role {
    CLIENT,
    ADMIN
}
```

| Rol | Descripción |
|---|---|
| `CLIENT` | Usuario cliente normal |
| `ADMIN` | Usuario administrador |

---

## ⚙️ Configuración del entorno

El proyecto utiliza variables de entorno mediante `.env`.

Ejemplo de archivo `.env`:

```env
DB_URL=jdbc:postgresql://localhost:5432/jwtdemo
DB_USERNAME=postgres
DB_PASSWORD=postgres123

JWT_SECRET=TU_SECRET_BASE64
JWT_EXPIRATION=3600000
```

> Importante: si usas `spring.config.import: optional:file:.env[.properties]`, evita poner comillas en los valores del `.env`.

Correcto:

```env
DB_URL=jdbc:postgresql://localhost:5432/jwtdemo
```

Evitar:

```env
DB_URL='jdbc:postgresql://localhost:5432/jwtdemo'
```

---

## ⚙️ Configuración `application.yml`

```yaml
spring:
  config:
    import: optional:file:.env[.properties]

  datasource:
    url: ${DB_URL}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    driver-class-name: org.postgresql.Driver

  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
    hibernate:
      ddl-auto: update
    show-sql: true

  sql:
    init:
      mode: never

jwt:
  secret: ${JWT_SECRET}
  expiration: ${JWT_EXPIRATION:3600000}
```

---

## 🔐 Importante sobre `JWT_SECRET`

El valor de `JWT_SECRET` debe ser seguro y compatible con la forma en que se firma el token.

Puedes generar uno con:

```bash
openssl rand -base64 32
```

Ejemplo:

```env
JWT_SECRET=K8F4m7sVHL+6HZ5AtS7qU8QGJ5eqb4kKlLz9Jq7uQnM=
JWT_EXPIRATION=3600000
```

---

## 📦 Dependencias principales

```xml
<!-- Spring Web MVC -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc</artifactId>
</dependency>

<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- Spring Validation -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<!-- Spring Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<!-- PostgreSQL -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <scope>provided</scope>
</dependency>

<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.13.0</version>
</dependency>

<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.13.0</version>
    <scope>runtime</scope>
</dependency>

<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.13.0</version>
    <scope>runtime</scope>
</dependency>
```

---

## 🚀 Cómo ejecutar el proyecto

### 1. Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

### 2. Entrar al proyecto

```bash
cd jwtdemo
```

### 3. Crear archivo `.env`

Crear un archivo `.env` en la raíz del proyecto:

```env
DB_URL=jdbc:postgresql://localhost:5432/jwtdemo
DB_USERNAME=postgres
DB_PASSWORD=postgres123
JWT_SECRET=TU_SECRET_BASE64
JWT_EXPIRATION=3600000
```

### 4. Ejecutar el proyecto

```bash
mvn spring-boot:run
```

O desde IntelliJ IDEA ejecutando la clase principal:

```java
JwtdemoApplication.java
```

---

## 🌐 Endpoints disponibles

| Método | Endpoint | Seguridad | Descripción |
|---|---|---|---|
| POST | `/api/auth/register` | Público | Registrar usuario |
| POST | `/api/auth/login` | Público | Iniciar sesión |
| GET | `/api/users` | JWT requerido | Listar usuarios |
| GET | `/api/users/{id}` | JWT requerido | Buscar usuario por ID |
| POST | `/api/tasks` | JWT requerido | Crear tarea |
| GET | `/api/tasks` | JWT requerido | Listar tareas |
| GET | `/api/tasks/user/{userId}` | JWT requerido | Listar tareas por usuario |

---

## 🧪 Pruebas de la API

Puedes probar la API usando:

- Bruno
- Postman
- Insomnia
- Thunder Client
- curl

Base URL:

```txt
http://localhost:8080
```

---

## 1. Registrar usuario ADMIN

### URL

```http
POST http://localhost:8080/api/auth/register
```

### Headers

```txt
Content-Type: application/json
```

### Body

```json
{
  "fullName": "Hackerman Admin",
  "email": "admin@test.com",
  "password": "123456",
  "role": "ADMIN"
}
```

### Respuesta esperada

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer"
}
```

---

## 2. Registrar usuario CLIENT

### URL

```http
POST http://localhost:8080/api/auth/register
```

### Headers

```txt
Content-Type: application/json
```

### Body

```json
{
  "fullName": "Hackerman Client",
  "email": "client@test.com",
  "password": "123456",
  "role": "CLIENT"
}
```

---

## 3. Login

### URL

```http
POST http://localhost:8080/api/auth/login
```

### Headers

```txt
Content-Type: application/json
```

### Body

```json
{
  "email": "admin@test.com",
  "password": "123456"
}
```

### Respuesta esperada

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer"
}
```

Guarda el valor de `token`.

---

## 4. Listar usuarios

### URL

```http
GET http://localhost:8080/api/users
```

### Headers

```txt
Authorization: Bearer TU_TOKEN_AQUI
```

### Respuesta esperada

```json
[
  {
    "id": 1,
    "fullName": "Hackerman Admin",
    "email": "admin@test.com",
    "role": "ADMIN"
  },
  {
    "id": 2,
    "fullName": "Hackerman Client",
    "email": "client@test.com",
    "role": "CLIENT"
  }
]
```

---

## 5. Buscar usuario por ID

### URL

```http
GET http://localhost:8080/api/users/1
```

### Headers

```txt
Authorization: Bearer TU_TOKEN_AQUI
```

### Respuesta esperada

```json
{
  "id": 1,
  "fullName": "Hackerman Admin",
  "email": "admin@test.com",
  "role": "ADMIN"
}
```

---

## 6. Crear tarea

### URL

```http
POST http://localhost:8080/api/tasks
```

### Headers

```txt
Content-Type: application/json
Authorization: Bearer TU_TOKEN_AQUI
```

### Body

```json
{
  "title": "Aprender JWT con Spring Boot",
  "description": "Crear una tarea relacionada a un usuario autenticado",
  "userId": 1
}
```

### Respuesta esperada

```json
{
  "id": 1,
  "title": "Aprender JWT con Spring Boot",
  "description": "Crear una tarea relacionada a un usuario autenticado",
  "completed": false,
  "userId": 1,
  "userEmail": "admin@test.com"
}
```

---

## 7. Listar tareas

### URL

```http
GET http://localhost:8080/api/tasks
```

### Headers

```txt
Authorization: Bearer TU_TOKEN_AQUI
```

### Respuesta esperada

```json
[
  {
    "id": 1,
    "title": "Aprender JWT con Spring Boot",
    "description": "Crear una tarea relacionada a un usuario autenticado",
    "completed": false,
    "userId": 1,
    "userEmail": "admin@test.com"
  }
]
```

---

## 8. Listar tareas por usuario

### URL

```http
GET http://localhost:8080/api/tasks/user/1
```

### Headers

```txt
Authorization: Bearer TU_TOKEN_AQUI
```

### Respuesta esperada

```json
[
  {
    "id": 1,
    "title": "Aprender JWT con Spring Boot",
    "description": "Crear una tarea relacionada a un usuario autenticado",
    "completed": false,
    "userId": 1,
    "userEmail": "admin@test.com"
  }
]
```

---

## 🔒 Probar seguridad

### Endpoint protegido sin token

```http
GET http://localhost:8080/api/users
```

Respuesta esperada:

```txt
401 Unauthorized
```

### Endpoint protegido con token

```http
GET http://localhost:8080/api/users
```

Header:

```txt
Authorization: Bearer TU_TOKEN_AQUI
```

Respuesta esperada:

```txt
200 OK
```

---

## 🧾 Ejemplo de configuración en Bruno

Crear variables de entorno:

```txt
baseUrl=http://localhost:8080
token=PEGAR_TOKEN_AQUI
```

Usar URLs así:

```http
POST {{baseUrl}}/api/auth/register
POST {{baseUrl}}/api/auth/login
GET {{baseUrl}}/api/users
POST {{baseUrl}}/api/tasks
```

Header para endpoints protegidos:

```txt
Authorization: Bearer {{token}}
```

---

## ⚠️ Errores comunes

### 1. Error `401 Unauthorized`

Causa probable:

- No enviaste el token.
- El token está vencido.
- El token está mal copiado.
- Falta el prefijo `Bearer`.

Formato correcto:

```txt
Authorization: Bearer TU_TOKEN_AQUI
```

### 2. Error de conexión a PostgreSQL

Revisar:

- Que PostgreSQL esté encendido.
- Que la URL sea correcta.
- Que el usuario y contraseña sean correctos.
- Que la base de datos exista.
- Que el archivo `.env` no tenga comillas innecesarias.

### 3. Error con JWT Secret

Si el secret no es válido, genera uno nuevo:

```bash
openssl rand -base64 32
```

Y actualiza:

```env
JWT_SECRET=TU_NUEVO_SECRET
```

### 4. Lombok no funciona

Revisar en IntelliJ IDEA:

```txt
Settings > Build, Execution, Deployment > Compiler > Annotation Processors
```

Activar:

```txt
Enable annotation processing
```

---

## 🧹 Limpieza de tablas en desarrollo

Si estás en desarrollo y quieres reiniciar la base de datos:

```sql
DROP TABLE IF EXISTS tasks CASCADE;
DROP TABLE IF EXISTS users CASCADE;
```

Luego reinicia la aplicación y Hibernate creará nuevamente las tablas si tienes:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
```

---

## 📌 Buenas prácticas aplicadas

- No se exponen entidades directamente en los controladores.
- Se usan DTOs para entrada y salida de datos.
- Se usa BCrypt para encriptar contraseñas.
- Se usa JWT para autenticar peticiones.
- Se separa la seguridad en un paquete propio.
- Se separa la lógica de negocio en servicios.
- Se usa `enum` para roles.
- Se usa `@ManyToOne` y `@OneToMany` para practicar relaciones.
- Se usa Lombok para reducir código repetitivo.
- Se usan records para DTOs inmutables.

---

## 📚 Flujo interno simplificado

```txt
Cliente
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
Base de datos
```

Para endpoints protegidos:

```txt
Cliente con JWT
  ↓
JwtAuthenticationFilter
  ↓
JwtService
  ↓
SecurityContext
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
Base de datos
```

---

## ✅ Estado actual del proyecto

El proyecto permite:

- Registrar usuarios.
- Guardar contraseñas encriptadas.
- Iniciar sesión.
- Generar JWT.
- Proteger endpoints.
- Listar usuarios autenticados.
- Crear tareas relacionadas a usuarios.
- Consultar tareas por usuario.

---

## 👨‍💻 Autor

Proyecto educativo creado para practicar autenticación JWT con Spring Boot.

---
