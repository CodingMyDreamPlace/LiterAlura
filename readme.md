LiterAlura - Catálogo de Libros
Descripción
LiterAlura es una aplicación Java construida con Spring Boot que permite buscar, gestionar y analizar información de libros obtenida de la API de Project Gutenberg (Gutendex). La aplicación ofrece funcionalidades para buscar libros por título, listar autores, filtrar por idioma y obtener estadísticas sobre los libros almacenados.

Características
✅ Búsqueda de libros por título usando la API Gutendex

✅ Almacenamiento en base de datos PostgreSQL

✅ Listado de todos los libros registrados

✅ Listado de autores y búsqueda por año

✅ Estadísticas por idioma

✅ Interfaz de línea de comandos intuitiva

Tecnologías Utilizadas
Java 17

Spring Boot 3.2.3

Spring Data JPA

PostgreSQL

Docker (opcional)

Jackson para procesamiento JSON

API Gutendex (https://gutendex.com)

Requisitos Previos
Java JDK 17 o superior

Maven 4 o superior

PostgreSQL 16 o superior (o Docker)

VS Code con extensiones Java

Instalación y Configuración
1. Clonar o descargar el proyecto
bash
git clone <url-del-repositorio>
cd LiterAlura
2. Configurar la base de datos
Opción A: Usando Docker (Recomendado)
Instalar Docker Desktop desde https://www.docker.com/products/docker-desktop/

Ejecutar desde la raíz del proyecto:

bash
docker-compose up -d
Opción B: Usando PostgreSQL local
Instalar PostgreSQL 16+

Crear la base de datos:

sql
CREATE DATABASE literalura;
3. Configurar las credenciales de la base de datos
Editar el archivo src/main/resources/application.properties:

properties
# Para Docker
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=liter_user
spring.datasource.password=liter_pass

# Para PostgreSQL local
# spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
# spring.datasource.username=tu_usuario
# spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
4. Instalar dependencias y compilar
bash
./mvnw clean install
Uso
Ejecutar la aplicación
bash
./mvnw spring-boot:run
Funcionalidades disponibles
Buscar libro por título: Introduce el título de un libro para buscarlo en la API y guardarlo en la base de datos

Listar libros registrados: Muestra todos los libros almacenados en la base de datos

Listar autores registrados: Muestra todos los autores almacenados

Buscar autores vivos en un año: Filtra autores que estaban vivos en un año específico

Estadísticas por idioma: Muestra la cantidad de libros por idioma

Salir: Finaliza la aplicación