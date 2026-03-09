# 💬 Foro API

API REST desarrollada con **Java y Spring Boot** que permite gestionar un foro donde los usuarios pueden crear, consultar y eliminar tópicos.
El proyecto incluye autenticación utilizando **JWT (JSON Web Token)** para proteger los endpoints.

Este proyecto fue desarrollado como parte del challenge del programa **Alura + Oracle Next Education**.

---

# 🚀 Tecnologías utilizadas

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* JSON Web Token (JWT)
* PostgreSQL
* Maven

---

# 📂 Estructura del proyecto

```
foro-api
│
├── controller
│      AuthController.java
│      TopicoController.java
│
├── model
│      Topico.java
│      Usuario.java
│
├── repository
│      TopicoRepository.java
│      UsuarioRepository.java
│
├── service
│      TopicoService.java
│
├── security
│      SecurityConfigurations.java
│      TokenService.java
│
├── dto
│      DatosLogin.java
│      DatosTokenJWT.java
│
└── resources
       application.properties
```

---

# ⚙️ Configuración de la base de datos

El proyecto utiliza **PostgreSQL**.

Crear base de datos:

```
CREATE DATABASE foro;
```

Configurar en:

```
src/main/resources/application.properties
```

Ejemplo:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/foro
spring.datasource.username=postgres
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# ▶️ Cómo ejecutar el proyecto

Clonar repositorio:

```
git clone https://github.com/TU-USUARIO/foro-api.git
```

Entrar al proyecto:

```
cd foro-api
```

Ejecutar la aplicación:

```
./mvnw spring-boot:run
```

La API se ejecutará en:

```
http://localhost:8080
```

---

# 🔐 Autenticación

La API utiliza **JWT** para autenticación.

### Login

```
POST /login
```

Body:

```
{
 "login": "admin",
 "password": "123456"
}
```

Respuesta:

```
{
 "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

# 📚 Endpoints disponibles

### Listar tópicos

```
GET /topicos
```

---

### Crear tópico

```
POST /topicos
```

Body:

```
{
 "titulo": "Problema con Spring",
 "mensaje": "No entiendo JPA",
 "curso": "Spring Boot"
}
```

---

### Eliminar tópico

```
DELETE /topicos/{id}
```

---

# 🧪 Pruebas de API

La API puede probarse con herramientas como:

* Insomnia
* Postman

---

# 👩‍💻 Autor

Proyecto desarrollado por **Sam**
