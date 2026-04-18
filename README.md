# API Biblioteca - Proyecto Unidad 7

## Descripción
API REST desarrollada para la gestión de libros, implementando arquitectura de capas estricta y Spring Boot.

## Tecnologías
- Java 21
- Spring Boot 3.2.0
- Maven
- Base de Datos: H2 (en memoria)

## Instrucciones de ejecución
1. **Clonar repositorio**: `git clone <url-de-tu-repo>`
2. **Compilar**: `mvn clean compile`
3. **Ejecutar**: `mvn spring-boot:run`
4. **Probar**: Acceder a `http://localhost:8080/api/libros` usando un cliente HTTP.

## Arquitectura de capas
El proyecto sigue el siguiente orden:
1. **Presentación**: Controller
2. **Aplicación**: Service
3. **Dominio**: Model
4. **Infraestructura**: Repository

## Evidencias de funcionamiento

![alt text](image.png)
![mvn spring-boot:run](image-1.png)
![alt text](image-2.png)


esteban mauricio calderon 
