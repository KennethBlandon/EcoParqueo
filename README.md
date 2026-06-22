# EcoParqueoApi

Backend Spring Boot con arquitectura en capas para control de entradas/salidas de vehiculos y disponibilidad de parqueos usando PostgreSQL.

## Estructura principal

- `src/main/java/uam/edu/ni/EcoParqueoApi/controllers`: endpoints REST.
- `src/main/java/uam/edu/ni/EcoParqueoApi/dtos`: contratos de entrada/salida.
- `src/main/java/uam/edu/ni/EcoParqueoApi/entities`: entidades JPA.
- `src/main/java/uam/edu/ni/EcoParqueoApi/repositories`: acceso a datos PostgreSQL.
- `src/main/java/uam/edu/ni/EcoParqueoApi/services`: logica transaccional.
- `src/main/java/uam/edu/ni/EcoParqueoApi/factories`: creacion de `Registro` (Factory Method).
- `src/main/java/uam/edu/ni/EcoParqueoApi/exceptions`: manejo uniforme de errores HTTP.

## Endpoints

- `POST /api/auth/signup/estudiantes`
- `POST /api/auth/login/estudiantes`
- `POST /api/auth/signup/seguridad`
- `POST /api/auth/login/seguridad`
- `POST /api/flujo/entrada`
- `PUT /api/flujo/salida`
- `GET /api/parqueos/disponibilidad`
- `GET /api/parqueos/{idParqueo}/estado`

## Autenticacion y autorizacion

- Los endpoints de `auth` son publicos y devuelven un JWT en `token`.
- En endpoints protegidos enviar header: `Authorization: Bearer <token>`.
- Reglas actuales por rol:
  - `SEGURIDAD`: puede registrar entrada/salida y consultar parqueos.
  - `ESTUDIANTE`: solo puede consultar parqueos.

## Variables de entorno (runtime)

- `DB_URL` (default: `jdbc:postgresql://localhost:5432/ecoparqueo`)
- `DB_USER` (default: `postgres`)
- `DB_PASSWORD` (default: `1234`)
- `JWT_SECRET` (default: `ecoparqueo-jwt-secret-key-2026-change-me-now`)
- `JWT_EXPIRATION_MS` (default: `86400000`)

## Ejecucion local

```powershell
./mvnw.cmd spring-boot:run
```

## Pruebas

Las pruebas usan H2 en memoria con perfil `test`.

```powershell
./mvnw.cmd test
```

