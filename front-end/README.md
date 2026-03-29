# Frontend (Seguridad y calidad)

Aplicación Spring Boot con **Thymeleaf** y **Spring Security**. El login valida credenciales contra el **backend** (`POST /login` del API) y guarda el **JWT** en sesión HTTP para que el BFF (`/api/...`) reenvíe las peticiones autenticadas al backend.

## Usuarios y contraseñas (validación)

Deben coincidir con los usuarios del backend (`UserDataInitializer` en `back-end`):

| Usuario     | Contraseña     |
|------------|----------------|
| `admin`    | `Admin123!`    |
| `operador1`| `Operador123!` |
| `operador2`| `Operador123!` |

## URLs y seguridad

- **Públicas:** inicio (`/`, `/home`), login (`GET/POST` vía `/login` y `POST /perform-login`), **catálogo y búsqueda de mascotas** (`GET /pets` y `GET /api/pets`, `/api/pets/available`, `/api/pets/search`, etc.).
- **Privadas (requieren sesión iniciada):** alta de mascota (`/pets/new`), pacientes, citas y operaciones de API que modifican datos según `WebSecurityConfig`.

## Configuración

- `backend.base-url` en `application.properties` (por defecto `http://localhost:8081`).
- En Docker, variable `BACKEND_URL` (ver `docker-compose.yml` en la raíz del repositorio).

## Ejecución local

Con el backend en el puerto 8081:

```bash
./mvnw spring-boot:run
```

Puerto por defecto del frontend: **8080**.
