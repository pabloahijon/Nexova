# Nexova

Proyecto de laboratorio de la asignatura Ingeniería del Software II (Grado en Ingeniería Informática, curso 2026-2027).

Nexova es una plataforma web de alquiler de alojamientos. Los propietarios publican inmuebles y gestionan su disponibilidad y sus solicitudes. Los inquilinos buscan alojamientos, reservan, simulan el pago, cancelan y guardan favoritos.

El proyecto se ha desarrollado con un proceso iterativo e incremental. Cada cambio parte de una historia de usuario o de una incidencia, se desarrolla en una rama, se revisa en una Pull Request y se integra en main. A lo largo del curso se han incorporado pruebas automatizadas, análisis de calidad con SonarQube y tres hitos de uso supervisado de IA agéntica.

## Índice

1. [Equipo](#equipo)
2. [Funcionalidades](#funcionalidades)
3. [Requisitos](#requisitos)
4. [Cómo ejecutar el proyecto](#cómo-ejecutar-el-proyecto)
5. [Cómo usar la aplicación](#cómo-usar-la-aplicación)
6. [Estructura del proyecto](#estructura-del-proyecto)
7. [Arquitectura y persistencia](#arquitectura-y-persistencia)
8. [Pruebas](#pruebas)
9. [Calidad](#calidad)
10. [Hitos de IA agéntica](#hitos-de-ia-agéntica)
11. [Desarrollo por sesiones](#desarrollo-por-sesiones)
12. [Gestión de configuración](#gestión-de-configuración)
13. [Planificación y seguimiento](#planificación-y-seguimiento)
14. [Documentación](#documentación)
15. [Limitaciones y deuda técnica](#limitaciones-y-deuda-técnica)
16. [Auditoría final y versión entregada](#auditoría-final-y-versión-entregada)

---

## Equipo

**Empresa:** Nexova (Grupo 05).

| Integrante | Usuario de GitHub | Responsabilidades iniciales |
|---|---|---|
| Pablo Ahijón Hormigos (portavoz) | pabloahijon | Portavoz del equipo. Repositorio y control de versiones |
| Irene Caraballo Jerez | ireenecj | Pruebas y verificación. Seguimiento de criterios de aceptación |
| Anaís Chiquito Patiño | 001-anais | Gestión de configuración. Coordinación y seguimiento del proyecto |
| Hugo Fernández Blanco | HugoFdez3-creator | Gestión del producto. Requisitos y backlog |
| Ronald Denis Pilataxi Lema | RD1012 | Requisitos y backlog. Repositorio y control de versiones |

Las responsabilidades se definieron al inicio del proyecto. Durante el desarrollo todos los integrantes han implementado funcionalidades, pruebas y documentación, y han revisado Pull Requests de otros compañeros.

---

## Funcionalidades

Todas las historias de usuario están implementadas, integradas en main y cerradas en GitHub.

| Historia de usuario | Issue | Pull Requests | Sprint |
|---|---|---|---|
| HU-01. Preparar la estructura inicial del proyecto | #1 | Commits iniciales del repositorio | 1 |
| HU-13. Organizar la documentación del proyecto | #13 | PR #14 | 1 |
| HU-04. Publicar un inmueble | #4 | PR #16, #17 y #18 | 2 |
| HU-05. Consultar inmuebles | #5 | PR #19 y #21 | 2 |
| HU-02. Registrar usuarios | #2 | PR #24 y #25 | 3 |
| HU-03. Consultar usuarios registrados | #3 | PR #26 | 3 |
| HU-14. Inicio y cierre de sesión y roles (inquilino y propietario) | #27 | PR #28 | 3 |
| HU-06. Gestionar la disponibilidad de un inmueble | #6 | PR #34 | 4 |
| HU-07. Buscar alojamientos según criterios básicos | #7 | PR #35 | 4 |
| HU-08. Buscar alojamientos disponibles para unas fechas | #8 | PR #37 | 4 |
| HU-09. Crear reserva | #9 | PR #38 | 5 |
| HU-10. Gestionar solicitudes de reserva | #10 | PR #39 | 5 |
| HU-11. Simular el pago de una reserva | #11 | PR #40 | 5 |
| HU-12. Cancelar reserva | #12 | PR #40 | 5 |
| HU-15. Guardar alojamientos en favoritos | #41 | PR #42 | 5 |

Resumen de lo que permite la aplicación:

- Registro de usuarios con rol de inquilino o propietario, inicio y cierre de sesión.
- Publicación de inmuebles por parte de los propietarios, con tipo, capacidad, precio, servicios, reserva inmediata y política de cancelación.
- Consulta del listado y del detalle de los inmuebles.
- Gestión de la disponibilidad: el propietario bloquea periodos en los que el inmueble no se puede reservar.
- Búsqueda por ciudad, fechas, huéspedes, tipo, precio, servicios y reserva inmediata.
- Reservas: el inquilino solicita una reserva y el propietario la confirma o la rechaza. Con reserva inmediata queda confirmada directamente.
- Simulación del pago de una reserva confirmada.
- Cancelación con reembolso según la política del alojamiento (flexible, moderada o estricta).
- Lista de favoritos de cada usuario.

---

## Requisitos

- **Java 17 o superior.** El proyecto está configurado para Java 17 y también se ha ejecutado con Java 21.
- **Git**, para clonar el repositorio.
- **Maven no es necesario.** El proyecto incluye Maven Wrapper (`mvnw` y `mvnw.cmd`), que descarga la versión correcta la primera vez.
- **Conexión a internet** en la primera ejecución, para descargar Maven y las dependencias.
- **Para el análisis de SonarQube:** conexión a la VPN de la UCLM y un token personal del servidor de la asignatura.

Se puede abrir con cualquier IDE para Java. El equipo ha trabajado con Visual Studio Code y su extensión de Java.

---

## Cómo ejecutar el proyecto

### 1. Obtener el código

```bash
git clone https://github.com/pabloahijon/Nexova.git
cd Nexova
git checkout main
```

En Linux o macOS puede ser necesario dar permiso de ejecución al wrapper la primera vez:

```bash
chmod +x mvnw
```

### 2. Comandos principales

| Acción | Windows | Linux / macOS |
|---|---|---|
| Compilar, ejecutar las pruebas y generar la cobertura | `.\mvnw.cmd clean verify` | `./mvnw clean verify` |
| Ejecutar solo las pruebas | `.\mvnw.cmd test` | `./mvnw test` |
| Ejecutar una clase de pruebas | `.\mvnw.cmd -Dtest=PropertyServiceTest test` | `./mvnw -Dtest=PropertyServiceTest test` |
| Arrancar la aplicación | `.\mvnw.cmd spring-boot:run` | `./mvnw spring-boot:run` |
| Generar el paquete | `.\mvnw.cmd package` | `./mvnw package` |

Para parar la aplicación, pulsar `Ctrl+C` en la terminal donde se arrancó. Como la base de datos está en memoria, los datos se pierden al pararla.

El resultado esperado de `clean verify` es `Tests run: 96, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`.

### 3. Acceder a la aplicación

Con la aplicación arrancada:

| Recurso | Dirección |
|---|---|
| Aplicación | http://localhost:8080 |
| Consola de H2 | http://localhost:8080/h2-console |
| Informe de cobertura de JaCoCo (tras `verify`) | `target/site/jacoco/index.html` |

Datos de conexión de la consola H2:

- **URL JDBC:** `jdbc:h2:mem:rentaldb;DB_CLOSE_ON_EXIT=FALSE`
- **Usuario:** `sa`
- **Contraseña:** vacía

### 4. Análisis de SonarQube

El análisis se lanza contra el servidor de la asignatura, que solo es accesible desde la red de la UCLM o con su VPN. La dirección del servidor y la clave del proyecto ya están en el `pom.xml`. Solo hay que indicar el token personal:

```powershell
# Windows
.\mvnw.cmd clean verify sonar:sonar "-Dsonar.token=TU_TOKEN"
```

```bash
# Linux / macOS
./mvnw clean verify sonar:sonar -Dsonar.token=TU_TOKEN
```

`clean verify` debe ir en el mismo comando. Así SonarQube recibe el informe de JaCoCo y muestra la cobertura. El token no se guarda en el repositorio.

Los resultados se consultan en http://172.20.48.132:9000/dashboard?id=Nexova.

---

## Cómo usar la aplicación

La base de datos está en memoria y empieza vacía en cada arranque. Para probar el flujo completo hacen falta dos usuarios, uno de cada rol.

**Como propietario:**

1. Registrarse en "Registrarse" eligiendo el rol Propietario e iniciar sesión.
2. En "Mis propiedades", pulsar "+ Publicar alojamiento" y rellenar el formulario.
3. Desde "Mis propiedades", bloquear periodos de disponibilidad si se quiere.
4. En "Solicitudes", confirmar o rechazar las reservas recibidas.

**Como inquilino:**

1. Registrarse con el rol Inquilino e iniciar sesión.
2. En "Alojamientos", buscar con los filtros y abrir el detalle de un inmueble.
3. Reservar indicando las fechas y los huéspedes.
4. En "Mis reservas", pagar una reserva confirmada o cancelarla.
5. Añadir o quitar alojamientos de "Favoritos".

Sin iniciar sesión se pueden consultar y buscar alojamientos. Publicar inmuebles y gestionar la disponibilidad y las solicitudes requiere el rol de propietario.

---

## Estructura del proyecto

```text
Nexova/
├── pom.xml                      Configuración de Maven, JaCoCo y SonarQube
├── mvnw, mvnw.cmd, .mvn/        Maven Wrapper
├── README.md                    Este documento
├── AGENTS.md                    Instrucciones y skills para los agentes de IA
├── AI_USAGE.md                  Declaración del uso de IA durante el proyecto
├── docs/
│   ├── technical/               Base técnica, dependencias y ejecución
│   ├── diagrams/                Modelo de dominio, arquitectura y estados de una reserva
│   ├── decisions/               Decisiones técnicas del proyecto
│   ├── ai/                      Fichas de los hitos AI-01, AI-02 y AI-03
│   ├── testing/                 Plan de pruebas (TEST_PLAN.md)
│   ├── quality/                 Plan de calidad y registro de incidencias
│   ├── retrospective/           Retrospectiva del equipo
│   └── evidences/               Capturas de evidencias por sesión (s6 a s10)
└── src/
    ├── main/java/es/uclm/rentalplatform/
    │   ├── config/              Seguridad (Spring Security)
    │   ├── domain/              Entidades JPA y enumerados
    │   ├── repository/          Repositorios de Spring Data JPA
    │   ├── service/             Lógica de negocio y validaciones
    │   └── web/                 Controladores MVC
    ├── main/resources/
    │   ├── application.properties
    │   ├── templates/           Vistas Thymeleaf
    │   └── static/css/          Hojas de estilo
    └── test/java/es/uclm/rentalplatform/
        ├── PropertyPublicationTests.java   Pruebas de integración
        ├── domain/              Pruebas de la política de cancelación
        ├── service/             Pruebas unitarias de los servicios
        └── web/                 Pruebas de los controladores
```

### Tecnologías

| Tecnología | Uso |
|---|---|
| Java 17 | Lenguaje principal |
| Spring Boot 4.1.1 | Framework de la aplicación |
| Spring MVC y Thymeleaf | Controladores y vistas HTML |
| Spring Data JPA y H2 | Persistencia en una base de datos en memoria |
| Spring Security | Inicio de sesión y roles |
| JUnit 5 y Mockito | Pruebas automatizadas |
| Maven, Maven Wrapper y Surefire | Construcción y ejecución de las pruebas |
| JaCoCo 0.8.12 | Cobertura de las pruebas |
| SonarQube | Análisis de la calidad del código |
| Git y GitHub | Control de versiones, Issues, Pull Requests, Projects y Milestones |

---

## Arquitectura y persistencia

La aplicación sigue una arquitectura por capas:

```text
Vista (Thymeleaf) → Controller → Service → Repository → Entity → Base de datos (H2)
```

- **Controladores (`web`):** reciben las peticiones y deciden qué vista devolver. No contienen reglas de negocio.
- **Servicios (`service`):** validan los datos y aplican las reglas de negocio.
- **Repositorios (`repository`):** acceden a los datos mediante Spring Data JPA.
- **Entidades (`domain`):** representan el estado persistente del dominio.

El modelo de dominio, con las entidades, sus relaciones y los estados de una reserva, está en [docs/diagrams](docs/diagrams/README.md). Las decisiones técnicas y sus motivos están en [docs/decisions](docs/decisions/README.md).

### Persistencia de datos

La persistencia se implementa con Spring Data JPA sobre una base de datos H2 en memoria, siguiendo la configuración de laboratorio de la Sesión 4.

| Entidad | Repositorio | Qué guarda |
|---|---|---|
| `User` | `UserRepository` | Usuarios, con su correo, contraseña cifrada y rol |
| `Property` | `PropertyRepository` | Inmuebles, asociados a su propietario |
| `AvailabilityPeriod` | `AvailabilityPeriodRepository` | Periodos bloqueados de cada inmueble |
| `Reservation` | `ReservationRepository` | Reservas, asociadas a un inquilino y a un inmueble |
| `Favorite` | `FavoriteRepository` | Alojamientos favoritos de cada usuario |

Configuración (`src/main/resources/application.properties`):

- Base de datos `jdbc:h2:mem:rentaldb`.
- `spring.jpa.hibernate.ddl-auto=update`: Hibernate crea las tablas a partir de las entidades.
- Consola de H2 activada para comprobar los datos.

Los datos se guardan y se recuperan mediante JPA mientras la aplicación está en ejecución, y se pierden al reiniciarla. Es una decisión consciente del equipo, registrada en la ficha AI-01: el agente propuso guardar la base de datos en un archivo y se rechazó, porque el alcance del laboratorio es comprobar la persistencia con JPA y la consola H2 durante la ejecución. Para un entorno real habría que sustituir H2 por un gestor de base de datos externo.

---

## Pruebas

El proyecto cuenta con **96 pruebas automatizadas**, todas superadas.

| Tipo | Clases | Qué protegen |
|---|---|---|
| Integración | `PropertyPublicationTests` | Guardado y recuperación de inmuebles con JPA y H2, y publicación desde el formulario web |
| Unitarias de servicios | `PropertyServiceTest`, `PropertySearchTest`, `AvailabilityServiceTest`, `ReservationServiceTest`, `UserServiceTest`, `WishlistServiceTest` | Validaciones, búsqueda, disponibilidad, reservas, pagos, cancelaciones, registro de usuarios y favoritos |
| Unitarias de dominio | `CancellationPolicyTest` | Cálculo del reembolso según la política de cancelación |
| Controladores | `ReservationControllerTest`, `WishlistControllerTest` | Mensajes, redirecciones y errores de reservas y favoritos |

- **Cobertura global en SonarQube:** 72,9 % (líneas 76,8 %, condiciones 63,3 %).
- **Cobertura del código nuevo:** 81,1 %.

La estrategia, los casos de prueba (CP-01 a CP-55), las particiones de equivalencia, los valores límite y el historial de ejecuciones están en el [Plan de pruebas](docs/testing/TEST_PLAN.md).

---

## Calidad

Estado del último análisis de SonarQube, del 22/12/2026:

| Indicador | Valor |
|---|---|
| Quality Gate (Software&Solutions) | **PASSED** |
| Incidencias en el código nuevo | 0 |
| Bugs, vulnerabilidades y Security Hotspots | 0 |
| Calificaciones de seguridad, fiabilidad y mantenibilidad | A |
| Code Smells | 12, registrados como deuda técnica |
| Deuda técnica estimada | 1 h 22 min (ratio 0,2 %) |
| Duplicaciones | 0,0 % |

Evolución principal:

- **S8:** línea base de calidad e intervención sobre INC-01 (complejidad cognitiva de la búsqueda).
- **S9:** intervención sobre INC-09, el único Security Hotspot (expresión regular del correo).
- **Revisión previa a la entrega:** se pasó de 39 incidencias, 64,9 % de cobertura y Quality Gate FAILED a 12 incidencias, 72,9 % de cobertura y Quality Gate PASSED.

El detalle está en el [Plan de calidad](docs/quality/QUALITY_PLAN.md) y en el [Registro de incidencias](docs/quality/QUALITY_ISSUES.md) (INC-01 a INC-17).

---

## Hitos de IA agéntica

En los tres hitos el equipo definió primero un plan humano, pidió al agente un análisis o una propuesta, revisó la respuesta, aceptó o rechazó cada cambio y lo verificó antes de integrarlo.

| Hito | Problema de partida | Decisión principal | Cambio | Verificación | Ficha | Pull Requests | Evidencias |
|---|---|---|---|---|---|---|---|
| Hito 1. Desarrollo funcional | Issue #4, HU-04: publicar un inmueble de forma persistente | Implementar el flujo completo por capas. Se rechazó guardar H2 en archivo y añadir funcionalidades fuera de la issue | Entidad, repositorio, servicio, controlador y vista de inmuebles, con validaciones | `verify` y pruebas de integración con JPA y H2 | [AI-01](docs/ai/AI-01-hito-funcional.md) | #16, #17 y #18 | Ficha AI-01 |
| Hito 2. Pruebas y verificación | Caso CP-04: rechazar títulos formados solo por espacios | La prueba propuesta por la IA no comprobaba que el inmueble no se guardara. El equipo añadió esa comprobación con Mockito | Prueba `rechazarTituloConEspacios` mejorada y fallo provocado para comprobar que la prueba lo detecta | Maven, Surefire y JaCoCo | [AI-02](docs/ai/AI-02-hito-pruebas-verificacion.md) | #22, #32 y #33 | `docs/evidences/s6` y `s7` |
| Hito 3. Mantenimiento de la calidad | INC-01 (S8): complejidad cognitiva de la búsqueda. INC-09 (S9): Security Hotspot en la validación del correo | Pruebas de regresión antes de tocar el código. Cambios acotados al problema aprobado | Extracción de `validateSearchDates()`. Límite de longitud y nueva expresión regular del correo | Pruebas de regresión y SonarQube antes y después | [AI-03](docs/ai/AI-03-hito-mantenimiento-calidad.md) | #36 y #43 (S8). #45 y #46 (S9) | `docs/evidences/s8` y `s9` |

El uso de la IA en todo el proyecto, incluida la revisión previa a la entrega, se declara en [AI_USAGE.md](AI_USAGE.md). Las reglas que siguen los agentes están en [AGENTS.md](AGENTS.md).

---

## Desarrollo por sesiones

| Sesión | Contenido | Resultado en el proyecto | Dónde queda reflejado |
|---|---|---|---|
| S1. Presentación y arranque | Equipo, empresa, backlog e historias de usuario | Repositorio, Project Board, Product Backlog e issues HU-01 a HU-13 | GitHub Projects e Issues, este README |
| S2. Maven y Spring Boot | Proyecto base reproducible | Proyecto Maven con Spring Boot, Maven Wrapper y página inicial (HU-01) | `pom.xml`, [docs/technical](docs/technical/README.md) |
| S3. GitHub y flujo profesional | Ramas, commits, PR y revisión | Plan de gestión de configuración y organización de la documentación (HU-13, PR #14) | Apartado [Gestión de configuración](#gestión-de-configuración), AGENTS.md |
| S4. Persistencia con Spring Data JPA | Primer flujo vertical persistente e Hito 1 | Publicación de inmuebles con JPA y H2 (HU-04, PR #16 a #18) | [AI-01](docs/ai/AI-01-hito-funcional.md), AI_USAGE.md |
| S5. Integración, calidad por diseño y entrega intermedia | Integrar, revisar y presentar el primer incremento | Consulta de inmuebles (HU-05, PR #19 y #21), primera versión del plan de calidad y defensa intermedia | [QUALITY_PLAN](docs/quality/QUALITY_PLAN.md), apartados 1 a 10 |
| S6. Pruebas con JUnit | Diseño de casos y pruebas automatizadas. Hito 2 | Plan de pruebas, pruebas de PropertyService (CP-01 a CP-07) y fallo provocado en CP-04 (PR #22) | [TEST_PLAN](docs/testing/TEST_PLAN.md), [AI-02](docs/ai/AI-02-hito-pruebas-verificacion.md), `docs/evidences/s6` |
| S7. Maven, Surefire y JaCoCo | Verificación automatizada y cobertura | Informe de JaCoCo, interpretación de la cobertura y cierre del Hito 2 (PR #32 y #33) | TEST_PLAN apartado 10, AI-02, `docs/evidences/s7` |
| S8. Sonar y gestión de la calidad | Línea base de calidad e inicio del Hito 3 | Configuración de SonarQube, registro de incidencias e intervención sobre INC-01 (PR #36 y #43) | QUALITY_PLAN apartados 11 a 15, [QUALITY_ISSUES](docs/quality/QUALITY_ISSUES.md), AI-03, `docs/evidences/s8` |
| S9. Calidad, evolución y refactorización | Mantenimiento con pruebas de regresión | Intervención sobre INC-09 y corrección de INC-10 (PR #44, #45 y #46) | QUALITY_PLAN apartado 16, AI-03 apartado 14, TEST_PLAN apartado 10.5, `docs/evidences/s9` |
| Revisión previa a la entrega | Dejar el proyecto estable y verificado | Pruebas de reservas, disponibilidad, cancelación, favoritos y controladores. Corrección de incidencias del código nuevo. Quality Gate superado. Separación de publicar y buscar (PR #47 a #55) | QUALITY_PLAN apartados 17 a 19, TEST_PLAN, AI_USAGE.md |
| S10. Auditoría, retrospectiva y cierre | Comprobar que el proyecto se recupera, se entiende y se puede defender | Auditoría en un clon limpio (96 pruebas y Quality Gate PASSED), corrección de INC-17, issue #57 de deuda técnica, retrospectiva y versión `v1.0` | Apartado [Auditoría final](#auditoría-final-y-versión-entregada), QUALITY_PLAN apartado 20, [RETROSPECTIVA](docs/retrospective/RETROSPECTIVA.md), `docs/evidences/s10` |

Los sprints 3 a 5 (usuarios, disponibilidad y búsquedas, reservas y pagos) se desarrollaron en paralelo a las sesiones de pruebas y calidad.

---

## Gestión de configuración

### Rama principal

La rama principal es `main`. Contiene siempre la última versión estable e integrada. No se hacen cambios directamente sobre ella.

### Ramas

Las ramas siguen el formato `<tipo>/<descripcion-corta>`, a ser posible con el número de la issue:

| Tipo | Uso | Ejemplo |
|---|---|---|
| `feat/` o `feature/` | Nueva funcionalidad | `feat/7-search-accommodations-criteria` |
| `fix/` | Corrección de un defecto | `fix/separar-publicar-buscar` |
| `test/` | Pruebas | `test/cobertura-controladores` |
| `quality/` | Intervenciones de calidad | `quality/sesion9-mantenimiento-calidad` |
| `docs/` | Documentación | `docs/documentacion-final` |

Algunas ramas creadas al principio del proyecto no siguen la convención. Se aplicó a partir de su definición.

### Commits

Los mensajes de commit siguen el formato convencional en español y en infinitivo, por ejemplo `fix: mostrar el formulario cuando la publicación tiene errores` o `test: añadir pruebas del controlador de reservas`. Prefijos utilizados: `feat`, `fix`, `test`, `refactor`, `docs` y `style`.

### Flujo de trabajo

```text
Issue → Rama → Commits → Push → Pull Request → Revisión → Merge → Done
```

1. Se selecciona una issue del backlog o una incidencia del registro de calidad.
2. Se crea una rama desde `main` actualizada.
3. Se hacen los cambios y se comprueba `clean verify` en local.
4. Se abre una Pull Request hacia `main`.
5. Otro integrante revisa los cambios y deja su revisión en GitHub.
6. Se integra en `main` y se actualiza el estado en GitHub Projects.

### Revisión de Pull Requests

Antes de integrar se comprueba que:

- Los cambios corresponden al alcance de la issue o de la incidencia.
- Se cumplen los criterios de aceptación.
- Se mantiene la arquitectura por capas.
- El proyecto compila y las pruebas pasan.
- No hay cambios innecesarios, secretos ni archivos generados.
- La documentación afectada está actualizada.

Como norma, cada Pull Request la revisa e integra un integrante distinto del autor de sus commits. Esta norma se definió durante el proyecto y no todas las PR anteriores tienen una revisión formal registrada.

### Protección de main

Son acuerdos de trabajo del equipo, no reglas técnicas configuradas en GitHub:

- No se hace push directo a `main`.
- Todo cambio relevante tiene una issue o una incidencia asociada.
- Los cambios se integran mediante Pull Request revisada.

### Archivos excluidos

El `.gitignore` excluye los archivos generados y locales: `target/`, `*.log`, `.env`, `.vscode/` y los paquetes compilados. La carpeta `target/` se dejó de versionar en la PR #29.

### Conflictos

Los conflictos se resuelven entre los integrantes implicados, conservando la solución correcta y comprobando después que el proyecto compila y las pruebas pasan. Un ejemplo es la PR #51, que resolvió la duplicación de los paquetes `Web` y `web`.

---

## Planificación y seguimiento

### Metodología

- Product Backlog con historias de usuario registradas como issues.
- Cinco sprints organizados con Milestones de GitHub.
- Seguimiento en GitHub Projects con los estados Backlog, Ready, In progress, In review y Done.
- Desarrollo en ramas independientes y revisión mediante Pull Requests.
- Uso supervisado de herramientas de IA.

### Sprints

| Sprint | Objetivo | Historias de usuario | Estado |
|---|---|---|---|
| 1. Base técnica | Repositorio, proyecto Maven y documentación inicial | HU-01 y HU-13 | Completado |
| 2. Gestión de inmuebles | Publicar y consultar inmuebles | HU-04 y HU-05 | Completado |
| 3. Gestión de usuarios | Registro, consulta, inicio de sesión y roles | HU-02, HU-03 y HU-14 | Completado |
| 4. Disponibilidad y búsquedas | Bloquear fechas y buscar alojamientos | HU-06, HU-07 y HU-08 | Completado |
| 5. Reservas y pagos | Reservar, gestionar solicitudes, pagar, cancelar y favoritos | HU-09, HU-10, HU-11, HU-12 y HU-15 | Completado |

### Criterio de finalización

Una historia de usuario se considera completada cuando:

1. La funcionalidad acordada está implementada.
2. Se han comprobado sus criterios de aceptación.
3. Se han ejecutado las pruebas correspondientes.
4. Los cambios se han revisado en una Pull Request.
5. Está integrada en `main`.
6. Su estado está actualizado en GitHub Projects.

### Defensa intermedia

En la defensa intermedia se presentó la gestión de inmuebles: HU-04 (publicar, con almacenamiento mediante Spring Data JPA y H2) y HU-05 (consultar el listado y el detalle). Ambas están integradas en `main` y protegidas por las pruebas de `PropertyPublicationTests`.

---

## Documentación

| Documento | Contenido |
|---|---|
| [README.md](README.md) | Visión general, ejecución, estructura, estado y trazabilidad del proyecto |
| [AGENTS.md](AGENTS.md) | Contexto del proyecto, reglas y skills para los agentes de IA |
| [AI_USAGE.md](AI_USAGE.md) | Declaración del uso de IA en cada hito y sesión |
| [docs/technical/README.md](docs/technical/README.md) | Base técnica, dependencias, configuración y ejecución |
| [docs/diagrams/README.md](docs/diagrams/README.md) | Modelo de dominio, arquitectura por capas y estados de una reserva |
| [docs/decisions/README.md](docs/decisions/README.md) | Decisiones técnicas, con su motivo y la alternativa descartada |
| [docs/ai/AI-01-hito-funcional.md](docs/ai/AI-01-hito-funcional.md) | Hito 1: desarrollo funcional con IA agéntica |
| [docs/ai/AI-02-hito-pruebas-verificacion.md](docs/ai/AI-02-hito-pruebas-verificacion.md) | Hito 2: pruebas y verificación con IA agéntica |
| [docs/ai/AI-03-hito-mantenimiento-calidad.md](docs/ai/AI-03-hito-mantenimiento-calidad.md) | Hito 3: mantenimiento de la calidad con IA agéntica |
| [docs/testing/TEST_PLAN.md](docs/testing/TEST_PLAN.md) | Estrategia, casos de prueba, ejecuciones y cobertura |
| [docs/quality/QUALITY_PLAN.md](docs/quality/QUALITY_PLAN.md) | Objetivos de calidad, línea base, evolución, decisiones y deuda técnica |
| [docs/quality/QUALITY_ISSUES.md](docs/quality/QUALITY_ISSUES.md) | Registro de incidencias de calidad INC-01 a INC-17 |
| [docs/retrospective/RETROSPECTIVA.md](docs/retrospective/RETROSPECTIVA.md) | Retrospectiva del equipo: qué mantener, mejorar y evitar |
| `docs/evidences/` | Capturas de Maven, JaCoCo, SonarQube y del uso de la IA, organizadas por sesión |

---

## Limitaciones y deuda técnica

### Limitaciones conocidas

- **Base de datos en memoria:** los datos se pierden al reiniciar la aplicación (ver [Persistencia de datos](#persistencia-de-datos)).
- **Pagos simulados:** no se conecta con ninguna pasarela de pago real.
- **SonarQube no se ejecuta automáticamente:** no hay integración continua. El análisis se lanza a mano y requiere la VPN de la UCLM.
- **Cobertura desigual:** AvailabilityController, UserController y NexovaUserDetailsService tienen menos cobertura que el resto.
- **Sin pruebas de integración de la disponibilidad:** las consultas de disponibilidad se prueban con repositorios simulados, no contra la base de datos.

### Deuda técnica aceptada

Quedan 12 Code Smells en código anterior al periodo de código nuevo. No afectan al Quality Gate y se aceptan de forma consciente para no introducir cambios de última hora sin tiempo para revisarlos. Están registrados en la issue abierta [#57](https://github.com/pabloahijon/Nexova/issues/57).

| Incidencia | Qué es | Severidad | Esfuerzo estimado |
|---|---|---|---:|
| INC-14 | Complejidad de `PropertyService.save()` | Critical | 27 min |
| INC-03 | Literal `"error"` repetido en `AvailabilityController` | Critical | 8 min |
| INC-07 | Pruebas de `PropertyServiceTest` que podrían parametrizarse | Major | 10 min |
| INC-15 | Ocho incidencias menores de estilo | Minor | 35 min aprox. |

La primera a tratar sería INC-14, con el mismo proceso del Hito 3: diagnóstico humano, análisis del agente, plan aprobado, pruebas de regresión previas y comparación en SonarQube. El detalle está en el apartado 19 del [Plan de calidad](docs/quality/QUALITY_PLAN.md).

---

## Auditoría final y versión entregada

La auditoría final se hizo el 22/12/2026, como lo haría una persona ajena al equipo: clonar el repositorio en una carpeta vacía, leer el README y ejecutar el build, las pruebas y el análisis.

| Comprobación | Resultado |
|---|---|
| Commit auditado | `86315d8` (main) |
| `clean verify` desde el clon limpio | 96 pruebas, 0 fallos, BUILD SUCCESS |
| SonarQube | Quality Gate PASSED, 72,9 % de cobertura global y 81,1 % en el código nuevo |
| Secretos y archivos temporales | Ninguno versionado |
| Hallazgo | Faltaba la versión del plugin de SonarQube en el `pom.xml` (INC-17). Corregido |

Evidencias en `docs/evidences/s10` y detalle en el apartado 20 del [Plan de calidad](docs/quality/QUALITY_PLAN.md).

**Versión entregada:** etiqueta [`v1.0`](https://github.com/pabloahijon/Nexova/releases/tag/v1.0) sobre `main`. Incluye las 15 historias de usuario, las 96 pruebas, los tres hitos de IA agéntica y la documentación final.

La retrospectiva del equipo está en [docs/retrospective/RETROSPECTIVA.md](docs/retrospective/RETROSPECTIVA.md).
