# Colección Postman — Backend CDY2203

## Importar

1. Abre **Postman** → **Import** → elige `CDY2203_Backend.postman_collection.json`.
2. Si ya tenías una versión vieja de la colección, **vuelve a importar** el JSON (o borra la colección antigua e importa de nuevo) para tener los scripts que actualizan `patientId`.
3. Levanta el stack: `docker compose up --build` (backend en **8081**). El backend crea **2 pacientes de demo** si la tabla de pacientes está vacía y **1 cita de demo** si hay pacientes y la tabla de citas está vacía.

## Variables de la colección

| Variable        | Valor por defecto        | Uso |
|----------------|--------------------------|-----|
| `baseUrl`      | `http://localhost:8081`  | API backend |
| `jwt`          | *(vacío)*                | Se rellena solo al hacer login (200) |
| `patientId`    | `1`                      | Cambia al `id` real del paciente (tras crear o listar) |
| `appointmentId`| `1`                      | Cambia al `id` real de la cita |

## Orden sugerido (pauta ítems 1–3)

1. **1-Login:** ejecuta **Login admin**, **Login operador1** y **Login operador2** (cada uno debe dar **200** y el cuerpo es el token JWT). El script de pruebas guarda el token en `jwt`.
2. **2-Pacientes:**  
   - Opcional: **POST crear paciente** y copia el `id` devuelto a la variable `patientId`.  
   - **GET listar**, **GET por id**, **PUT actualizar** (4 acciones).
3. **3-Citas:**  
   - `patientId` debe existir en BD.  
   - **POST crear cita** y actualiza `appointmentId` con el `id` creado si hace falta.  
   - **GET listar**, **GET por id**, **PUT actualizar** (4 acciones).

## Credenciales (mismo backend / README)

- `admin` / `Admin123!`  
- `operador1`, `operador2` / `Operador123!`

## Nota

Si **eliminas** un paciente que tiene citas, la BD puede impedir el borrado por integridad. La colección no incluye **DELETE** de pacientes/citas para las 4 acciones de la pauta; si tu docente pide explícitamente borrar, usa **DELETE** `/patients/{id}` o `/appointments/{id}` desde Postman manualmente.
