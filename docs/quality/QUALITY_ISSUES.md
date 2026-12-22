# Registro de incidencias de calidad — Nexova

## 1. Identificación

- **Equipo:** Nexova (Grupo 05).
- **Sesión:** S8, S9, revisión previa a la entrega y auditoría final (S10).
- **Fecha de los análisis:** 09/12/2026 (S8), 19/12/2026 (S9), 20/12/2026 y 22/12/2026 (revisión previa a la entrega).
- **Última actualización:** 22/12/2026.
- **Herramienta:** SonarQube.
- **Commit de la línea base:** 812203f.
- **Commit posterior a la intervención:** e3156b1.
- **Commits analizados en S9:** 3712a6d (antes) y 987d2e0 (después).
- **Commits analizados en la revisión previa a la entrega:** 6f486e9 y 116abf8 (20/12/2026), 9951c81 y 7970b7d (22/12/2026), y 74e39e2 (22/12/2026, tras la corrección de INC-16).
- **Quality Profile y Quality Gate en S9 y en la revisión previa a la entrega:** Software&Solutions. El 21/12/2026 y el 22/12/2026 se desactivaron reglas del perfil y se endurecieron las condiciones del Quality Gate en el servidor.
- **Rama de trabajo S8:** quality/sesion8-gestion-calidad.
- **Rama de trabajo S9:** quality/sesion9-mantenimiento-calidad.

## 2. Objetivo

Este documento recoge las incidencias de calidad detectadas mediante SonarQube, su análisis, priorización y las decisiones adoptadas por el equipo.

El objetivo no es corregir automáticamente todas las incidencias, sino evaluar su impacto real sobre el proyecto y justificar las acciones de mejora.

### Documentación relacionada

- [Plan de Calidad](QUALITY_PLAN.md): objetivos, criterios y evolución global de la calidad.
- [AI-03 — Mantenimiento de la calidad con IA agéntica](../ai/AI-03-hito-mantenimiento-calidad.md): análisis e intervención supervisada sobre INC-01.

---

## 3. Criterios de priorización

### Prioridad alta

Incidencias que pueden afectar a la fiabilidad, seguridad o mantenibilidad de componentes relevantes del proyecto.

### Prioridad media

Incidencias que afectan a la claridad, organización o mantenibilidad del código, pero que no requieren una corrección inmediata.

### Prioridad baja

Incidencias relacionadas principalmente con convenciones, estilo o mejoras menores cuyo aplazamiento puede justificarse.

La prioridad se determinará según el impacto real sobre Nexova y no únicamente según la severidad asignada automáticamente por SonarQube.

---
## 4. Registro de incidencias

### INC-01. Complejidad cognitiva en PropertyService

- **Regla:** java:S3776 — Complejidad cognitiva excesiva.
- **Archivo y línea inicial:** PropertyService.java, línea 78.
- **Método:** search(PropertySearch c).
- **Tipo:** Code Smell.
- **Severidad inicial:** Critical.
- **Esfuerzo estimado inicial:** 6 minutos.
- **Prioridad propuesta:** Alta.
- **Responsable de la intervención:** Hugo Fernández Blanco.
- **Estado:** Resuelta, verificada e integrada en main.

**Problema:** El método search concentra numerosas validaciones y filtros, alcanzando inicialmente una complejidad cognitiva de 16 frente al máximo permitido de 15.

**Impacto:** Dificulta la comprensión y el mantenimiento de la lógica de búsqueda de inmuebles, aumentando el riesgo de introducir errores al modificarla. No se ha identificado un defecto funcional asociado.

**Propuesta:** Extraer las validaciones de fechas a un método privado independiente, manteniendo los filtros y el comportamiento original.

**Decisión:** Se aprueba la refactorización acotada tras el diagnóstico humano y el análisis asistido por IA. Se establece como requisito incorporar y ejecutar pruebas de regresión antes de modificar el código de producción.

**Tratamiento realizado:** Extracción de las tres validaciones de fechas al método privado validateSearchDates().

**Verificación:** Se incorporaron nueve pruebas de regresión. Las 20 pruebas automatizadas se ejecutaron correctamente antes y después de la refactorización mediante Maven.

**Resultado:** El nuevo análisis de SonarQube no muestra incidencias abiertas correspondientes a la regla java:S3776. Se elimina un Code Smell y se reduce la deuda técnica estimada en seis minutos.

**Commit de refactorización:** e3156b1.

**Evidencias:**

- [Incidencia inicial](../evidences/s8/incidencia_complejidad_cognitiva.png).
- [Resolución de INC-01](../evidences/s8/inc01_resuelta.png).
- [Verificación después de la refactorización](../evidences/s8/verify_despues_refactorizacion.png).

**Documentación relacionada:**

- Diagnóstico humano previo: apartado 6 de este documento.
- [Ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md): análisis agéntico, aprobación, implementación y verificación.
- [Plan de Calidad](QUALITY_PLAN.md): comparación global de métricas antes y después, apartado 15.

---

### INC-02. Literales duplicados en PropertyController

- **Regla:** java:S1192 — Literales de texto duplicados.
- **Archivo y línea:** PropertyController.java, línea 80.
- **Tipo:** Code Smell.
- **Severidad:** Critical.
- **Esfuerzo estimado:** 14 minutos.
- **Prioridad propuesta:** Media.

**Problema:** El literal "properties" aparece repetido seis veces en diferentes operaciones del controlador.

