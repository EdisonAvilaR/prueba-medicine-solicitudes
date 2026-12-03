# API de Solicitudes

Servicio backend desarrollado con **Spring Boot** y **Java** para gestionar medicamentos (POS / NO POS) y el registro/consulta de solicitudes.

**Requisito de despliegue:** Primero debe estar desplegada y en ejecución la **API de Login** (`http://localhost:8080`) antes de iniciar esta **API de Solicitudes** (`http://localhost:8081`) y el frontend.

## Requisitos previos

- **API de Login desplegada primero** en `http://localhost:8080`
- Java 21 o superior
- Maven
- Base de datos configurada en `src/main/resources/application.properties`

## Configuración

1. Verifica que el servicio esté configurado en el puerto 8081.
2. Configuracion base de datos en src/main/resources/application.properties

## Endpoints

| Método | Ruta | Descripción |

| `GET` | /solicitud/all | Lista los medicamentos disponibles 
| `POST` | /solicitud/saved | Registra una nueva solicitud
| `GET` | /solicitud/obtSolicitud | Obtiene las solicitudes registradas

## Ejecución

```bash
./mvnw spring-boot:run
