# API de Gestión de Productos

API REST desarrollada con **Spring Boot 3**, **Spring Data JPA**, **Bean Validation** y **H2** en memoria para la gestión de productos e inventario.

## Requisitos

- Java 21
- Maven

## Ejecución

```bash
mvn spring-boot:run
```

La aplicación arranca por defecto en `http://localhost:8081` (o en el puerto configurado en `application.properties`).

La consola H2 está disponible en `/h2-console` con la URL JDBC `jdbc:h2:mem:gestionproductosdb` y usuario `sa`.

## Endpoints principales

- `GET /api/productos` — Listar todos los productos
- `GET /api/productos/{id}` — Obtener un producto por ID
- `POST /api/productos` — Crear un producto (validación con `@Valid`)
- `PUT /api/productos/{id}` — Actualizar un producto existente
- `DELETE /api/productos/{id}` — Eliminar un producto por ID
- `GET /api/productos/buscar?nombre=...` — Buscar productos por nombre (sin distinguir mayúsculas/minúsculas)
- `GET /api/productos/bajo-stock?limite=5` — Listar productos con cantidad menor o igual al límite