**Impacto:** Dificulta el mantenimiento y aumenta el riesgo de inconsistencias al modificar su valor. No se ha identificado ningún fallo funcional asociado.

**Propuesta:** Definir una constante y sustituir las apariciones del literal que tengan el mismo significado.

**Decisión:** Aprobada en la revisión previa a la entrega, junto con INC-12, para cumplir la condición de incidencias Critical del Quality Gate.

**Evidencia:** [Incidencia de literales duplicados en PropertyController](../evidences/s8/incidencia_literal_properties.png).

**Tratamiento realizado:** Se definieron dos constantes, PROPERTIES_ATTRIBUTE para el atributo del modelo y PROPERTIES_VIEW para el nombre de la vista, ya que tienen el mismo valor pero distinto significado.

**Resultado:** Resuelta y verificada en el commit 116abf8. Las 74 pruebas se superan y SonarQube no vuelve a detectar la incidencia.

---

### INC-03. Literales duplicados en AvailabilityController

- **Regla:** java:S1192 — Literales de texto duplicados.
- **Archivo y línea:** AvailabilityController.java, línea 33.
- **Tipo:** Code Smell.
- **Severidad:** Critical.
- **Esfuerzo estimado:** 8 minutos.
- **Prioridad propuesta:** Media.

**Problema:** El literal "error" aparece repetido tres veces como nombre del atributo utilizado para transmitir mensajes de error.

**Impacto:** Dificulta el mantenimiento y puede provocar inconsistencias en la gestión de los mensajes de error, aunque no se ha identificado ningún fallo funcional asociado.

**Propuesta:** Definir una constante para centralizar el literal "error", manteniendo el comportamiento original.

**Decisión:** Se pospone y se acepta como deuda técnica. Está en código anterior al periodo de código nuevo y no afecta al Quality Gate.

**Evidencia:** [Incidencia de literales duplicados en AvailabilityController](../evidences/s8/incidencia_literal_error.png).

**Resultado:** Registrada en la deuda técnica pendiente (apartado 19 del [Plan de Calidad](QUALITY_PLAN.md)).

---

### INC-04. Uso de una excepción genérica en SecurityConfig

- **Regla:** java:S112 — Uso de excepciones genéricas.
- **Archivo y línea:** SecurityConfig.java, línea 22.
- **Método:** securityFilterChain(HttpSecurity http).
- **Tipo:** Code Smell.
- **Severidad:** Major.
- **Esfuerzo estimado:** 20 minutos.
- **Prioridad propuesta:** Media.

**Problema:** El método securityFilterChain declara una excepción genérica mediante throws Exception.

**Impacto:** Reduce la claridad del código y dificulta la identificación de las posibles causas de error en la configuración de seguridad.

**Propuesta:** Revisar las excepciones que pueden lanzar las operaciones del método y valorar la eliminación de la declaración o su sustitución por excepciones específicas.

**Decisión:** No se ha modificado el código. La regla java:S112 se desactivó en el Quality Profile del servidor el 21/12/2026.

**Evidencia:** [Incidencia de excepción genérica](../evidences/s8/incidencia_excepcion_generica.png).

**Resultado:** No se detecta en el análisis final, al no aplicarse la regla.

---

### INC-05. Declaración de excepción innecesaria en SecurityConfig

- **Regla:** java:S1130 — Declaración innecesaria de excepciones.
- **Archivo y línea:** SecurityConfig.java, línea 22.
- **Método:** securityFilterChain(HttpSecurity http).
- **Tipo:** Code Smell.
- **Severidad:** Minor.
- **Esfuerzo estimado:** 5 minutos.
- **Prioridad propuesta:** Media.

**Problema:** SonarQube considera innecesaria la declaración throws Exception del método securityFilterChain.

**Impacto:** Puede generar confusión sobre las excepciones que realmente pueden producirse durante la ejecución del método.

**Propuesta:** Comprobar las excepciones declaradas por las operaciones de Spring Security y eliminar throws Exception únicamente si se confirma que no es necesario.

**Decisión:** No se ha modificado el código. La regla java:S1130 se desactivó en el Quality Profile del servidor el 21/12/2026.

**Evidencia:** [Incidencia de excepción innecesaria](../evidences/s8/incidencia_excepcion_innecesaria.png).

**Resultado:** No se detecta en el análisis final, al no aplicarse la regla.

---
### INC-06. Expresiones lambda en pruebas automatizadas

- **Regla:** java:S5778 — Una única invocación al comprobar excepciones de ejecución.
- **Archivo y líneas:** PropertyPublicationTests.java, líneas 57 y 59.
- **Tipo:** Code Smell.
- **Severidad:** Major.
- **Incidencias agrupadas:** 2.
- **Esfuerzo estimado:** 10 minutos en total.
- **Prioridad propuesta:** Media.

**Problema:** Las expresiones lambda utilizadas en assertThrows incluyen tanto la creación de un objeto Property como la llamada al método service.save.

**Impacto:** Dificulta la identificación de la operación que provoca la excepción esperada y puede reducir la precisión de las pruebas de validación de inmuebles.

**Propuesta:** Crear los objetos Property fuera de las expresiones lambda, dejando únicamente la llamada a service.save dentro de assertThrows y conservando todos los casos de prueba.

**Decisión:** No se ha modificado el código. La regla java:S5778 se desactivó en el Quality Profile del servidor el 21/12/2026.

**Evidencia:**

- [Incidencia en la línea 57](../evidences/s8/incidencia_lambda_57.png).
- [Incidencia en la línea 59](../evidences/s8/incidencia_lambda_59.png).

