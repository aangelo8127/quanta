# Quanta MRP - Bill of Materials (BOM) Microservice

Microservicio reactivo desarrollado en Java 21 con Spring Boot 3 WebFlux, aplicando Arquitectura Hexagonal.

## Arquitectura

El proyecto sigue los principios de la Arquitectura Hexagonal garantizando que el dominio no dependa de frameworks externos.
- **Domain**: Contiene entidades puras, excepciones de negocio y puertos (interfaces).
- **Application**: Casos de uso (servicios) que orquestan el negocio implementando flujos 100% reactivos.
- **Infrastructure**: Adaptadores Web (Controllers REST), Base de Datos (R2DBC) y API (WebClient), junto con configuraciones de Spring.

## Tecnologías Principales
- **Java 21**
- **Spring Boot 3 WebFlux**
- **Spring Data R2DBC & H2 Reactivo**
- **WebClient**
- **JUnit 5 & StepVerifier**

## Requisitos Previos
- Java 21
- Maven 3.8

## Compilación y Ejecución

Para compilar y ejecutar los tests:
```bash
./mvnw clean test
```

Para levantar la aplicación:
```bash
./mvnw spring-boot:run
```

## Endpoints y Ejemplos

### 1. Crear Producto
**POST** `/products`
```bash
curl -X POST http://localhost:8080/products \
-H "Content-Type: application/json" \
-d '{ "name": "Zapato" }'
```

### 2. Agregar Material al BOM
**POST** `/products/{productId}/materials`
```bash
curl -X POST http://localhost:8080/products/1/materials \
-H "Content-Type: application/json" \
-d '{ "material": "Cuero", "quantity": 2 }'

curl -X POST http://localhost:8080/products/1/materials \
-H "Content-Type: application/json" \
-d '{ "material": "Suela", "quantity": 1 }'
```

### 3. Calcular Materiales para una Producción
**GET** `/production/calculate`
```bash
curl "http://localhost:8080/production/calculate?productId=1&quantity=100"
```

### 4. Consultar Operarios (API Externa)
**GET** `/operators`
```bash
curl http://localhost:8080/operators
```

## Decisiones de Diseño Destacadas
- **Inmutabilidad**: Todos los modelos de dominio y DTOs utilizan `records` de Java.
- **Pipeline 100% Reactivo**: En toda la cadena se retornan tipos `Mono` o `Flux`. No se utiliza `block()` en ninguna parte del código.
- **Resiliencia**: El `WebClient` está configurado con un timeout global a nivel de HTTP Connector y utiliza operadores reactivos (`timeout`, `onErrorResume`, `onErrorMap`) para manejar interrupciones y códigos de error del servicio externo elegantemente mapeándolos a una excepción de dominio.
- **Manejo de Errores Global**: Se emplea `@RestControllerAdvice` para interceptar `ResourceNotFoundException` (404) y `ExternalServiceException` (502) y presentarlos en un formato consistente.
- **Arquitectura Limpia**: Separación clara donde el dominio desconoce por completo que se persiste en H2 usando R2DBC, de modo que cambiar la DB a Postgres reactivo sería tan simple como reemplazar el adaptador de salida.
