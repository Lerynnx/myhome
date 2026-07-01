# Instrucciones para la ejecución

## Requisitos previos

Antes de arrancar el proyecto, es necesario tener instalado lo siguiente:

- Java 8 o superior compatible con Spring Boot 2.6.7.
- Maven, o bien usar el wrapper incluido en el proyecto (`mvnw` / `mvnw.cmd`).
- MySQL o MariaDB en local.
- Un navegador web para visualizar la aplicación.
- Opcionalmente, un IDE como IntelliJ IDEA, Eclipse o VS Code.

## Preparación de la base de datos

La aplicación se conecta por defecto a una base de datos local llamada `tienda_my_home`, con el usuario `root` y contraseña vacía.

1. Inicia el servidor de MySQL o MariaDB.
2. Importa el script `sql/tienda_my_home.sql` si quieres cargar la estructura y los datos de ejemplo.
3. Si tu instalación usa otro usuario, contraseña, host o nombre de base de datos, modifica estos ficheros:
	- `src/main/resources/application.properties`
	- `src/main/resources/properties/bd.properties`
	- `src/main/resources/properties/accesobd.properties`

## Ejecutar la aplicación

Desde la carpeta raíz del proyecto, en una terminal de Windows, ejecuta:

```powershell
.\mvnw.cmd spring-boot:run
```

Si prefieres hacerlo desde el IDE, también puedes lanzar la clase principal `TiendaLauraEApplication`.

## Visualizar la web

Cuando la aplicación termine de arrancar, abre el navegador y entra en:

```text
http://localhost:8080/
```

La portada del catálogo se carga en la raíz del sitio. Si quieres ir directamente al login, usa:

```text
http://localhost:8080/login
```

## Notas útiles

- El formulario de ejemplo con todas las validaciones es el del login.
- En el registro se envía un correo al nuevo cliente y se generan contraseñas iniciales automáticamente.
- Las contraseñas de los usuarios de prueba son `1234`.
- Si tienes problemas con el correo o con la API de generación de contraseñas, revisa la conexión a Internet y la configuración del servicio de email.
- Todas las imágenes respetan los derechos de autor y no tienen copyright (imagenes extraídas de pexels y del navegador usando filtros de búsqueda).
- Contraseñas generadas con API `https://makemeapassword.ligos.net/api`