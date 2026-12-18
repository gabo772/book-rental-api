# Book Rental API

API backend para gestionar usuarios y un catálogo de libros mediante una arquitectura de microservicios con Spring Boot. Incluye registro y descubrimiento de servicios, un gateway y autenticación OAuth 2.0/OIDC con tokens JWT.

> **Alcance actual:** el proyecto ofrece gestión de usuarios, consulta del catálogo y generación de copias de libros. El flujo de préstamos y devoluciones todavía no está implementado.

## Arquitectura

| Módulo | Puerto | Responsabilidad |
| --- | ---: | --- |
| `eureka-server` | 8761 | Registro y descubrimiento de servicios (Eureka). |
| `ms-users` | 8001 | Gestión de usuarios y roles; persiste los datos en PostgreSQL. |
| `ms-books` | 8002 | Consulta de libros y generación de copias; persiste los datos en PostgreSQL. |
| `ms-auth` | 9100 | Servidor de autorización OAuth 2.0/OIDC y emisión de JWT. Consulta usuarios a `ms-users`. |
| `cloud-gateway` | 8090 | Punto de entrada HTTP, enrutamiento y control de acceso a los servicios. |

Las rutas públicas de la API pasan por el gateway. Eureka se utiliza para localizar los microservicios sin fijar sus direcciones en las rutas.

## Tecnologías

- Java 21
- Spring Boot 3.5.4
- Spring Cloud (Eureka, Gateway y OpenFeign)
- Spring Security, OAuth 2.0, OpenID Connect y JWT
- PostgreSQL y Spring Data JPA
- Maven

## Requisitos

- JDK 21
- PostgreSQL disponible localmente o accesible desde los microservicios
- PowerShell o una terminal compatible con Maven Wrapper

## Configuración y ejecución

1. Crea una base de datos PostgreSQL llamada `book_rental`.
2. Verifica la conexión de base de datos configurada en `ms-users/src/main/resources/application.properties` y `ms-books/src/main/resources/application.properties`. Ajusta URL, usuario y contraseña a tu instalación.
3. Inicia los módulos en terminales separadas, en este orden:

   ```powershell
   cd .\eureka-server
   .\mvnw.cmd spring-boot:run
   ```

   ```powershell
   cd .\ms-users
   .\mvnw.cmd spring-boot:run
   ```

   ```powershell
   cd .\ms-books
   .\mvnw.cmd spring-boot:run
   ```

   ```powershell
   cd .\ms-auth
   .\mvnw.cmd spring-boot:run
   ```

   ```powershell
   cd .\cloud-gateway
   .\mvnw.cmd spring-boot:run
   ```

4. Cuando los servicios estén registrados, accede a la API mediante `http://localhost:8090`.
5. El panel de Eureka está disponible en `http://localhost:8761`.

Los microservicios de usuarios y libros tienen configurado `spring.jpa.hibernate.ddl-auto=update`; Hibernate actualiza el esquema al iniciar. Para otro entorno, configura las credenciales de base de datos de forma segura y revisa esta estrategia de esquema antes de desplegar.

## Endpoints disponibles

Prefijo base: `http://localhost:8090`

| Método | Ruta | Descripción |
| --- | --- | --- |
| `GET` | `/api/v1.0/books` | Lista los libros. |
| `GET` | `/api/v1.0/books/{id}` | Consulta un libro por ID. |
| `POST` | `/api/v1.0/books/generateBookCopy/{id}` | Genera una copia para el libro indicado. |
| `GET` | `/api/v1.0/users` | Lista los usuarios. |
| `GET` | `/api/v1.0/users/{id}` | Consulta un usuario por ID. |
| `GET` | `/api/v1.0/users/byUsername/{username}` | Busca un usuario por nombre de usuario; usado también por el servicio de autenticación. |
| `POST` | `/api/v1.0/users` | Crea un usuario. |
| `PUT` | `/api/v1.0/users/{id}` | Actualiza un usuario. |
| `DELETE` | `/api/v1.0/users/{id}` | Elimina un usuario. |

### Acceso

El gateway permite consultar las listas de libros y usuarios sin autenticación. La consulta individual por ID requiere el rol `ADMIN` o `LIBRARIAN`; las demás rutas de usuarios y libros requieren `ADMIN`. La autenticación se realiza mediante OAuth 2.0/OIDC y el gateway valida los JWT emitidos por `ms-auth`.

La configuración actual registra el cliente OAuth y genera las claves de firma en memoria al iniciar. Está orientada al desarrollo local; antes de un despliegue real, configura credenciales y claves persistentes y no reutilices secretos de desarrollo.

## Pruebas

Cada módulo es un proyecto Maven independiente. Desde la carpeta del módulo que quieras probar, ejecuta:

```powershell
.\mvnw.cmd test
```

No hay un `pom.xml` agregador en la raíz.
