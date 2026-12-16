# Registro de incidencias de calidad — Nexova

## 1. Identificación

- **Equipo:** Nexova (Grupo 05).
- **Sesión:** S8 y S9.
- **Fecha de los análisis:** 09/12/2026.
- **Última actualización:** 16/12/2026.
- **Herramienta:** SonarQube.
- **Commit de la línea base:** 812203f.
- **Commit posterior a la intervención:** e3156b1.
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
- **Estado:** Resuelta y verificada. Pendiente de integración en main.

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

**Decisión:** Pendiente de aprobación.

**Evidencia:** [Incidencia de literales duplicados en PropertyController](../evidences/s8/incidencia_literal_properties.png).

**Resultado:** Pendiente de intervención y verificación.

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

**Decisión:** Pendiente de aprobación.

**Evidencia:** [Incidencia de literales duplicados en AvailabilityController](../evidences/s8/incidencia_literal_error.png).

**Resultado:** Pendiente de intervención y verificación.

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

**Decisión:** Pendiente de aprobación. Se propone analizar conjuntamente con INC-05.

**Evidencia:** [Incidencia de excepción genérica](../evidences/s8/incidencia_excepcion_generica.png).

**Resultado:** Pendiente de intervención y verificación.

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

**Decisión:** Pendiente de aprobación. Se propone analizar conjuntamente con INC-04.

**Evidencia:** [Incidencia de excepción innecesaria](../evidences/s8/incidencia_excepcion_innecesaria.png).

**Resultado:** Pendiente de intervención y verificación.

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

**Decisión:** Pendiente de aprobación.

**Evidencia:**

- [Incidencia en la línea 57](../evidences/s8/incidencia_lambda_57.png).
- [Incidencia en la línea 59](../evidences/s8/incidencia_lambda_59.png).

**Resultado:** Pendiente de intervención y verificación.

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

**Decisión:** Pendiente de aprobación.

**Evidencia:** [Incidencia de parametrización de pruebas](../evidences/s8/incidencia_pruebas_parametrizadas.png).

**Resultado:** Pendiente de intervención y verificación.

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

**Decisión:** Pendiente de aprobación.

**Evidencia:** [Incidencia representativa del nombre del paquete](../evidences/s8/incidencia_nombre_paquete.png).

**Resultado:** Pendiente de intervención y verificación.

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
- **Estado:** Seleccionada como objetivo de mantenimiento de S9.

**Problema:** La expresión regular utilizada para validar el correo electrónico durante el registro de usuarios podría presentar un tiempo de ejecución excesivo ante determinadas entradas.

**Impacto:** Podría provocar un consumo excesivo de recursos y afectar a la disponibilidad de la aplicación. No se ha confirmado la existencia de una vulnerabilidad real.

**Propuesta:** Revisar la expresión regular EMAIL_PATTERN, comprobar las restricciones de longitud de las entradas y valorar alternativas de validación más seguras si se confirma el riesgo.

**Decisión:** Seleccionada como objetivo de la intervención de mantenimiento del Hito 3 durante S9. El tratamiento definitivo queda pendiente del diagnóstico humano, el análisis agéntico y la aprobación del plan por el equipo.

**Justificación de la selección:**

- Es la única incidencia pendiente con prioridad alta.
- Afecta a un flujo funcional relevante: el registro de usuarios.
- Mantiene la calificación de revisión de seguridad en E mientras no se revise.
- La causa está localizada en una única constante y un único método.
- Permite un cambio acotado y verificable mediante pruebas de regresión y un nuevo análisis de SonarQube.
- Exige una decisión justificada entre varias alternativas: modificar la expresión regular, limitar la longitud de la entrada, sustituirla por otra validación o marcar el hotspot como seguro.

**Evidencia:** [Security Hotspot detectado](../evidences/s8/security_hotspot.png).

**Resultado:** Pendiente de evaluación del riesgo y verificación.

---
## 5. Resumen de priorización

| Incidencia | Cantidad inicial | Prioridad propuesta | Acción | Estado |
|---|---:|---|---|---|
| INC-01. Complejidad cognitiva | 1 | Alta | Extraer validaciones de fechas | Resuelta y verificada |
| INC-02. Literal properties | 1 | Media | Centralizar literal | Pendiente |
| INC-03. Literal error | 1 | Media | Centralizar literal | Pendiente |
| INC-04. Excepción genérica | 1 | Media | Revisar declaración | Pendiente |
| INC-05. Excepción innecesaria | 1 | Media | Analizar junto con INC-04 | Pendiente |
| INC-06. Lambdas en pruebas | 2 | Media | Mejorar precisión de las pruebas | Pendiente |
| INC-07. Parametrización de pruebas | 1 | Baja | Valorar refactorización posterior | Pendiente |
| INC-08. Nombre del paquete Web | 6 | Baja | Valorar cambio de nombre | Pendiente |
| INC-09. Security Hotspot | 1 | Alta | Evaluar el riesgo de seguridad | Seleccionada para S9 |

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

### Valoración general

La intervención realizada durante S8 ha permitido resolver INC-01, reduciendo el número de incidencias de mantenibilidad y la deuda técnica estimada.

La integración de esta corrección en main queda pendiente de la revisión de la Pull Request.

Se mantiene como prioridad alta la revisión del Security Hotspot de UserService.java.

Las incidencias restantes deberán tratarse según su impacto real, esfuerzo y riesgo, previa aprobación humana.

La evolución global de las métricas de calidad se recoge en el apartado 15 del [Plan de Calidad](QUALITY_PLAN.md).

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
- Integración en main pendiente.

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
