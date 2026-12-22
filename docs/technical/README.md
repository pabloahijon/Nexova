# Base técnica de Nexova

Este documento recoge la base técnica del proyecto: versiones, dependencias, configuración y comandos. La visión general del proyecto está en el [README principal](../../README.md).

## Versiones

| Elemento | Versión |
|---|---|
| Java | 17 (también probado con Java 21) |
| Spring Boot | 4.1.1 |
| Maven | 3.9.16, mediante Maven Wrapper |
| JaCoCo | 0.8.12 |
| Artefacto | `es.uclm:rentalplatform:0.0.1-SNAPSHOT` |

## Dependencias principales

| Dependencia | Ámbito | Para qué se usa |
|---|---|---|
| `spring-boot-starter-webmvc` | Compilación | Controladores y gestión de peticiones HTTP con Spring MVC |
| `spring-boot-starter-thymeleaf` | Compilación | Generación de las vistas HTML |
| `spring-boot-starter-data-jpa` | Compilación | Entidades, repositorios y acceso a datos con JPA e Hibernate |
| `spring-boot-starter-security` | Compilación | Inicio de sesión, cifrado de contraseñas y roles |
| `h2` | Ejecución | Base de datos en memoria |
| `spring-boot-h2console` | Ejecución | Consola web de H2 |
| `spring-boot-starter-webmvc-test` | Pruebas | JUnit 5, Mockito y MockMvc |
| `spring-boot-starter-thymeleaf-test` | Pruebas | Pruebas de las vistas |

## Plugins de Maven

| Plugin | Para qué se usa |
|---|---|
| `spring-boot-maven-plugin` | Arrancar la aplicación y generar el paquete ejecutable |
| `jacoco-maven-plugin` | Medir la cobertura y generar `target/site/jacoco/jacoco.xml` durante `verify` |
| `sonar-maven-plugin` | Enviar el análisis al servidor de SonarQube |

La configuración de SonarQube está en las propiedades del `pom.xml`: clave del proyecto `Nexova`, servidor `http://172.20.48.132:9000` y ruta del informe de JaCoCo. El token no se guarda en el repositorio.

## Configuración de la aplicación

Archivo `src/main/resources/application.properties`:

| Propiedad | Valor | Motivo |
|---|---|---|
| `spring.datasource.url` | `jdbc:h2:mem:rentaldb;DB_CLOSE_ON_EXIT=FALSE` | Base de datos de laboratorio en memoria |
| `spring.datasource.username` | `sa` | Usuario por defecto de H2 |
| `spring.h2.console.enabled` | `true` | Comprobar los datos desde el navegador |
| `spring.jpa.hibernate.ddl-auto` | `update` | Crear las tablas a partir de las entidades |
| `spring.jpa.show-sql` | `true` | Ver en consola las consultas SQL generadas |

H2 en memoria es una configuración de desarrollo. No es adecuada para producción, donde habría que usar un gestor de base de datos externo.

## Seguridad

La configuración está en `config/SecurityConfig.java`:

- Sin iniciar sesión se puede acceder a la página de inicio, al registro, al inicio de sesión, al listado y al detalle de los inmuebles y a la consola de H2.
- Publicar inmuebles (`POST /properties`) y todas las rutas `/owner/**` requieren el rol `OWNER`.
- El resto de rutas requieren haber iniciado sesión.
- Las contraseñas se guardan cifradas con el `PasswordEncoder` de Spring Security.

## Construcción y ejecución

| Acción | Windows | Linux / macOS |
|---|---|---|
| Limpiar | `.\mvnw.cmd clean` | `./mvnw clean` |
| Ejecutar las pruebas | `.\mvnw.cmd test` | `./mvnw test` |
| Verificación completa | `.\mvnw.cmd clean verify` | `./mvnw clean verify` |
| Generar el paquete | `.\mvnw.cmd package` | `./mvnw package` |
| Arrancar la aplicación | `.\mvnw.cmd spring-boot:run` | `./mvnw spring-boot:run` |
| Análisis de SonarQube | `.\mvnw.cmd clean verify sonar:sonar "-Dsonar.token=TU_TOKEN"` | `./mvnw clean verify sonar:sonar -Dsonar.token=TU_TOKEN` |

En Linux o macOS, si el wrapper no tiene permiso de ejecución: `chmod +x mvnw`.

Con la aplicación arrancada:

- Aplicación: http://localhost:8080
- Consola de H2: http://localhost:8080/h2-console

Para parar la aplicación, pulsar `Ctrl+C` en la terminal. Los datos de H2 se pierden al pararla.

## Estructura del código

| Paquete | Contenido |
|---|---|
| `config` | `SecurityConfig` |
| `domain` | Entidades `User`, `Property`, `AvailabilityPeriod`, `Reservation` y `Favorite`, y enumerados `Role`, `Amenity`, `CancellationPolicy`, `PaymentMethod` y `ReservationStatus` |
| `repository` | Un repositorio de Spring Data JPA por entidad |
| `service` | `UserService`, `PropertyService`, `PropertySearch`, `AvailabilityService`, `ReservationService`, `WishlistService` y `NexovaUserDetailsService` |
| `web` | Controladores de inicio, autenticación, usuarios, inmuebles, disponibilidad, reservas y favoritos, y `GlobalModelAdvice` |

Cada paquete tiene un `package-info.java` que describe su responsabilidad.

El modelo de dominio y la arquitectura están en [docs/diagrams](../diagrams/README.md), y las decisiones técnicas en [docs/decisions](../decisions/README.md).
