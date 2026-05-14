# Proyecto CRUD de Libros con Spring Boot + MongoDB

## Descripción

Este proyecto implementa una aplicación **NoSQL** para la gestión de libros utilizando:

* **Java 17+ / 21**
* **Spring Boot**
* **Spring Web**
* **Spring Data MongoDB**
* **Thymeleaf**
* **MongoDB**
* **Postman**

Permite realizar operaciones CRUD completas:

* Crear libros
* Consultar libros por ID
* Listar todos los libros
* Actualizar libros
* Eliminar libros
* Registrar libros mediante formulario web

---

# Requisitos previos

Antes de ejecutar el proyecto asegúrate de tener instalado:

* Java JDK 17 o superior
* MongoDB
* Postman o Thunder Client de VSCode

---

# Configuración de MongoDB

## 1. Iniciar MongoDB

Ejecuta en terminal:

```bash
mongod
```

O ejecutar mongoCompass directamente

---

# Configuración del proyecto

## application.properties

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/bibloteca
server.port=8080
spring.thymeleaf.cache=false
```

---

# Ejecución del proyecto

Desde la carpeta raíz del proyecto donde está `pom.xml`:

```bash
.\mvnw spring-boot:run
```

---

# Resultado esperado:

```plaintext
Tomcat started on port 8080
Started LibrosApplication
BUILD SUCCESS
```

---

# Acceso al sistema

## Formulario web:

```plaintext
http://localhost:8080/formulario
```

---

## Endpoints REST:

### Crear libro:

```plaintext
POST /Libros
```

### Obtener por ID:

```plaintext
GET /Libros/id
```

### Listar todos:

```plaintext
GET /Listado
```

### Actualizar:

```plaintext
PUT /modifica/{id}
```

### Eliminar:

```plaintext
DELETE /elimina/{id}
```

---

# Ejemplo de prueba en Postman

## Crear libro:

```json
{
  "titulo": "Java Básico",
  "autor": "Juan Pérez",
  "isbn": "9781234567890",
  "publicacion": 2026,
  "precio": 499.99
}
```
