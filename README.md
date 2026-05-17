# ms-productos

## Descripción
Microservicio REST desarrollado con Spring Boot para gestionar el catálogo de productos de la empresa. Permite registrar, listar, buscar, actualizar y eliminar productos.

## Tecnologías utilizadas
- Java 21
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- PostgreSQL (Neon)
- Lombok
- Docker

## Endpoints disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | /api/productos | Crear producto |
| GET | /api/productos | Listar todos los productos |
| GET | /api/productos/{id} | Buscar producto por ID |
| PUT | /api/productos/{id} | Actualizar producto |
| DELETE | /api/productos/{id} | Eliminar producto (lógico) |

## Variables de entorno necesarias

| Variable | Descripción |
|----------|-------------|
| DB_URL | URL de conexión a PostgreSQL en Neon |
| DB_USERNAME | Usuario de la base de datos |
| DB_PASSWORD | Contraseña de la base de datos |
| PORT | Puerto del servidor (default: 8080) |

## Instrucciones para ejecutar en local

1. Clonar el repositorio:
```bash
git clone https://github.com/Arturo1603/ms-productos.git
cd ms-productos
```

2. Configurar las variables de entorno en tu IDE o terminal:
```
DB_URL=jdbc:postgresql://tu-host.neon.tech/neondb?sslmode=require
DB_USERNAME=tu_usuario
DB_PASSWORD=tu_password
```

3. Ejecutar con Maven:
```bash
mvn spring-boot:run
```

4. Probar en:
```
http://localhost:8080/api/productos
```

## Instrucciones de despliegue en Render

1. Crear un nuevo **Web Service** en [Render](https://render.com)
2. Conectar el repositorio de GitHub
3. Render detecta el `Dockerfile` automáticamente
4. Agregar las variables de entorno: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
5. Click en **Deploy Web Service**

## URL del servicio desplegado

```
https://ms-productos-0df1.onrender.com/api/productos
```

## Ejemplos de uso de la API

### Crear producto (POST)
```bash
POST /api/productos
Content-Type: application/json

{
  "nombre": "Laptop Lenovo",
  "descripcion": "Laptop para desarrollo de software",
  "precio": 3500.00,
  "stock": 10,
  "estado": true
}
```

### Listar todos los productos (GET)
```bash
GET /api/productos
```

### Buscar producto por ID (GET)
```bash
GET /api/productos/1
```

### Actualizar producto (PUT)
```bash
PUT /api/productos/1
Content-Type: application/json

{
  "nombre": "Laptop Lenovo Actualizada",
  "descripcion": "Nueva descripción",
  "precio": 3200.00,
  "stock": 8,
  "estado": true
}
```

### Eliminar producto (DELETE)
```bash
DELETE /api/productos/1
```
> Eliminación lógica: cambia el campo `estado` a `false`

## Ejemplo de respuesta exitosa

```json
{
  "id": 1,
  "nombre": "Laptop Lenovo",
  "descripcion": "Laptop para desarrollo de software",
  "precio": 3500.00,
  "stock": 10,
  "estado": true,
  "fechaCreacion": "2026-05-17T10:00:00"
}
```

## Ejemplo de respuesta de error

```json
{
  "mensaje": "Producto no encontrado",
  "detalle": "No existe un producto con el ID 10",
  "fecha": "2026-05-17T10:00:00"
}
```

OBSERVACION: Debido a que el servicio utilizado (RENDER) esta configurado en su version gratuita, aunque este activo, por falta de uso entra en un estado de “dormido”, por es las rutas pueden demorar en cargar 60 segundos, y luego al actualizar cargar con normalidad y responder a las peticiones.
