# Sistema de Gestión de Álbumes de Láminas

Sistema REST API para gestionar colecciones de láminas de álbumes, permitiendo llevar control de láminas obtenidas, faltantes y repetidas.

## Tecnologías

- Java 17
- Spring Boot 3.2.0 (Web, Data JPA, Validation)
- MySQL 8.0
- Maven
- Lombok

## Configuración

### Base de Datos
Configurar en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/album_laminas_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
```

### Ejecución
```bash
mvn clean install
mvn spring-boot:run
```

Aplicación disponible en `http://localhost:8080`

## Estructura del Proyecto

```
src/main/java/com/coleccion/albumlaminas/
├── controller/          # Endpoints REST
│   ├── AlbumController.java
│   └── LaminaController.java
├── service/            # Lógica de negocio
│   ├── AlbumService.java
│   └── LaminaService.java
├── repository/         # Acceso a datos (JPA)
│   ├── AlbumRepository.java
│   └── LaminaRepository.java
└── model/             # Entidades JPA
    ├── Album.java
    └── Lamina.java
```

## Modelo de Datos

### Album
- `id`, `nombre`, `imagenPortada`, `fechaLanzamiento`
- `tipoLaminas`, `cantidadTotal`, `descripcion`
- Relación OneToMany con Lamina

### Lamina
- `id`, `numero`, `nombre`, `fotoUrl`
- `tengo`, `cantidadRepetidas`, `categoria`
- Relación ManyToOne con Album

## API REST

**Base URL:** `http://localhost:8080/api`

### Álbumes

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/albumes` | Crear álbum |
| GET | `/albumes` | Listar todos |
| GET | `/albumes/{id}` | Obtener por ID |
| PUT | `/albumes/{id}` | Actualizar |
| DELETE | `/albumes/{id}` | Eliminar |
| GET | `/albumes/tipo/{tipo}` | Filtrar por tipo |

### Láminas

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/laminas/album/{albumId}` | Crear lámina |
| POST | `/laminas/album/{albumId}/lote` | Carga masiva |
| GET | `/laminas/album/{albumId}` | Listar del álbum |
| GET | `/laminas/{id}` | Obtener por ID |
| PUT | `/laminas/{id}` | Actualizar |
| DELETE | `/laminas/{id}` | Eliminar |
| PATCH | `/laminas/{id}/marcar-obtenida` | Marcar como obtenida |
| PATCH | `/laminas/{id}/agregar-repetida` | Incrementar repetidas |
| GET | `/laminas/album/{albumId}/faltantes` | Láminas faltantes |
| GET | `/laminas/album/{albumId}/repetidas` | Láminas repetidas |
| GET | `/laminas/album/{albumId}/estadisticas` | Estadísticas |

## Ejemplos de Uso

### Crear Álbum
```http
POST http://localhost:8080/api/albumes
Content-Type: application/json

{
    "nombre": "Mundial Qatar 2022",
    "tipoLaminas": "Futbolistas",
    "cantidadTotal": 670,
    "fechaLanzamiento": "2022-08-20"
}
```

### Carga Masiva de Láminas
```http
POST http://localhost:8080/api/laminas/album/1/lote
Content-Type: application/json

[
    {"numero": 1, "nombre": "Escudo Argentina", "tengo": true},
    {"numero": 2, "nombre": "Emiliano Martínez", "tengo": false},
    {"numero": 10, "nombre": "Lionel Messi", "tengo": true, "cantidadRepetidas": 3}
]
```

### Consultar Faltantes
```http
GET http://localhost:8080/api/laminas/album/1/faltantes
```

### Estadísticas
```http
GET http://localhost:8080/api/laminas/album/1/estadisticas
```

Respuesta:
```json
{
    "totalLaminas": 100,
    "laminasObtenidas": 75,
    "laminasFaltantes": 25,
    "porcentajeCompletado": "75.00%"
}
```

## Funcionalidades Especiales

- **Carga masiva**: Permite agregar múltiples láminas en una sola petición
- **Gestión de faltantes**: Consulta rápida de láminas que faltan en la colección
- **Control de repetidas**: Seguimiento de cantidad de láminas duplicadas
- **Estadísticas**: Cálculo automático de porcentaje de completitud
- **Validaciones**: Validación de datos con Jakarta Validation
- **Manejo de errores**: Respuestas HTTP apropiadas (400, 404, etc.)

## Características Técnicas

- Arquitectura en capas (Controller-Service-Repository-Model)
- Relaciones bidireccionales con JPA
- Consultas personalizadas con @Query
- Transacciones con @Transactional
- Validaciones con @Valid
- Base de datos creada automáticamente (ddl-auto=update)

---

**Desarrollado para:** Examen Transversal - Desarrollo de Software Web II  
**Fecha:** Diciembre 2025
