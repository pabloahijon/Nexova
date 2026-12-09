# Registro de incidencias de calidad — Nexova

## 1. Identificación

- **Equipo:** Nexova (Grupo 05).
- **Sesión:** S8.
- **Fecha del análisis:** 09/12/2026.
- **Herramienta:** SonarQube.

## 2. Objetivo

Este documento recoge las incidencias de calidad detectadas mediante SonarQube, su análisis, priorización y las decisiones adoptadas por el equipo.

El objetivo no es corregir automáticamente todas las incidencias, sino evaluar su impacto real sobre el proyecto y justificar las acciones de mejora.

Documento relacionado: [Plan de Calidad](QUALITY_PLAN.md).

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
- **Archivo y línea:** PropertyService.java, línea 78.
- **Método:** search(PropertySearch c).
- **Tipo:** Code Smell.
- **Severidad:** Critical.
- **Esfuerzo estimado:** 6 minutos.
- **Prioridad propuesta:** Alta.

**Problema:** El método search concentra numerosas validaciones y filtros, alcanzando una complejidad cognitiva de 16 frente al máximo permitido de 15.

**Impacto:** Dificulta la comprensión y el mantenimiento de la lógica de búsqueda de inmuebles, aumentando el riesgo de introducir errores al modificarla. Se considera de prioridad alta por afectar a una funcionalidad relevante del proyecto.

**Propuesta:** Extraer validaciones y condiciones de filtrado a métodos auxiliares, manteniendo el comportamiento original.

**Decisión:** Pendiente de aprobación. Se considera una posible candidata para el Hito 3.

**Evidencia:** [Incidencia de complejidad cognitiva](../evidences/s8/incidencia_complejidad_cognitiva.png).

**Resultado:** Pendiente de intervención y verificación.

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

---### INC-09. Expresión regular en UserService

- **Regla:** java:S5852 — Uso de expresiones regulares potencialmente lentas.
- **Archivo y línea:** UserService.java, línea 43.
- **Método:** register(User user).
- **Tipo:** Security Hotspot.
- **Categoría:** Denial of Service (DoS).
- **Prioridad de revisión de SonarQube:** Medium.
- **Prioridad propuesta:** Alta.

**Problema:** La expresión regular utilizada para validar el correo electrónico durante el registro de usuarios podría presentar un tiempo de ejecución excesivo ante determinadas entradas.

**Impacto:** Podría provocar un consumo excesivo de recursos y afectar a la disponibilidad de la aplicación. No se ha confirmado la existencia de una vulnerabilidad real.

**Propuesta:** Revisar la expresión regular EMAIL_PATTERN, comprobar las restricciones de longitud de las entradas y valorar alternativas de validación más seguras si se confirma el riesgo.

**Decisión:** Pendiente de revisión y aprobación por el equipo.

**Evidencia:** [Security Hotspot detectado](../evidences/s8/security_hotspot.png).

**Resultado:** Pendiente de evaluación del riesgo y verificación.

---
## 5. Resumen de priorización

| Incidencia | Cantidad | Prioridad propuesta | Acción propuesta |
|---|---:|---|---|
| INC-01. Complejidad cognitiva | 1 | Alta | Valorar refactorización para el Hito 3 |
| INC-02. Literal properties | 1 | Media | Centralizar literal |
| INC-03. Literal error | 1 | Media | Centralizar literal |
| INC-04. Excepción genérica | 1 | Media | Revisar declaración |
| INC-05. Excepción innecesaria | 1 | Media | Analizar junto con INC-04 |
| INC-06. Lambdas en pruebas | 2 | Media | Mejorar precisión de las pruebas |
| INC-07. Parametrización de pruebas | 1 | Baja | Valorar refactorización posterior |
| INC-08. Nombre del paquete Web | 6 | Baja | Valorar cambio de nombre |
| INC-09. Security Hotspot | 1 | Alta | Evaluar el riesgo de seguridad |

### Valoración general

El análisis ha identificado 14 Code Smells y un Security Hotspot, distribuidos según la prioridad propuesta:

- Prioridad alta: 2.
- Prioridad media: 6.
- Prioridad baja: 7.

La deuda técnica estimada por SonarQube para los Code Smells es de 2 horas y 13 minutos.
Se propone prestar especial atención a la complejidad cognitiva de PropertyService y a la revisión del Security Hotspot de UserService.
Las prioridades y acciones propuestas deberán ser revisadas y aprobadas por el equipo antes de realizar modificaciones en el código.

## 6. Diagnóstico humano previo a la intervención con IA

### Incidencia seleccionada: INC-01

- **Regla:** java:S3776.
- **Archivo:** PropertyService.java.
- **Método:** search().
- **Complejidad cognitiva actual:** 16.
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

Se selecciona esta incidencia como candidata para el Hito 3 porque afecta a una funcionalidad relevante de Nexova.

## 7. Análisis asistido por IA

### Incidencia analizada

INC-01 — Complejidad cognitiva del método search() de PropertyService.java.

### Propuesta del agente

El agente ha aplicado la skill Software quality analysis definida en AGENTS.md.

Su propuesta consiste en extraer la validación de fechas a un método privado independiente, conservando el
comportamiento funcional existente.

Estima una reducción de la complejidad cognitiva de search() de 16 a 11 puntos, pendiente de verificar
mediante un nuevo análisis de SonarQube.

También propone ampliar las pruebas de regresión para comprobar las fechas, los filtros de búsqueda y la
disponibilidad de los alojamientos.

### Comparación con el diagnóstico humano

La propuesta del agente coincide con el diagnóstico humano inicial y aporta una identificación más detallada
de los riesgos y las pruebas de regresión necesarias.

### Decisión humana propuesta

Aceptar la propuesta del agente y seleccionar INC-01 como candidata para el Hito 3, pendiente de aprobación por el equipo.
Se prioriza una refactorización acotada frente a una reestructuración completa del método.

### Justificación

La intervención permite mejorar la mantenibilidad de una funcionalidad relevante sin introducir nuevos
requisitos ni modificar su comportamiento.

### Evidencia

- [Análisis del agente de IA - Parte 1](../evidences/s8/analisis_ia_complejidad_cognitiva_1.png).
- [Análisis del agente de IA - Parte 2](../evidences/s8/analisis_ia_complejidad_cognitiva_2.png).
- [Análisis del agente de IA - Parte 3](../evidences/s8/analisis_ia_complejidad_cognitiva_3.png).
- [Análisis del agente de IA - Parte 4](../evidences/s8/analisis_ia_complejidad_cognitiva_4.png).

### Resultado

Análisis completado. No se ha modificado el código de producción.
La refactorización y su verificación quedan pendientes de la intervención correspondiente.