**Resultado:** No se detecta en el análisis final, al no aplicarse la regla.

---
### INC-07. Parametrización de pruebas en PropertyServiceTest

- **Regla:** java:S5976 — Agrupación de pruebas similares mediante pruebas parametrizadas.
- **Archivo y línea:** PropertyServiceTest.java, línea 39.
- **Tipo:** Code Smell.
- **Severidad:** Major.
- **Esfuerzo estimado:** 10 minutos.
- **Prioridad propuesta:** Baja.

**Problema:** Existen seis pruebas con una estructura similar que podrían agruparse mediante una única prueba parametrizada.

**Impacto:** La repetición de código aumenta el esfuerzo de mantenimiento de las pruebas, aunque no se ha identificado un fallo funcional asociado.

**Propuesta:** Utilizar @ParameterizedTest de JUnit, conservando todos los casos de prueba y sus comprobaciones.

**Decisión:** Se pospone y se acepta como deuda técnica. Solo afecta a la organización de las pruebas y no cambia lo que protegen.

**Evidencia:** [Incidencia de parametrización de pruebas](../evidences/s8/incidencia_pruebas_parametrizadas.png).

**Resultado:** Registrada en la deuda técnica pendiente (apartado 19 del [Plan de Calidad](QUALITY_PLAN.md)).

---
### INC-08. Nombre incorrecto del paquete Web

- **Regla:** java:S120 — Convención de nombres de paquetes.
- **Línea:** 1.
- **Tipo:** Code Smell.
- **Severidad:** Minor.
- **Incidencias agrupadas:** 6.
- **Esfuerzo estimado:** 60 minutos en total.
- **Prioridad propuesta:** Baja.

**Archivos afectados:**

- AuthController.java.
- AvailabilityController.java.
- GlobalModelAdvice.java.
- HomeController.java.
- PropertyController.java.
- UserController.java.

**Problema:** El nombre del paquete Web comienza con una letra mayúscula, incumpliendo la convención de nombres de paquetes en Java.

**Impacto:** Reduce la consistencia del código respecto a las convenciones de Java, aunque no se ha identificado ningún fallo funcional asociado.

**Propuesta:** Renombrar el paquete Web a web y actualizar las declaraciones de paquete, importaciones y referencias afectadas.

**Decisión:** Aprobada en la revisión previa a la entrega. Con el Quality Profile actualizado, la regla detectaba 8 incidencias, al incluir también ReservationController.java y WishlistController.java.

**Tratamiento realizado:** Se renombró el paquete Web a web en los 8 controladores y se movió a la nueva ubicación el archivo package-info.java del paquete. Las pruebas no necesitaron cambios, al no importar el paquete directamente.

**Evidencia:** [Incidencia representativa del nombre del paquete](../evidences/s8/incidencia_nombre_paquete.png).

**Resultado:** Resuelta en los commits 8f809ce y 67ecd07, integrados mediante las PR #50 y #51. SonarQube no detecta ninguna incidencia de la regla en el análisis final.

---

### INC-09. Expresión regular en UserService

- **Regla:** java:S5852 — Uso de expresiones regulares potencialmente lentas.
- **Archivo y línea:** UserService.java, línea 43.
- **Método:** register(User user).
- **Tipo:** Security Hotspot.
- **Categoría:** Denial of Service (DoS).
- **Prioridad de revisión de SonarQube:** Medium.
- **Prioridad propuesta:** Alta.
- **Responsable de la intervención:** Irene Caraballo Jerez.
- **Estado:** Resuelta, verificada e integrada en main.

**Problema:** La expresión regular utilizada para validar el correo electrónico durante el registro de usuarios podría presentar un tiempo de ejecución excesivo ante determinadas entradas.

**Impacto:** Podría provocar un consumo excesivo de recursos y afectar a la disponibilidad de la aplicación. No se ha confirmado la existencia de una vulnerabilidad real.

**Propuesta:** Revisar la expresión regular EMAIL_PATTERN, comprobar las restricciones de longitud de las entradas y valorar alternativas de validación más seguras si se confirma el riesgo.

**Decisión:** Seleccionada como objetivo de la intervención de mantenimiento del Hito 3 durante S9. Tras el diagnóstico humano y el análisis asistido por IA, se aprueba limitar la longitud del correo y reescribir la expresión regular sin solapamiento. Se establece como requisito incorporar pruebas de regresión antes de modificar el código de producción.

**Justificación de la selección:**

- Es la única incidencia pendiente con prioridad alta.
- Afecta a un flujo funcional relevante: el registro de usuarios.
- Mantiene la calificación de revisión de seguridad en E mientras no se revise.
- La causa está localizada en una única constante y un único método.
- Permite un cambio acotado y verificable mediante pruebas de regresión y un nuevo análisis de SonarQube.
- Exige una decisión justificada entre varias alternativas: modificar la expresión regular, limitar la longitud de la entrada, sustituirla por otra validación o marcar el hotspot como seguro.

**Tratamiento realizado:** Se añadió la constante MAX_EMAIL_LENGTH con un límite de 254 caracteres, que se comprueba antes de aplicar la expresión regular. Además, se sustituyó EMAIL_PATTERN por una expresión regular sin solapamiento en la parte del dominio.

El primer cambio provocó una nueva incidencia de fiabilidad (java:S5998), al utilizar un grupo repetido que puede desbordar la pila con entradas muy largas. Se amplió el plan aprobado y se sustituyó el grupo por un grupo no capturador con cuantificador posesivo.

