# Registro de uso de IA

Este documento recoge los usos relevantes de inteligencia artificial realizados durante el proyecto Nexova, desarrollado para la asignatura Ingeniería del Software II (curso 2026-2027).

El objetivo es documentar cómo se ha utilizado la IA como herramienta de apoyo al desarrollo, manteniendo siempre la responsabilidad y supervisión del equipo.

## Principios

- La IA puede proponer, pero el equipo decide.
- Todo cambio debe ser comprendido y revisado.
- Las propuestas deben verificarse mediante las herramientas correspondientes.
- No se integrará código generado por IA sin revisión humana.
- El equipo es responsable de las decisiones técnicas y del funcionamiento del software.
- El uso de IA debe quedar documentado para garantizar la trazabilidad del proceso.

## Hito 1 - Desarrollo funcional

### Objetivo

Utilizar IA agéntica como apoyo para mejorar la funcionalidad de publicación de inmuebles, incorporando validaciones, gestión de errores y pruebas, respetando la arquitectura existente de Nexova.

Está relacionado con la historia de usuario **HU-04 Publicar un inmueble (#4)**.

### Planificación humana previa

Antes de solicitar propuestas al agente, el equipo definió un plan de trabajo que incluía:

1. Revisar la entidad `Property` y su configuración JPA.
2. Comprobar el funcionamiento de `PropertyRepository`.
3. Revisar la lógica de publicación en `PropertyService`.
4. Comprobar el tratamiento de peticiones y errores en `PropertyController`.
5. Revisar el formulario de `properties.html`.
6. Incorporar validaciones para los campos obligatorios.
7. Mantener la arquitectura por capas.
8. Ejecutar las pruebas y verificar el funcionamiento de la aplicación.

### Propuesta inicial de la IA

El agente propuso mejorar la publicación de inmuebles mediante:

- Validación de los campos obligatorios.
- Gestión de errores en el controlador.
- Visualización de mensajes de error en Thymeleaf.
- Incorporación de pruebas de publicación y persistencia.
- Revisión de las capas de la aplicación.
- Cambio de H2 en memoria a H2 en archivo para conservar los datos entre reinicios.

### Revisión y decisiones humanas

El equipo analizó la propuesta y decidió modificarla antes de aprobar su implementación.

Las principales decisiones fueron:

- **Mantener H2 en memoria:** se rechazó el cambio a almacenamiento en archivo porque el alcance del hito contempla comprobar la persistencia durante la ejecución.
- **No incorporar `Owner`:** se decidió no ampliar el alcance con autenticación, permisos o gestión de usuarios.
- **Mantener Thymeleaf:** se conservó la tecnología utilizada para las vistas.
- **Respetar la arquitectura existente:** `Controller → Service → Repository → Entity → Base de datos`.
- **Limitar las validaciones:** se establecieron como obligatorios el título y la ciudad, sin introducir reglas adicionales no especificadas.


### Implementación y verificación

El trabajo del hito incluyó mejoras en la lógica de publicación, tratamiento de entradas inválidas, presentación de errores y pruebas de publicación y persistencia.

La verificación realizada incluyó:

- Ejecución de Maven Wrapper mediante `./mvnw verify` en el entorno correspondiente.
- Comprobación de las pruebas automatizadas.
- Prueba manual de publicación desde la interfaz web.
- Comprobación del almacenamiento y recuperación de inmuebles mediante H2.
- Revisión del cumplimiento de los criterios de aceptación.

Estas comprobaciones se realizaron satisfactoriamente.

Durante el desarrollo del modulo "Consultar Inmuebles" y la integración del campo Descripción, usamos a nuestro agente como un asistente tecnico convencional.

### Casos de Uso

- Diseño y arquitectura de consultar inmuebles
Confirmar las necesidades de la historia del usuario, cumpliendo asi la navegacion entre la vista general y la ficha de detalle.
Validacion de nuestra pagina web siguiendo la arquitectura de 4 capas (Entidad, Repositorio, Servicio y Controlador)guiando el diseño de las buenas practicas con esta arquitectura, confirmando la vista detallada mediante enlace directo.

- Creacion de la ficha detalle y Enlace de Visitas
Conexion de nuestro listado principal 'properties.html' con la nueva lista individual 'property-detail.html'
Nos indico exactamente como poner el boton o enlace en cada tarjeta de nuestro listado para que al pulsarlo abra la ficha individual del inmueble correcto.
Nos ayudo a configurar la ruta web en el codigo del servidor ('PropertyController') para que detecte que inmueble ha pinchado nuestro usuario, recupere sus datos y se los mande a pantalla.

- Añadiendo el campo description

Diseñamos la incorporación del atributo 'description' en la entidad property sin romper los test y el constructor legacy. Debido a la observacion de que no habria informacion mas extendidada al consultar el inmueble mas a detalles por parte del cliente. La IA identifico la necesidad de sobrecargar los constructores para java pasando se soportar de 3 a 4 parametros, al igual que los tests.

### Resultado

El equipo dispone de un flujo funcional de publicación de inmuebles, con persistencia mediante Spring Data JPA y H2, validaciones y pruebas.

El uso de IA ha permitido apoyar la revisión y mejora de esta funcionalidad sin sustituir la planificación, las decisiones ni la verificación humana.

## Sesión 6 — Uso de IA en el diseño y revisión de pruebas JUnit

### Historia de usuario relacionada

**HU-04 — Publicar un inmueble (#4).**

### Objetivo de la intervención

Utilizar la inteligencia artificial como apoyo para diseñar, implementar y revisar pruebas automatizadas que permitan comprobar las validaciones de la publicación de inmuebles.

### Planificación humana previa

Se estableció como prioridad verificar que la publicación de inmuebles acepta títulos y ciudades válidos y rechaza valores nulos, vacíos o formados únicamente por espacios.

También se decidió mantener la arquitectura existente y utilizar JUnit 5, Mockito y Maven para la implementación y ejecución de las pruebas.

### Propuestas de la IA

La IA colaboró en:

1. La elaboración y actualización del plan de pruebas `docs/testing/TEST_PLAN.md`.
2. La identificación de siete casos de prueba, CP-01 a CP-07.
3. La implementación de pruebas unitarias en `PropertyServiceTest.java`.
4. La utilización de Mockito para simular `PropertyRepository`.
5. La definición de aserciones para comprobar los resultados y verificar que los inmuebles inválidos no se guardan.
6. La preparación de una demostración verde-rojo-verde para comprobar la capacidad de detección de errores.
7. La documentación de los resultados obtenidos.

### Revisión y decisiones humanas

Las propuestas fueron revisadas durante el desarrollo.

Se mantuvieron las validaciones existentes para título y ciudad, sin incorporar requisitos adicionales.

Se comprobó que las pruebas verificaban comportamientos concretos y que los casos inválidos provocaban una excepción `IllegalArgumentException` sin invocar el guardado del repositorio.

### Implementación y verificación

Se implementaron siete pruebas unitarias con JUnit 5 y Mockito.

Las pruebas cubren:

- CP-01: publicación con título y ciudad válidos.
- CP-02: rechazo de título nulo.
- CP-03: rechazo de título vacío.
- CP-04: rechazo de título formado únicamente por espacios.
- CP-05: rechazo de ciudad nula.
- CP-06: rechazo de ciudad vacía.
- CP-07: rechazo de ciudad formada únicamente por espacios.

Para comprobar la eficacia de las pruebas se realizó una demostración verde-rojo-verde:

1. **Verde:** las siete pruebas se ejecutaron correctamente.
2. **Rojo:** se modificó temporalmente el dato de entrada de la prueba CP-04, sustituyendo el título formado únicamente por espacios por un título válido ("Mi piso"). La prueba falló al no producirse la excepción esperada.
3. **Verde:** se restauró el dato de entrada original, formado únicamente por espacios, y se verificó nuevamente el funcionamiento de las pruebas.

Finalmente, se ejecutó `./mvnw clean verify`, obteniendo `BUILD SUCCESS`.

### Resultado

Se incorporaron siete pruebas unitarias automatizadas y se actualizó el plan de pruebas de Nexova.

La demostración verde-rojo-verde permitió comprobar que la prueba CP-04 detecta discrepancias entre el comportamiento esperado y el resultado obtenido durante la ejecución, poniendo de manifiesto la importancia de los datos de entrada y de las aserciones utilizadas.

La IA se utilizó como herramienta de apoyo. La ejecución de los comandos, la comprobación de resultados y las decisiones sobre los cambios se realizaron mediante intervención humana.

## S8 — Análisis y mantenimiento de la calidad con IA agéntica

### Objetivo

Utilizar IA agéntica como apoyo para analizar y resolver una incidencia de mantenibilidad detectada mediante SonarQube, manteniendo la supervisión humana y el comportamiento funcional de Nexova.

### Herramienta utilizada

OpenAI Codex, integrado en Visual Studio Code, aplicando la skill Software quality analysis definida en AGENTS.md.

### Planificación humana previa

Se revisaron los resultados de SonarQube, se registraron y priorizaron las incidencias y se seleccionó INC-01 (java:S3776), relativa a la complejidad cognitiva del método search() de PropertyService.java.

La propuesta humana inicial consistió en extraer las validaciones de fechas a un método privado independiente.

### Uso de la IA

El agente colaboró en:

- El análisis de la incidencia, su causa e impacto.
- La identificación de alternativas de tratamiento y riesgos.
- El diseño e implementación de nueve pruebas de regresión.
- La refactorización acotada del método search().
- La documentación de la intervención.

El trabajo se realizó de forma progresiva, diferenciando el análisis inicial, la incorporación de pruebas y la modificación del código de producción.

### Revisión y decisiones humanas

Se aceptó la propuesta de extraer las validaciones de fechas a un método privado denominado validateSearchDates().

Se establecieron los siguientes límites:

- Mantener las validaciones y los mensajes de error.
- Conservar los filtros de búsqueda y la lógica de disponibilidad.
- Incorporar y verificar las pruebas antes de refactorizar.
- No modificar otras funcionalidades ni corregir incidencias ajenas.
- Revisar los cambios generados antes de aceptar la intervención.

### Verificación y resultado

La intervención se verificó mediante Maven, JaCoCo y SonarQube.

- Nueve pruebas de regresión incorporadas.
- 20 pruebas automatizadas superadas antes y después de la refactorización.
- BUILD SUCCESS en ambas verificaciones.
- INC-01 resuelta y verificada mediante SonarQube.
- Reducción de un Code Smell y seis minutos de deuda técnica estimada.
- Mejora de la cobertura de pruebas.
- Quality Gate todavía en estado FAILED.

La intervención se realizó en la rama quality/sesion8-gestion-calidad y queda identificada mediante el commit e3156b1.

La intervención se integró en main mediante la PR #43, revisada y aprobada por Pablo Ahijón Hormigos.

### Documentación y evidencias

El proceso completo de diagnóstico humano, análisis agéntico, aprobación, implementación, revisión y verificación se documenta en:

- [AI-03 — Hito 3 · Mantenimiento de la calidad con IA agéntica](docs/ai/AI-03-hito-mantenimiento-calidad.md).
- [Plan de Calidad](docs/quality/QUALITY_PLAN.md).
- [Registro de incidencias de calidad](docs/quality/QUALITY_ISSUES.md).
- [Plan de pruebas y verificación](docs/testing/TEST_PLAN.md).

Las evidencias específicas de la intervención se encuentran referenciadas en la ficha AI-03.

Esta intervención constituye un avance del Hito 3, cuyo desarrollo y cierre definitivo se completarán durante S9 y S10.
## S9 — Mantenimiento de la calidad con IA agéntica (Hito 3)

### Objetivo

Utilizar IA agéntica como apoyo para analizar y resolver una segunda incidencia detectada mediante SonarQube, en este caso un Security Hotspot, manteniendo la supervisión humana y el comportamiento funcional de Nexova.

### Herramienta utilizada

Claude (Anthropic), aplicando la skill Software quality analysis definida en AGENTS.md.

### Planificación humana previa

Se revisó el registro de incidencias y se seleccionó INC-09 (java:S5852), relativa a la expresión regular que valida el correo electrónico en UserService.java. Era el único Security Hotspot del proyecto y la revisión de seguridad tenía calificación E.

Antes de consultar al agente se redactó el diagnóstico humano en el apartado 8 de QUALITY_ISSUES.md. La propuesta inicial consistió en limitar la longitud del correo a 254 caracteres y reescribir la expresión regular sin solapamiento.

### Uso de la IA

El agente colaboró en:

- El análisis de la regla, su causa y el riesgo real en Nexova.
- El contraste con el diagnóstico humano y la propuesta de alternativas.
- La propuesta de las pruebas de regresión, incluida la prueba con una entrada maliciosa.
- La implementación del cambio aprobado en UserService.java.
- El análisis de la incidencia java:S5998 detectada tras el primer cambio.
- La redacción de la documentación de la intervención.

El agente no modificó ningún archivo hasta que el equipo aprobó el plan. Cada cambio posterior se aprobó por separado.

### Revisión y decisiones humanas

Se aceptó la propuesta del agente, que coincidía con la del equipo. También se aceptó su corrección sobre la entrada que provoca el problema, ya que el diagnóstico humano la situaba en un caso que se resuelve en tiempo lineal.

Se establecieron los siguientes límites:

- Mantener el resto de validaciones y los mensajes de error de register().
- Incorporar y ejecutar las pruebas antes de modificar el código.
- No marcar el hotspot como seguro en SonarQube sin cambiar el código.
- No modificar el Quality Profile ni el Quality Gate.
- No corregir incidencias ajenas dentro de la misma intervención.

Tras el nuevo análisis de SonarQube, el equipo no aceptó el primer resultado por la aparición de java:S5998 y aprobó una ampliación del plan limitada a la constante EMAIL_PATTERN.

El error detectado en PropertyPublicationTests se trató por separado como INC-10, fuera del alcance de la intervención.

### Verificación y resultado

La intervención se verificó mediante Maven, JaCoCo y SonarQube.

- 17 pruebas de regresión incorporadas en UserServiceTest.
- Antes del cambio fallaban las 5 pruebas esperadas.
- 37 pruebas automatizadas superadas después del cambio.
- BUILD SUCCESS en la verificación final.
- INC-09 resuelta: Security Hotspots de 1 a 0 y revisión de seguridad de E a A.
- Sin nuevos problemas de fiabilidad.
- 23 nuevos Code Smells, registrados como deuda en INC-11 e INC-10.
- Quality Gate todavía en estado FAILED.

La intervención se realizó en las ramas quality/sesion9-mantenimiento-calidad y quality/sesion9-mantenimiento-calidad-parte2 y queda identificada mediante los commits 26eac04 y 987d2e0.

La intervención se integró en main en dos partes, mediante las PR #45 y #46, revisadas e integradas por Hugo Fernández Blanco.

### Documentación y evidencias

El proceso completo se documenta en:

- [AI-03 — Hito 3 · Mantenimiento de la calidad con IA agéntica](docs/ai/AI-03-hito-mantenimiento-calidad.md), apartado 14.
- [Plan de Calidad](docs/quality/QUALITY_PLAN.md), apartado 16.
- [Registro de incidencias de calidad](docs/quality/QUALITY_ISSUES.md), apartados 8 y 9.
- [Plan de pruebas y verificación](docs/testing/TEST_PLAN.md), apartado 10.5.

Las evidencias específicas de la intervención se encuentran en docs/evidences/s9 y están referenciadas en la ficha AI-03.

## Revisión previa a la entrega

### Objetivo

Utilizar la IA como apoyo para revisar el estado de calidad del proyecto antes de la entrega final, alcanzar la cobertura mínima exigida y documentar los resultados.

### Herramienta utilizada

Claude (Anthropic).

### Uso de la IA

La IA colaboró en:

- El análisis de los resultados de SonarQube y la identificación de las clases con menor cobertura.
- La propuesta y redacción de las pruebas de CancellationPolicy, WishlistService, ReservationController y WishlistController.
- La sustitución de literales duplicados por constantes en los controladores (INC-02 e INC-12).
- La propuesta de corrección de las incidencias del código nuevo detectadas con la nueva configuración del servidor.
- La propuesta del cambio de las plantillas para separar la publicación y la búsqueda de inmuebles (INC-16).
- La redacción de la documentación de la revisión.

### Revisión y decisiones humanas

El equipo decidió qué incidencias tratar y cuáles mantener como deuda técnica, y aprobó cada cambio antes de incorporarlo.

Se establecieron los siguientes límites:

- No modificar el Quality Profile ni el Quality Gate.
- No excluir clases del análisis para mejorar la cobertura.
- No añadir pruebas sin aserciones significativas.
- No refactorizar código complejo sin tiempo suficiente para revisarlo (INC-14).

El problema de INC-16 lo detectó el equipo al probar la aplicación: un propietario que entraba a buscar veía también el formulario de publicar. El equipo decidió el comportamiento esperado y la IA propuso el cambio de las plantillas.

La primera versión del cambio (PR #54) hacía fallar la prueba PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving. El equipo lo detectó al ejecutar `clean verify` sobre main, se corrigió la condición en la PR #55 y se repitió la verificación antes de integrarla. Es un ejemplo de que la propuesta de la IA no se da por buena hasta comprobarla con las pruebas.

### Verificación y resultado

Las pruebas y los análisis se ejecutaron en los equipos de los integrantes. Las Pull Requests #48, #52, #53, #54 y #55 las revisó e integró un integrante distinto del autor de los commits.

- 96 pruebas automatizadas superadas.
- Cobertura global del 72,9 % y del código nuevo del 81,1 %.
- Quality Gate en estado PASSED.

### Documentación y evidencias

- [Plan de Calidad](docs/quality/QUALITY_PLAN.md), apartados 17 y 18.
- [Registro de incidencias de calidad](docs/quality/QUALITY_ISSUES.md), INC-12 a INC-16.
- [Plan de pruebas y verificación](docs/testing/TEST_PLAN.md), ampliaciones de las pruebas.

## S10 — Auditoría, retrospectiva y cierre

### Objetivo

Auditar el proyecto desde un entorno limpio, cerrar la documentación y preparar la defensa final.

### Herramienta utilizada

Claude (Anthropic).

### Uso de la IA

La IA colaboró en:

- La preparación de los comandos de la auditoría en un clon limpio y la revisión de su salida.
- La detección del aviso de Maven sobre la versión del plugin de SonarQube (INC-17) y la propuesta de corrección.
- La redacción de la issue de deuda técnica (#57), de la documentación de la auditoría y del borrador de la retrospectiva a partir de las respuestas del equipo.
- La preparación del guion de la defensa.
- La revisión final de las sesiones S5 a S9 contra el repositorio. Faltaban las skills Review change before integration (S5) y Software verification (S7) en AGENTS.md, y el modelo y las decisiones técnicas en docs. La IA redactó un borrador a partir del código y de la documentación existente, y el equipo lo revisó antes de integrarlo.

### Revisión y decisiones humanas

- La auditoría la ejecutó el equipo en su propio ordenador. La IA no ejecutó el build ni el análisis.
- Para INC-17 se fijó la versión que ya usaba el build, sin actualizar el plugin, para no cambiar el comportamiento del análisis justo antes de la entrega.
- La retrospectiva parte de las respuestas del equipo sobre producto y proceso. El equipo revisó el borrador antes de integrarlo.
- Las capturas se revisaron antes de subirlas y se recortó la línea en la que aparecía el token de SonarQube.

### Verificación y resultado

- Clon limpio de main en 86315d8: 96 pruebas superadas y BUILD SUCCESS.
- SonarQube: Quality Gate PASSED, con los mismos valores que antes de la auditoría.
- INC-17 corregida y verificada de nuevo antes de integrarla.

### Documentación y evidencias

- [Plan de Calidad](docs/quality/QUALITY_PLAN.md), apartado 20.
- [Registro de incidencias de calidad](docs/quality/QUALITY_ISSUES.md), INC-17.
- [Retrospectiva](docs/retrospective/RETROSPECTIVA.md).
- Evidencias en docs/evidences/s10.
