# E-commerce Product Management Microservice

## 📋 Descripción

Microservicio RESTful desarrollado con **Spring Boot 3** para la gestión de productos en un sistema de e-commerce. Implementa operaciones CRUD para crear o actualizar productos con validaciones robustas, manejo de errores profesional y documentación completa con Swagger/OpenAPI 3.

## 🚀 Características Principales

- ✅ **API RESTful** con endpoints para crear y actualizar productos
- ✅ **Validaciones Bean Validation** con mensajes personalizados en español
- ✅ **Documentación Swagger/OpenAPI 3** completa e interactiva
- ✅ **Manejo global de excepciones** con respuestas estandarizadas
- ✅ **Arquitectura hexagonal** (Clean Architecture)
- ✅ **Configuración profesional** lista para producción

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.x**
- **Spring Web MVC**
- **Bean Validation (Hibernate Validator)**
- **SpringDoc OpenAPI 3** (Swagger UI)
- **Gradle** como build tool

## 📁 Estructura del Proyecto

```
src/main/java/com/ecommerce/
├── application/
│   └── handlers/
│       ├── CreateProductHandler.java    # Lógica de negocio para crear productos
│       └── UpdateProductHandler.java    # Lógica de negocio para actualizar productos
├── domain/
│   └── Product.java                     # Entidad de dominio
├── interfaces/
│   └── http/
│       ├── ProductController.java       # Controlador REST
│       ├── GlobalExceptionHandler.java  # Manejo global de excepciones
│       └── dto/
│           ├── CreateProductRequest.java # DTO para crear productos
│           ├── UpdateProductRequest.java # DTO para actualizar productos
│           └── ProductResponse.java      # DTO de respuesta
└── config/
    └── OpenApiConfig.java               # Configuración de Swagger/OpenAPI
```

## 🔧 Instalación y Configuración

### Prerrequisitos

- Java 17 o superior
- Gradle 7.x o superior

### Pasos de instalación

1. **Clonar el repositorio**
   ```bash
   git clone <https://github.com/leonardo77mc/ecommerce_product.git>
   cd ecommerce
   ```

2. **Compilar el proyecto**
   ```bash
   ./gradlew build
   ```

3. **Ejecutar la aplicación**
   ```bash
   ./gradlew bootRun --args='--spring.profiles.active=dev'
   ```

4. **Verificar que la aplicación esté funcionando**
   - La aplicación se ejecutará en: `http://localhost:8080`
   - Swagger UI disponible en: `http://localhost:8080/swagger-ui.html`
   - OpenAPI JSON en: `http://localhost:8080/v3/api-docs`

## 📚 Documentación de la API

### Swagger UI

Una vez que la aplicación esté ejecutándose, puedes acceder a la documentación interactiva en:

**🔗 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### Endpoints Disponibles

#### 1. Crear Producto
- **POST** `/api/products`
- **Descripción**: Crea un nuevo producto en el sistema
- **Content-Type**: `application/json`

**Ejemplo de Request:**
```json
{
  "name": "Laptop Gaming",
  "description": "Laptop para gaming de alta gama",
  "price": 1299.99,
  "stock": 10,
  "category": "Electrónicos"
}
```

**Ejemplo de Response (201 Created):**
```json
{
  "id": 1,
  "name": "Laptop Gaming",
  "description": "Laptop para gaming de alta gama",
  "price": 1299.99,
  "stock": 10,
  "category": "Electrónicos"
}
```

#### 2. Actualizar Producto
- **PUT** `/api/products/{id}`
- **Descripción**: Actualiza un producto existente
- **Content-Type**: `application/json`

**Ejemplo de Request:**
```json
{
  "name": "Laptop Gaming Pro", // parametro opcional
  "description": "Laptop para gaming profesional", // parametro opcional
  "price": 1499.99, // parametro opcional
  "stock": 5,
  "category": "Electrónicos Premium" // parametro opcional
}
```

**Ejemplo de Response (200 OK):**
```json
{
  "id": 1,
  "name": "Laptop Gaming Pro",
  "description": "Laptop para gaming profesional",
  "price": 1499.99,
  "stock": 5,
  "category": "Electrónicos Premium"
}
```

### Manejo de Errores

La API implementa un manejo robusto de errores con respuestas estandarizadas:

**Ejemplo de Error de Validación (400 Bad Request):**
```json
{
  "timestamp": "2025-01-27T10:30:00.123456",
  "status": 400,
  "error": "Validation Failed",
  "message": "El stock no puede ser un valor negativo, El precio debe ser un valor positivo"
}
```

**Ejemplo de Error de Lógica de Negocio (400 Bad Request):**
```json
{
  "timestamp": "2025-01-27T10:30:00.123456",
  "status": 400,
  "error": "Business Logic Error",
  "message": "El stock no puede ser negativo"
}
```

## ✅ Validaciones Implementadas

### CreateProductRequest
- **name**: Obligatorio, no puede estar vacío
- **description**: Obligatorio, no puede estar vacío
- **price**: Obligatorio, debe ser un valor positivo
- **stock**: Obligatorio, mínimo valor 0
- **category**: Obligatorio, no puede estar vacío

### UpdateProductRequest
- **name**: Opcional, pero si se proporciona no puede estar vacío
- **description**: Opcional, pero si se proporciona no puede estar vacío
- **price**: Opcional, pero si se proporciona debe ser positivo
- **stock**: Opcional, pero si se proporciona debe ser mínimo 0
- **category**: Opcional, pero si se proporciona no puede estar vacío

## 🏗️ Arquitectura

El proyecto sigue los principios de **Arquitectura Hexagonal (Clean Architecture)**:

- **Domain**: Contiene las entidades de negocio
- **Application**: Contiene los casos de uso y lógica de aplicación
- **Interfaces**: Contiene los adaptadores (controladores REST, DTOs)
- **Config**: Contiene la configuración de la aplicación

## 🧪 Testing

Para ejecutar las pruebas (cuando estén implementadas):

```bash
./gradlew test
```

## 🚀 Despliegue

### Configuración para Producción

La aplicación incluye configuración para múltiples entornos en `OpenApiConfig.java`:

- **Desarrollo**: `http://localhost:8080`
- **Producción**: `https://api.ecommerce.com` es un ejemplosi tuviera un dominio y una cuenta en GPC para desplegar

### Build para Producción

```bash
./gradlew bootJar
```

El JAR ejecutable se generará en `build/libs/ecommerce-0.0.1-SNAPSHOT.jar`

## 📝 Notas Técnicas

- **Validaciones**: Se utilizan anotaciones Bean Validation con mensajes personalizados en español
- **Manejo de Errores**: Implementación de `@RestControllerAdvice` para manejo centralizado
- **Documentación**: Swagger/OpenAPI 3 con ejemplos detallados y descripciones profesionales
- **Arquitectura**: Separación clara de responsabilidades siguiendo principios SOLID

## 🤝 Contribución

Este proyecto está diseñado como una demostración técnica de nivel senior, implementando las mejores prácticas de desarrollo con Spring Boot.

## 📄 Licencia

Este proyecto es una demostración técnica para propósitos educativos y de evaluación.

---

**Desarrollado con ❤️ usando Spring Boot 3 y las mejores prácticas de desarrollo**