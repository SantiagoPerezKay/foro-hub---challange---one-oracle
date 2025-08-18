# Foro API 📝

Proyecto en **Spring Boot 3** con **Spring Security** y **JWT** para autenticación.  
Incluye endpoints de registro, login y protección de rutas con roles.

---

## 🚀 Tecnologías usadas

- Java 17+
- Spring Boot 3
- Spring Security 6
- JWT (auth0)
- JPA + Hibernate
- Base de datos (MySQL / PostgreSQL / H2 según config)

---

## ⚙️ Configuración

En tu archivo `application.properties` o `application.yml` necesitas:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foro
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=update

# JWT
app.jwt.secret=claveSecretaMuySegura123
app.jwt.issuer=foro-api
app.jwt.expiration-minutes=1440
📌 Endpoints principales
🔑 Autenticación
Registro

arduino
Copiar
Editar
POST /auth/register
Body:

json
Copiar
Editar
{
  "nombre": "Usuario Demo",
  "correo": "usuario1@gmail.com",
  "password": "123456"
}
Login

bash
Copiar
Editar
POST /auth/login
Body:

json
Copiar
Editar
{
  "usuario": "usuario1@gmail.com",
  "password": "123456"
}
✅ Respuesta:

json
Copiar
Editar
{
  "token": "eyJhbGciOiJIUzI1NiIs..."
}
🔒 Rutas protegidas
Para acceder a endpoints distintos de /auth/**, envía el JWT en el header:

makefile
Copiar
Editar
Authorization: Bearer <tu_token>
🗄️ Base de datos
El sistema crea las tablas automáticamente:

usuarios → almacena los datos del usuario.

perfil → define roles (ROLE_USER, ROLE_ADMIN).

usuario_perfil → relación muchos a muchos entre usuarios y roles.

🛠️ Correr el proyecto
Con Maven:

bash
Copiar
Editar
./mvnw spring-boot:run
