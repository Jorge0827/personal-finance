# Personal Finance API

API REST para la gestión de finanzas personales, incluyendo ingresos, gastos, categorías y análisis financieros.

## Tecnologías

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Security** - Autenticación JWT
- **Spring Data JPA** - Persistencia de datos
- **PostgreSQL** - Base de datos
- **SpringDoc OpenAPI** - Documentación de la API (Swagger)

## Configuración

### Base de Datos

La aplicación está configurada para usar PostgreSQL. Asegúrate de tener una base de datos llamada `personal-finance` creada.

Configuración en `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/personal-finance
spring.datasource.username=postgres
spring.datasource.password=admin123
```

### Puerto del Servidor

La aplicación corre en el puerto **8081** por defecto.

## Documentación de la API (Swagger)

Una vez que la aplicación esté corriendo, puedes acceder a la documentación interactiva de la API a través de Swagger UI:

### Swagger UI
- **URL:** http://localhost:8081/swagger-ui/index.html

### Documentación JSON
- **URL:** http://localhost:8081/v3/api-docs

## Endpoints Principales

### Autenticación
- `POST /api/auth/register` - Registro de nuevo usuario
- `POST /api/auth/login` - Inicio de sesión (obtiene JWT token)

### Categorías
- `GET /api/categories` - Obtener todas las categorías
- `POST /api/categories` - Crear nueva categoría
- `GET /api/categories/{id}` - Obtener categoría por ID
- `PUT /api/categories/{id}` - Actualizar categoría
- `DELETE /api/categories/{id}` - Eliminar categoría

### Ingresos
- `GET /api/incomes` - Obtener todos los ingresos
- `POST /api/incomes` - Crear nuevo ingreso
- `GET /api/incomes/{id}` - Obtener ingreso por ID
- `PUT /api/incomes/{id}` - Actualizar ingreso
- `DELETE /api/incomes/{id}` - Eliminar ingreso

### Gastos
- `GET /api/expenses` - Obtener todos los gastos
- `POST /api/expenses` - Crear nuevo gasto
- `GET /api/expenses/{id}` - Obtener gasto por ID
- `PUT /api/expenses/{id}` - Actualizar gasto
- `DELETE /api/expenses/{id}` - Eliminar gasto

### Gastos Inesperados
- `GET /api/unexpected-expenses` - Obtener todos los gastos inesperados
- `POST /api/unexpected-expenses` - Crear nuevo gasto inesperado
- `GET /api/unexpected-expenses/{id}` - Obtener gasto inesperado por ID
- `PUT /api/unexpected-expenses/{id}` - Actualizar gasto inesperado
- `DELETE /api/unexpected-expenses/{id}` - Eliminar gasto inesperado

### Análisis Financiero
- `GET /api/analytics/summary` - Obtener resumen financiero

## Autenticación

La mayoría de los endpoints requieren autenticación mediante JWT. Después de hacer login, incluye el token en el header:

```
Authorization: Bearer <tu-token-jwt>
```

## Ejecutar la Aplicación

1. Asegúrate de tener PostgreSQL corriendo
2. Crea la base de datos `personal-finance`
3. Ejecuta la aplicación:
   ```bash
   mvn spring-boot:run
   ```
4. Accede a Swagger UI en: http://localhost:8081/swagger-ui/index.html

## Estructura de Respuesta

Todas las respuestas de la API siguen el formato estándar:

```json
{
  "success": true,
  "message": "Mensaje descriptivo",
  "data": { ... },
  "timestamp": "2025-11-16T14:41:15.393"
}
```