**Verificación:** Se creó la clase UserServiceTest con 17 pruebas de regresión. Antes de la refactorización fallaban cinco pruebas, que comprobaban el nuevo comportamiento esperado. Después de la refactorización se superan las 37 pruebas automatizadas del proyecto.

**Resultado:** El nuevo análisis de SonarQube no muestra el Security Hotspot java:S5852 y la calificación de revisión de seguridad pasa de E a A. La incidencia java:S5998 tampoco aparece en el análisis final. Las incidencias que ya existían en UserService.java se mantienen sin cambios.

**Commits de refactorización:** 26eac04 y 987d2e0.

**Evidencias:**

- [Security Hotspot detectado en S8](../evidences/s8/security_hotspot.png).
- [Verificación antes de la refactorización](../evidences/s9/verify_antes_refactorizacion.png).
- [Verificación después de la refactorización](../evidences/s9/verify_despues_refactorizacion.png).
- [SonarQube antes de la intervención](../evidences/s9/sonar_antes_overall.png).
- [Security Hotspots antes de la intervención](../evidences/s9/sonar_antes_hotspots.png).
- [SonarQube después de la intervención](../evidences/s9/sonar_despues_overall.png).
- [Security Hotspots después de la intervención](../evidences/s9/sonar_despues_hotspots.png).

**Documentación relacionada:**

- Diagnóstico humano previo: apartado 8 de este documento.
- [Ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md), apartado 14: análisis agéntico, aprobación, implementación y verificación.
- [Plan de Calidad](QUALITY_PLAN.md): comparación global de métricas antes y después, apartado 16.

---

### INC-10. Error al mostrar los fallos de publicación de inmuebles

- **Origen:** Prueba automatizada PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving.
- **Archivo:** PropertyController.java.
- **Método:** createProperty(...).
- **Tipo:** Defecto funcional.
- **Tipo de mantenimiento:** Correctivo.
- **Prioridad propuesta:** Alta.
- **Estado:** Resuelta e integrada en main mediante la PR #44.

**Problema:** Al publicar un inmueble con datos no válidos, el controlador enviaba a la vista un mapa de filtros vacío. La plantilla properties.html accede a filters.city y Thymeleaf lanzaba una excepción.

**Impacto:** El usuario veía una página de error en lugar del mensaje de validación. La prueba automatizada asociada fallaba en main.

**Decisión:** Se detectó durante la verificación de INC-09. Al estar fuera del alcance aprobado para esa intervención, se corrigió en una rama independiente.

**Tratamiento realizado:** Se añadió el método privado emptyFilters(), que inicializa todas las claves del formulario de búsqueda, y se utiliza en el tratamiento del error de createProperty(...).

**Verificación:** La prueba PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving se supera y el build termina en BUILD SUCCESS.

**Resultado:** Defecto corregido. El cambio introduce un Code Smell menor (java:S2325, el método emptyFilters() podría ser estático).

**Observación:** La PR #44 se integró sin revisión previa de otro miembro del equipo.

---

### INC-11. Incidencias de mantenibilidad en UserServiceTest

- **Reglas:** java:S2698 (11), java:S3578 (7) y java:S5778 (4).
- **Archivo:** UserServiceTest.java.
- **Tipo:** Code Smell.
- **Prioridad propuesta:** Baja.
- **Estado:** Sin incidencias activas. Las reglas java:S2698, java:S3578 y java:S5778 se desactivaron en el Quality Profile del servidor el 21/12/2026.

**Problema:** Las pruebas añadidas en S9 no incluyen mensajes en las aserciones, sus nombres no siguen el patrón definido en el Quality Profile y cuatro expresiones lambda de assertThrows contienen más de una llamada.

**Impacto:** No afecta al comportamiento de la aplicación ni al resultado de las pruebas. Reduce ligeramente la claridad de los informes de fallo.

**Propuesta:** Añadir mensajes a las aserciones, adaptar los nombres de las pruebas y preparar los datos fuera de las expresiones lambda.

**Decisión:** Se registra como deuda técnica introducida en S9 y se pospone, al no formar parte del objetivo de la intervención.

---

### INC-12. Literales duplicados en ReservationController

- **Regla:** java:S1192 — Literales de texto duplicados.
- **Archivo:** ReservationController.java.
- **Tipo:** Code Smell.
- **Severidad:** Critical.
- **Cantidad:** 4 incidencias ("success", "error", "redirect:/reservations" y "reservations").
- **Tipo de mantenimiento:** Preventivo.
- **Prioridad propuesta:** Media.
- **Estado:** Resuelta y verificada.

**Problema:** Los nombres de los mensajes, la redirección a las reservas y el nombre de la vista se repetían entre tres y seis veces en el controlador.

**Impacto:** Dificulta el mantenimiento y aumenta el riesgo de inconsistencias. Junto con INC-02, eran 5 de las 6 incidencias Critical del código nuevo, y el Quality Gate admite como máximo una.

**Decisión:** Se corrigen INC-02 e INC-12 en un único commit, por ser cambios mecánicos y de bajo riesgo. No se modifica la complejidad de ReservationService.create(...), la sexta incidencia Critical, ya que con una sola incidencia se cumple la condición.

**Tratamiento realizado:** Se definieron las constantes SUCCESS, ERROR, REDIRECT_RESERVATIONS, RESERVATIONS_ATTRIBUTE y RESERVATIONS_VIEW, sustituyendo los literales sin cambiar sus valores.

