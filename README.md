# 🎬 Películas

Aplicación web desarrollada con **Java** y **Spring Boot** para la gestión de un catálogo de películas. El proyecto permite administrar la información de las películas mediante una interfaz web intuitiva, aplicando buenas prácticas de desarrollo backend y el patrón de arquitectura MVC.

## 🚀 Tecnologías utilizadas

- ☕ Java
- 🌱 Spring Boot
- 🔒 Spring Security
- 🍃 Spring Data JPA
- 🗄️ Hibernate
- 🐬 MySQL
- 🎨 Thymeleaf
- 🌐 HTML5
- 🎨 CSS3
- 📦 Maven

## ✨ Funcionalidades

- 🎥 Gestión completa de películas.
- ➕ Creación de nuevos registros.
- ✏️ Edición de películas existentes.
- 🗑️ Eliminación de películas.
- 🔍 Consulta del catálogo de películas.
- 🔐 Sistema de autenticación y autorización mediante Spring Security.
- 💾 Persistencia de datos utilizando Hibernate y Spring Data JPA.
- 🖥️ Interfaz web dinámica desarrollada con Thymeleaf.
- 🗃️ Almacenamiento de la información en una base de datos MySQL.

## 🏗️ Arquitectura

El proyecto sigue el patrón **MVC (Model-View-Controller)**, separando la lógica de negocio, el acceso a datos y la presentación para facilitar el mantenimiento y la escalabilidad.

```
src/
├── controller/
├── model/
├── repository/
├── service/
├── config/
├── resources/
│   ├── templates/
│   ├── static/
│   └── application.properties
└── test/
```

## ⚙️ Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/Raulma10/Peliculas.git
```

### 2. Acceder al proyecto

```bash
cd Peliculas
```

### 3. Configurar la base de datos

Modifica el archivo:

```
src/main/resources/application.properties
```

Ejemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/peliculas
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
```

### 4. Ejecutar la aplicación

Desde la terminal:

```bash
mvn spring-boot:run
```

O directamente desde **IntelliJ IDEA** o **Eclipse**.

```

## 🎯 Objetivos del proyecto

Este proyecto fue desarrollado como parte de mi formación en **Desarrollo de Aplicaciones Web (DAW)** con el objetivo de poner en práctica:

- Desarrollo de aplicaciones web con Spring Boot.
- Arquitectura MVC.
- Desarrollo de la lógica de negocio.
- Persistencia de datos con Hibernate y Spring Data JPA.
- Gestión de usuarios y autenticación con Spring Security.
- Integración de vistas dinámicas mediante Thymeleaf.
- Conexión con bases de datos MySQL.

## 🔮 Mejoras futuras

- Búsqueda avanzada por título, género o director.
- Filtrado y ordenación del catálogo.
- Gestión de actores y directores.
- Valoraciones y reseñas de usuarios.
- Carga de imágenes para cada película.
- Diseño responsive para dispositivos móviles.
- API REST para acceso desde aplicaciones externas.

## 👨‍💻 Autor

**Raúl Martín Alcañiz**

- GitHub: https://github.com/Raulma10
- LinkedIn: https://www.linkedin.com/in/raul-martin-alcaniz/

---

⭐ Si te ha gustado este proyecto, no olvides darle una estrella al repositorio.
