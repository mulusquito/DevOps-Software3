# DevOps-Software3 — FlyTrack (AeroPuerto Smart)

Aplicación web **Spring Boot 3** para consulta de vuelos, avisos, puerta de embarque y reportes de equipaje, con registro e inicio de sesión de pasajeros (PostgreSQL).

## Requisitos

- **Java 17+**
- **PostgreSQL** (base de datos configurada según `src/main/resources/application.properties`)

## Cómo ejecutar (Windows)

En la raíz del proyecto:

```powershell
.\arrancar.ps1
```

La primera vez descarga Maven portable bajo `.maven/`. La aplicación queda en **http://localhost:8080**.

## Pruebas

```powershell
.\.maven\apache-maven-3.9.9\bin\mvn.cmd test
```

(o `mvn test` si Maven está en el PATH)

## Estructura principal

- `src/main/java` — API REST, seguridad, vistas Thymeleaf
- `src/main/resources/templates` — HTML del panel, login, registro, configuraciones
- `src/main/resources/static` — CSS y `app.js` del dashboard