**Verificación:** 74 pruebas superadas, sin fallos ni errores, y BUILD SUCCESS. ReservationController tiene una cobertura baja, por lo que la protección frente a regresiones depende sobre todo del compilador, al tratarse de una sustitución de literales por constantes del mismo valor.

**Resultado:** Resuelta en el commit 116abf8. Las incidencias Critical del código nuevo bajan de 6 a 1.

---

### INC-13. Incidencias de mantenibilidad en las pruebas de cancelación y favoritos

- **Reglas:** java:S3578 (9) y java:S2698 (4).
- **Archivos:** CancellationPolicyTest.java y WishlistServiceTest.java.
- **Tipo:** Code Smell.
- **Severidad:** Minor.
- **Prioridad propuesta:** Baja.
- **Estado:** Sin incidencias activas. Las reglas java:S3578 y java:S2698 se desactivaron en el Quality Profile del servidor el 21/12/2026.

**Problema:** Los nombres de las pruebas no siguen el patrón del Quality Profile y cuatro aserciones no incluyen mensaje.

**Impacto:** No afecta al comportamiento de la aplicación ni al resultado de las pruebas.

**Decisión:** Se registra como deuda técnica, con el mismo tratamiento que INC-11. El equipo mantiene los nombres descriptivos en español en todas las pruebas.


---

### INC-14. Complejidad del método save de PropertyService

- **Reglas:** java:S1541 (complejidad ciclomática de 14, máximo 10) y java:S1067 (expresión con 11 operadores condicionales).
- **Archivo y líneas:** PropertyService.java, líneas 51 y 85.
- **Tipo:** Code Smell.
- **Severidad:** Critical.
- **Esfuerzo estimado:** 27 minutos.
- **Prioridad propuesta:** Media.
- **Estado:** Pendiente.

**Problema:** El método save(...) concentra todas las validaciones del inmueble, y una de sus expresiones combina once condiciones.

**Impacto:** Dificulta la lectura y la modificación de las validaciones de publicación. No se ha identificado ningún fallo funcional, y el método está protegido por PropertyServiceTest y PropertyPublicationTests.

**Propuesta:** Extraer las validaciones a métodos privados, siguiendo el mismo tratamiento que INC-01.

**Decisión:** Se pospone. Al estar en código anterior al periodo de código nuevo, no afecta al Quality Gate, y una refactorización sin tiempo para revisarla con calma supondría un riesgo innecesario antes de la entrega.

---

### INC-15. Incidencias menores restantes

- **Reglas:** java:S1449 (5), java:S1641 (1), java:S3242 (1) y java:S105 (1).
- **Archivos:** PropertyService.java, UserService.java, NexovaUserDetailsService.java, Property.java, PropertyController.java y RentalplatformApplication.java.
- **Tipo:** Code Smell.
- **Severidad:** Minor.
- **Prioridad propuesta:** Baja.
- **Estado:** Pendiente.

**Problema:** Conversiones de mayúsculas y minúsculas sin indicar la configuración regional, un conjunto de valores de un enumerado que podría ser un EnumSet, un parámetro con un tipo más concreto del necesario y tabuladores en un archivo.

**Impacto:** No afectan al comportamiento de la aplicación.

**Decisión:** Se registran como deuda técnica de prioridad baja.

### INC-16. Formulario de publicación visible al buscar alojamientos

- **Origen:** Revisión manual de la aplicación antes de la entrega.
- **Archivos:** properties.html y owner-properties.html.
- **Tipo:** Defecto de usabilidad.
- **Tipo de mantenimiento:** Correctivo.
- **Prioridad propuesta:** Media.
- **Estado:** Resuelta e integrada en main mediante las PR #54 y #55.

**Problema:** Un propietario que entraba en "Alojamientos" para buscar veía en la misma página el formulario de publicar un inmueble, el buscador y el listado.

**Impacto:** No producía errores, pero mezclaba dos tareas distintas y confundía al propietario.

**Tratamiento realizado:** La página de inmuebles solo muestra el formulario cuando el propietario llega desde el botón "+ Publicar alojamiento" de "Mis propiedades", o cuando el envío del formulario tiene errores. En el resto de casos se muestran el buscador y el listado. El botón abre ahora /properties?publicar=true.

**Decisión:** Se corrige antes de la entrega porque solo afecta a dos plantillas HTML. No cambia el código Java ni las pruebas automatizadas, y no afecta a la cobertura.

