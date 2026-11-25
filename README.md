# wim100-backend

Microservicio REST del programa **WIM 100** de DYM Cyber. Guarda las
postulaciones en MySQL y atiende a la aplicación Android `WIM100V2`.

> MVP académico de DSY1105 (Duoc UC). Todos los datos son ficticios.

## Tecnologías

Spring Boot 3.4 · Java 17 · Spring Data JPA · MySQL 8 · Bean Validation · BCrypt

## Arquitectura

```
controller  →  service  →  repository  →  MySQL
   DTO          reglas       JPA
```

| Paquete | Responsabilidad |
|---|---|
| `model` | Entidades JPA y enums (`Postulante`, `Usuario`, `EtapaPostulacion`, `PerfilUsuario`) |
| `repository` | Interfaces `JpaRepository`, sin SQL escrito a mano |
| `dto` | Lo que entra y sale por la API, con sus validaciones |
| `service` | Reglas de negocio: correo único, cambio de etapa, login |
| `controller` | Endpoints REST |
| `exception` | Errores propios y manejador global |
| `config` | Bean de BCrypt y datos de prueba |

## Endpoints

| Método | Ruta | Uso | Respuestas |
|---|---|---|---|
| GET | `/api/postulantes` | Listar todas | 200 |
| GET | `/api/postulantes/{id}` | Ver una | 200 · 404 |
| GET | `/api/postulantes/etapa/{etapa}` | Filtrar por etapa | 200 |
| POST | `/api/postulantes` | Registrar | 201 · 400 · 409 |
| PUT | `/api/postulantes/{id}` | Editar | 200 · 400 · 404 · 409 |
| PATCH | `/api/postulantes/{id}/etapa` | Cambiar etapa | 200 · 400 · 404 |
| DELETE | `/api/postulantes/{id}` | Eliminar | 204 · 404 |
| POST | `/api/auth/login` | Iniciar sesión | 200 · 401 |

Etapas válidas: `RECIBIDA`, `EN_REVISION`, `EVALUADA`, `SELECCIONADA`, `DESCARTADA`.
Son las mismas que usa la app, porque viajan como texto en el JSON.

## Reglas de negocio

- El correo es único y debe ser de un dominio de prueba: `ejemplo.cl`,
  `example.com` o `test.cl`.
- El perfil profesional debe ser un enlace `https` de LinkedIn.
- La síntesis tiene entre 30 y 500 caracteres.
- Las validaciones se repiten en el servidor aunque la app ya las aplique: el
  servidor nunca confía en el cliente.
- Las contraseñas se guardan cifradas con BCrypt, nunca en texto plano.

## Cómo ejecutar

1. Levantar **MySQL 8**. No hace falta crear la base ni las tablas: Hibernate
   las crea solas. Con Docker:

   ```
   docker run --name wim100-mysql -e MYSQL_ROOT_PASSWORD=wim2026 \
       -p 3307:3306 -d mysql:8
   ```

   Esperar a que `docker logs wim100-mysql` diga `ready for connections`.

2. Si usas otro MySQL, ajustar el puerto, el usuario y la contraseña en
   `src/main/resources/application.properties`.

3. Abrir el `pom.xml` con IntelliJ (*Open as Project*) y ejecutar
   `Wim100BackendApplication`.

4. El servidor queda en `http://localhost:8090`. Al arrancar imprime:

   ```
   Tomcat started on port 8090
   Usuarios de prueba creados: evaluadora / direccion (clave wim2026)
   Postulantes de prueba cargadas: 6
   ```

La contraseña está en texto plano en `application.properties` porque es un
contenedor local de desarrollo, desechable. En un despliegue real iría en una
variable de entorno.

## Quién lo consume

La aplicación Android <https://github.com/aguboeri/WIM100V2> llama a estos
endpoints con Retrofit. Desde el emulador la URL base es
`http://10.0.2.2:8090/`, porque `10.0.2.2` es la dirección con que el emulador
alcanza el `localhost` del PC.

## Datos de prueba

Al arrancar, si las tablas están vacías, se cargan 6 postulantes ficticias y
dos usuarios:

| Usuario | Clave | Perfil |
|---|---|---|
| `evaluadora` | `wim2026` | EVALUADORA |
| `direccion` | `wim2026` | DIRECCION |

## Probar con Postman

```
POST http://localhost:8090/api/auth/login
{ "usuario": "evaluadora", "clave": "wim2026" }

POST http://localhost:8090/api/postulantes
{
  "nombre": "Ana Perez",
  "correo": "ana.perez@ejemplo.cl",
  "telefono": "+56 9 1234 5678",
  "especialidad": "Seguridad ofensiva",
  "aniosTrayectoria": 5,
  "sintesis": "Resumen ficticio de al menos treinta caracteres para la prueba.",
  "perfilWeb": "https://www.linkedin.com/in/ana-perez-ficticia",
  "registradaPor": "Paula Lagos"
}
```

## Integrantes

| Nombre | GitHub |
|---|---|
| Agustín Boeri | aguboeri |
| Danae Aliante | danaealiante |