**Verificación:** La prueba PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving detectó que la primera versión (PR #54) no mostraba el formulario con el error cuando no había un propietario identificado. La condición se corrigió en la PR #55: el formulario se muestra siempre que el envío tenga errores, ya que solo un propietario puede enviarlo. Tras la corrección se superan las 96 pruebas y el Quality Gate sigue en estado PASSED. El resto de casos se recoge en la prueba manual FP-18 del [Plan de Pruebas](../testing/TEST_PLAN.md).

### INC-17. Versión del plugin de SonarQube sin fijar

- **Origen:** Auditoría final en un clon limpio (S10).
- **Archivo:** pom.xml.
- **Tipo:** Configuración del build.
- **Tipo de mantenimiento:** Preventivo.
- **Prioridad propuesta:** Media.
- **Estado:** Resuelta en la rama release/auditoria-cierre.

**Problema:** Maven muestra el aviso "'build.plugins.plugin.version' for org.sonarsource.scanner.maven:sonar-maven-plugin is missing". El plugin de SonarQube se declaraba sin versión.

**Impacto:** El build funciona, pero cada ejecución puede descargar una versión distinta del plugin y Maven advierte de que versiones futuras podrían dejar de aceptar el proyecto.

**Tratamiento realizado:** Se fija la versión 5.9.0.7382, la que Maven ya estaba usando, por lo que no cambia el comportamiento del análisis.

**Verificación:** Nueva ejecución de `clean verify sonar:sonar` sobre la rama el 22/12/2026: Maven ya no muestra el aviso, usa sonar-maven-plugin 5.9.0.7382, las 96 pruebas se superan y el resultado es BUILD SUCCESS ([evidencia](../evidences/s10/verify_inc17.txt)).

---
## 5. Resumen de priorización

| Incidencia | Cantidad inicial | Prioridad propuesta | Acción | Estado |
|---|---:|---|---|---|
| INC-01. Complejidad cognitiva | 1 | Alta | Extraer validaciones de fechas | Resuelta y verificada |
| INC-02. Literal properties | 1 | Media | Centralizar literal | Resuelta y verificada |
| INC-03. Literal error | 1 | Media | Centralizar literal | Pendiente |
| INC-04. Excepción genérica | 1 | Media | Revisar declaración | Regla desactivada en el servidor |
| INC-05. Excepción innecesaria | 1 | Media | Analizar junto con INC-04 | Regla desactivada en el servidor |
| INC-06. Lambdas en pruebas | 2 | Media | Mejorar precisión de las pruebas | Regla desactivada en el servidor |
| INC-07. Parametrización de pruebas | 1 | Baja | Valorar refactorización posterior | Pendiente |
| INC-08. Nombre del paquete Web | 6 | Baja | Renombrar el paquete | Resuelta y verificada |
| INC-09. Security Hotspot | 1 | Alta | Limitar la longitud y reescribir la expresión regular | Resuelta y verificada |
| INC-10. Error en publicación de inmuebles | 1 | Alta | Inicializar los filtros de la vista | Resuelta |
| INC-11. Incidencias en UserServiceTest | 22 | Baja | Mejorar mensajes y nombres de las pruebas | Reglas desactivadas en el servidor |
| INC-12. Literales en ReservationController | 4 | Media | Centralizar literales | Resuelta y verificada |
| INC-13. Incidencias en las pruebas de cancelación y favoritos | 13 | Baja | Mejorar mensajes y nombres de las pruebas | Reglas desactivadas en el servidor |
| INC-14. Complejidad de PropertyService.save | 2 | Media | Extraer validaciones | Pendiente |
| INC-15. Incidencias menores restantes | 8 | Baja | Correcciones puntuales | Pendiente |
| INC-16. Formulario de publicación visible al buscar | 1 | Media | Separar publicar y buscar en la vista | Resuelta |
| INC-17. Versión del plugin de SonarQube sin fijar | 1 | Media | Fijar la versión en el pom.xml | Resuelta |

### Evolución de las incidencias

| Indicador | Línea base S8 | Después de la intervención |
|---|---:|---:|
| Code Smells pendientes | 14 | 13 |
| Security Hotspots pendientes | 1 | 1 |
| Incidencias pendientes de prioridad alta | 2 | 1 |
| Incidencias pendientes de prioridad media | 6 | 6 |
| Incidencias pendientes de prioridad baja | 7 | 7 |
| Total de incidencias pendientes, incluyendo Hotspots | 15 | 14 |
| Deuda técnica estimada | 2 h 13 min | 2 h 7 min |

### Evolución de las incidencias en S9

| Indicador | Antes (3712a6d) | Después (987d2e0) | Evolución |
|---|---:|---:|---|
| Security Hotspots pendientes | 1 | 0 | -1 |
| Bugs | 0 | 0 | Sin cambios |
| Code Smells | 184 | 207 | +23 |
| Incidencias en UserService.java | 6 | 6 | Sin cambios |
| Deuda técnica estimada | 18 h 40 min | 20 h 35 min | +1 h 55 min |

Los valores de S9 no son comparables con los de S8, porque el Quality Profile y el Quality Gate se modificaron entre ambas sesiones. Los dos análisis de S9 se realizaron el 19/12/2026 con la misma configuración.

El aumento de Code Smells se debe a las 22 incidencias de UserServiceTest (INC-11) y a una incidencia en PropertyController.java (INC-10).

### Evolución de las incidencias en la revisión previa a la entrega

| Indicador | Antes (6f486e9) | Después (116abf8) | Evolución |
|---|---:|---:|---|
| Incidencias Critical del código nuevo | 6 | 1 | -5 |
| Incidencias del código nuevo | 112 | 107 | -5 |
| Code Smells | 177 | 172 | -5 |
| Deuda técnica estimada | 16 h 28 min | 15 h 28 min | -1 h |
| Ratio de deuda técnica | 2,2 % | 2,1 % | -0,1 puntos porcentuales |
| Pruebas automatizadas | 74 | 74 | Sin cambios |

Los dos análisis se realizaron el 20/12/2026 con el mismo Quality Profile y Quality Gate (Software&Solutions).

### Evolución de las incidencias en la revisión final

| Indicador | Antes (9951c81) | Después (7970b7d) | Evolución |
|---|---:|---:|---|
| Code Smells | 39 | 12 | -27 |
| Incidencias del código nuevo | 21 | 0 | -21 |
| Incidencias Critical del código nuevo | 1 | 0 | -1 |
| Deuda técnica estimada | 6 h 8 min | 1 h 22 min | -4 h 46 min |
| Ratio de deuda técnica | 0,8 % | 0,2 % | -0,6 puntos porcentuales |
| Pruebas automatizadas | 74 | 96 | +22 |
| Quality Gate | FAILED | PASSED | Superado |

Los dos análisis se realizaron el 22/12/2026, ya con la configuración actualizada del servidor. Entre el análisis de 116abf8 y el de 9951c81 los Code Smells pasaron de 172 a 39 sin cambios en el código, por la desactivación de reglas en el Quality Profile.

Las 12 incidencias restantes corresponden a INC-03, INC-07, INC-14 e INC-15, todas en código anterior al periodo de código nuevo.

### Valoración general

La intervención realizada durante S8 ha permitido resolver INC-01, reduciendo el número de incidencias de mantenibilidad y la deuda técnica estimada.

La corrección se integró en main mediante la PR #43, revisada y aprobada por Pablo Ahijón Hormigos.

Durante S9 se ha resuelto INC-09, eliminando el único Security Hotspot del proyecto. También se ha corregido el defecto INC-10, detectado durante la verificación.

La intervención introduce nuevas incidencias de mantenibilidad en las pruebas, registradas como INC-11.

En la revisión previa a la entrega se han resuelto INC-02 e INC-12, que eran 5 de las 6 incidencias Critical del código nuevo. Las nuevas pruebas de cancelación y favoritos introducen incidencias menores, registradas como INC-13.

En la revisión final se ha resuelto INC-08 y se han corregido las incidencias detectadas con la nueva configuración del servidor en el código nuevo: archivos package-info.java, salto de línea final, compilación de la expresión regular del correo, complejidad de ReservationService.create(...), separación de confirmar y rechazar solicitudes, y números mágicos. Con las pruebas de los controladores, el Quality Gate pasa a estado PASSED.

Antes de la entrega se ha corregido también INC-16, un defecto de usabilidad detectado al probar la aplicación, sin cambios en el código Java ni en las métricas de SonarQube.

En la auditoría final se detectó y corrigió INC-17, la versión sin fijar del plugin de SonarQube.

Las incidencias restantes (INC-03, INC-07, INC-14 e INC-15) se aceptan como deuda técnica y quedan abiertas en la issue #57. Si se tratan en el futuro, será según su impacto real, esfuerzo y riesgo, y con aprobación humana previa.

La evolución global de las métricas de calidad se recoge en los apartados 15 a 18 del [Plan de Calidad](QUALITY_PLAN.md).

---

## 6. Diagnóstico humano previo a la intervención con IA (S8)

### Incidencia seleccionada: INC-01

- **Regla:** java:S3776.
- **Archivo:** PropertyService.java.
- **Método:** search().
- **Complejidad cognitiva inicial:** 16.
- **Límite establecido:** 15.

### Causa del problema

El método search() concentra la validación de las fechas de búsqueda y el filtrado de alojamientos mediante múltiples condiciones lógicas.

### Impacto

La concentración de responsabilidades dificulta la comprensión y el mantenimiento del método, especialmente ante futuras modificaciones de los criterios de búsqueda.

No se ha identificado un defecto funcional asociado directamente a esta incidencia.

### Propuesta humana inicial

Extraer la validación de las fechas a un método privado independiente, manteniendo los filtros de búsqueda y el comportamiento funcional existente.

### Riesgos

- Alterar las validaciones de las fechas.
- Modificar involuntariamente los resultados de búsqueda.
- Cambiar las excepciones o sus mensajes.

### Verificación prevista

- Comprobar las validaciones de fechas.
- Comprobar los filtros de búsqueda y disponibilidad.
- Ejecutar las pruebas automatizadas mediante Maven.
- Realizar un nuevo análisis de SonarQube.
- Comparar los resultados con la línea base de S8.

### Justificación de la selección

Se seleccionó esta incidencia por afectar a una funcionalidad relevante de Nexova y presentar una causa concreta, localizada y comprensible.

La intervención propuesta permitía mejorar la mantenibilidad mediante un cambio acotado y verificable, sin añadir nuevas funcionalidades.

Este apartado conserva el diagnóstico humano realizado antes de solicitar el análisis al agente de IA. La decisión posterior y el tratamiento realizado se documentan en INC-01 y en la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

## 7. Análisis asistido por IA e intervención realizada

### Incidencia seleccionada

INC-01 — Complejidad cognitiva del método search() de PropertyService.java.

### Herramienta utilizada

OpenAI Codex, aplicando la skill Software quality analysis definida en AGENTS.md.

### Decisión adoptada

Tras comparar el diagnóstico humano con la propuesta del agente, se aprobó una refactorización acotada consistente en extraer las validaciones de fechas a un método privado independiente.

La intervención se realizó después de incorporar y verificar las pruebas de regresión necesarias.

### Resultado

- Incidencia resuelta y verificada mediante SonarQube.
- Nueve pruebas de regresión incorporadas.
- 20 pruebas automatizadas superadas antes y después de la refactorización.
- Commit de refactorización: e3156b1.
- Integrada en main mediante la PR #43.

### Trazabilidad de la intervención

El análisis completo del agente, el prompt utilizado, la comparación humano–agente, el plan aprobado, la revisión del código y las evidencias de verificación se documentan en:

[AI-03 — Hito 3 · Mantenimiento de la calidad con IA agéntica](../ai/AI-03-hito-mantenimiento-calidad.md).

La evolución global de la calidad se recoge en el apartado 15 del [Plan de Calidad](QUALITY_PLAN.md).

La intervención realizada durante S8 constituye un avance del Hito 3, cuyo desarrollo y cierre definitivo se completarán durante S9 y S10.

---

## 8. Diagnóstico humano previo a la intervención con IA (S9)

### Incidencia seleccionada: INC-09

- **Regla:** java:S5852 — Expresiones regulares potencialmente lentas.
- **Tipo:** Security Hotspot (Denial of Service).
- **Archivo:** UserService.java.
- **Método:** register(User user), línea 43.
- **Elemento afectado:** constante EMAIL_PATTERN.
- **Commit analizado:** 3712a6d (main).

### Causa del problema

La validación del correo electrónico utiliza la expresión regular `^[^@\s]+@[^@\s]+\.[^@\s]+$`.

En la parte del dominio, el bloque `[^@\s]+` también acepta puntos, por lo que se solapa con el `\.` que aparece a continuación. Ante un correo muy largo que no contiene ningún punto en el dominio, el motor de expresiones regulares prueba un gran número de combinaciones antes de rechazar la entrada (backtracking), y el tiempo de validación crece de forma cuadrática con la longitud.

Además, el servidor no limita la longitud del correo antes de aplicar la expresión regular. El atributo `type="email"` del formulario solo actúa en el navegador y puede evitarse enviando la petición directamente.

### Impacto

Una petición de registro con un correo de varios miles de caracteres podría consumir un tiempo de CPU elevado y afectar a la disponibilidad de la aplicación.

Con correos de longitud normal la validación funciona correctamente y no se ha identificado ningún defecto funcional asociado.

### Alternativas consideradas

| Alternativa | Valoración |
|---|---|
| 1. Limitar la longitud del correo a 254 caracteres antes de aplicar la expresión regular | Acota el coste de la validación y coincide con la longitud máxima habitual de un correo electrónico |
| 2. Reescribir la expresión regular eliminando el solapamiento | Elimina la causa del backtracking manteniendo una validación equivalente |
| 3. Sustituir la expresión regular por una validación manual (indexOf / lastIndexOf) | Descartada: supone reescribir más código del necesario y aumenta el riesgo de cambiar el comportamiento |
| 4. Marcar el Security Hotspot como seguro | Descartada: el riesgo existe y no puede justificarse sin modificar el código |

### Propuesta humana inicial

Combinar las alternativas 1 y 2:

- Comprobar que el correo no supera los 254 caracteres antes de aplicar la expresión regular.
- Reescribir la expresión regular sin solapamiento, por ejemplo: `^[^@\s]+@[^@\s.]+(\.[^@\s.]+)+$`.

### Qué no se va a modificar

- El resto de validaciones del método register().
- Los mensajes de error existentes.
- El formulario de registro.
- La entidad User.

### Riesgos

- Rechazar correos que actualmente se aceptan, como `a@.b.c` o `a@b..c`, que no son direcciones válidas.
- Aceptar involuntariamente correos que actualmente se rechazan.
- Modificar los mensajes de error mostrados al usuario.

### Verificación prevista

- Pruebas con correos válidos.
- Pruebas con correos inválidos, incluyendo un correo de 255 caracteres.
- Prueba de tiempo de ejecución con una entrada maliciosa.
- Ejecución de `.\mvnw.cmd clean verify`.
- Nuevo análisis de SonarQube y comparación con la línea base de S8.

### Justificación de la selección

La justificación de la selección de INC-09 se recoge en su ficha del apartado 4.

Este apartado conserva el diagnóstico humano realizado antes de solicitar el análisis al agente de IA. La comparación con la propuesta del agente y la decisión final se documentan en el apartado 14 de la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

---

## 9. Análisis asistido por IA e intervención realizada (S9)

### Incidencia seleccionada

INC-09 — Expresión regular potencialmente lenta en el método register() de UserService.java.

### Herramienta utilizada

Claude (Anthropic), aplicando la skill Software quality analysis definida en AGENTS.md.

### Decisión adoptada

Tras comparar el diagnóstico humano con la propuesta del agente, se aprobó limitar la longitud del correo a 254 caracteres y reescribir la expresión regular sin solapamiento.

El agente corrigió el caso de entrada que provoca el backtracking indicado en el diagnóstico humano. El equipo revisó la corrección y la aceptó.

La intervención se realizó después de incorporar las pruebas de regresión y comprobar que las nuevas pruebas fallaban con el código original.

### Ampliación del plan

El análisis posterior a la refactorización detectó la incidencia java:S5998 en la nueva expresión regular. Se aprobó una corrección adicional, limitada a hacer posesivo el grupo repetido.

### Resultado

- INC-09 resuelta y verificada mediante SonarQube.
- 17 pruebas de regresión incorporadas.
- 37 pruebas automatizadas superadas después de la refactorización.
- Security Hotspots: de 1 a 0.
- Calificación de revisión de seguridad: de E a A.
- Commits de refactorización: 26eac04 y 987d2e0.
- Integrada en main mediante las PR #45 y #46, revisadas e integradas por Hugo Fernández Blanco.

### Trazabilidad de la intervención

El análisis completo del agente, el prompt utilizado, la comparación humano–agente, el plan aprobado y su ampliación, la implementación y las evidencias de verificación se documentan en el apartado 14 de la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

La evolución global de la calidad se recoge en el apartado 16 del [Plan de Calidad](QUALITY_PLAN.md).
