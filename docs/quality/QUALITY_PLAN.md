# Plan de Calidad — Nexova

> **Objetivo:** definir qué entendemos por calidad en el proyecto,
> identificar los problemas, limitaciones y deuda técnica conocidos
> y planificar las acciones de mejora.

Esta versión incorpora los resultados del análisis de SonarQube realizado durante la sesión S8, la línea base de calidad, la priorización de incidencias y la preparación del Hito 3.

El Plan de Calidad se actualizará conforme evolucione el proyecto y se evaluará íntegramente en la entrega final.

## 1. Identificación

- **Equipo / empresa:** Nexova (Grupo 05).
- **Fecha:** 09/12/2026.
- **Versión del documento:** 0.2
- **Responsable de mantener el plan:** Pendiente de confirmar por el equipo.
- **Sprint actual del equipo:** Sprint 5 - Gestión de Reservas y Pagos.

---

## 2. Alcance del Plan de Calidad

Este plan se aplica al estado actual de Nexova y se irá
actualizando a medida que se incorporen nuevas funcionalidades
y técnicas de verificación y mejora de la calidad.

En este momento se centra en:

- Fiabilidad de los flujos funcionales implementados.
- Mantenibilidad de la arquitectura y del código.
- Coherencia entre modelo, código y documentación.
- Gestión correcta de configuración e integración.
- Visibilidad y seguimiento de la deuda técnica, limitaciones
  y problemas conocidos.
- Protección de credenciales y datos sensibles.
- Verificación automatizada mediante JUnit, Maven y Surefire.
- Medición de la cobertura de pruebas mediante JaCoCo.
- Análisis de la calidad del código mediante SonarQube.
- Identificación, análisis y priorización de incidencias.
- Preparación de las actividades de mantenimiento y
  refactorización correspondientes al Hito 3.

Durante la sesión S8 se establece una línea base de calidad
mediante SonarQube, que servirá como referencia para evaluar
la evolución del proyecto y comprobar el efecto de las
acciones de mejora realizadas.

---

## 3. Objetivos de calidad

### 3.1. Fiabilidad

Objetivo:

> Los flujos funcionales implementados deben poder ejecutarse de forma repetible y sin errores no controlados.

Criterios actuales:

- La aplicación arranca correctamente desde `main`.
- El build desde limpio finaliza correctamente mediante Maven.
- Todas las pruebas automatizadas deben ejecutarse sin fallos ni errores.
- Los datos persistentes se guardan y recuperan correctamente.
- Las entradas inválidas reciben un tratamiento controlado.
- Los errores conocidos no se ocultan.
- Se revisan los posibles defectos detectados por SonarQube.
- Se mejora progresivamente la cobertura de las pruebas.
- Se establece como objetivo una cobertura del código nuevo de al menos el 60 %.
- Se establece como objetivo una cobertura global de condiciones de al menos el 60 %.

---

### 3.2. Mantenibilidad

Objetivo:

> El código debe mantener una estructura comprensible y coherente con la arquitectura definida.

Criterios actuales:

- Separación clara entre Controller, Service, Repository y entidades.
- La lógica de negocio no se concentra en los controladores.
- Las clases y métodos tienen responsabilidades acotadas.
- Las issues se mantienen con un alcance razonable.
- Los cambios incluidos en una PR son comprensibles y están relacionados con su issue.
- Las decisiones técnicas relevantes quedan documentadas.
- Se analizan y priorizan los problemas de mantenibilidad detectados por SonarQube.
- Se establece como objetivo no introducir nuevas incidencias en el código nuevo.
- Se establece como objetivo reducir el número total de Code Smells a un máximo de 10.
- Se realiza un seguimiento de la deuda técnica y de su evolución.
- Las refactorizaciones deben mantener el comportamiento funcional de la aplicación.

---

### 3.3. Trazabilidad y configuración

Objetivo:

> Todo cambio relevante debe poder seguirse desde su requisito o issue hasta su integración.

Criterios actuales:

- Cada funcionalidad relevante tiene una issue.
- Las ramas siguen la convención del proyecto.
- Los cambios se registran mediante commits con mensajes descriptivos.
- Existe una Pull Request para integrar cambios.
- Otra persona revisa la PR.
- `main` no recibe cambios directos injustificados.
- GitHub Project refleja el estado real del trabajo.
- La versión entregada puede identificarse y recuperarse.
- Los análisis de SonarQube se relacionan con una fecha y un commit concreto.
- Las evidencias de verificación y calidad se almacenan en el repositorio.

---

### 3.4. Seguridad básica

Objetivo:

> El repositorio no debe contener información sensible ni configuraciones inseguras evidentes.

Criterios actuales:

- No se versionan contraseñas.
- No se versionan tokens.
- No se incluyen códigos temporales de autenticación.
- No se incluyen datos personales innecesarios.
- Los archivos locales o sensibles se excluyen mediante `.gitignore` cuando corresponda.
- El token de SonarQube se configura mediante una variable de entorno.
- Se revisan las vulnerabilidades y Security Hotspots detectados por SonarQube.
- Las decisiones relacionadas con la seguridad quedan justificadas y documentadas.

---

### 3.5. Usabilidad mínima

Objetivo:

> La interfaz puede ser sencilla, pero debe permitir demostrar correctamente los casos de uso implementados.

Criterios actuales:

- Los flujos principales son accesibles.
- Los formularios muestran los campos necesarios.
- Los mensajes de error son comprensibles.
- El resultado de una operación puede comprobarse.
- La demo puede repetirse desde una versión recuperada de `main`.
- Las nuevas funcionalidades mantienen una interfaz coherente con el resto de la aplicación.
- Las mejoras de calidad no deben perjudicar la experiencia del usuario.

---

## 4. Problemas, limitaciones y aspectos pendientes

Tras el análisis realizado mediante SonarQube durante la sesión S8, se han identificado los siguientes problemas y aspectos pendientes relacionados con la calidad del proyecto.

| Aspecto pendiente | Tipo | Acción prevista | Responsable | Estado |
|---|---|---|---|---|
| Quality Gate no superado | Calidad | Analizar las condiciones incumplidas y planificar acciones de mejora | Por asignar | Pendiente |
| Cobertura del código nuevo del 34,5 % | Verificación | Incorporar pruebas sobre las nuevas funcionalidades | Por asignar | Pendiente |
| Cobertura global de condiciones del 19,2 % | Verificación | Ampliar las pruebas de condiciones y casos límite | Por asignar | Pendiente |
| 14 Code Smells detectados | Mantenibilidad | Analizar y priorizar las incidencias de SonarQube | Por asignar | Pendiente |
| 2 incidencias en código nuevo | Mantenibilidad | Revisar las incidencias y valorar su corrección | Por asignar | Pendiente |
| Complejidad cognitiva de 16 en PropertyService.java | Diseño | Evaluar una posible refactorización del método afectado | Por asignar | Pendiente |
| Literales duplicados en los controladores | Mantenibilidad | Valorar la utilización de constantes | Por asignar | Pendiente |
| Nombre del paquete Web con mayúscula | Convenciones | Valorar el cambio de nombre del paquete y sus referencias | Por asignar | Pendiente |
| Gestión de excepciones mejorable en SecurityConfig.java | Mantenibilidad | Revisar las declaraciones y el uso de excepciones | Por asignar | Pendiente |
| Lambdas con varias invocaciones en las pruebas | Verificación | Revisar las aserciones y las operaciones que pueden lanzar excepciones | Por asignar | Pendiente |
| Pruebas unitarias susceptibles de parametrización | Mantenibilidad | Evaluar la parametrización sin perder casos de prueba | Por asignar | Pendiente |
| Security Hotspot en UserService.java | Seguridad | Revisar el riesgo asociado a la expresión regular utilizada | Por asignar | Pendiente |

Los problemas identificados se analizarán teniendo en cuenta su impacto real sobre el proyecto, y no únicamente la severidad asignada automáticamente por SonarQube.

Las decisiones de corrección, aceptación o aplazamiento deberán estar justificadas y contar con la aprobación del equipo.

---

## 5. Deuda técnica conocida

Durante la sesión S8 se ha realizado un análisis de calidad
mediante SonarQube que ha permitido identificar y cuantificar
la deuda técnica existente en Nexova.

### 5.1. Deuda técnica detectada por SonarQube

| Métrica | Código nuevo | Código completo |
|---|---|---|
| Code Smells | 2 | 14 |
| Deuda técnica estimada | 20 minutos | 2 horas y 13 minutos |
| Ratio de deuda técnica | 0,0 % | 0,5 % |
| Calificación de mantenibilidad | A | A |

Aunque la calificación de mantenibilidad es A, existen
incidencias que deben analizarse para evitar que la deuda
técnica aumente conforme evoluciona el proyecto.

El esfuerzo indicado por SonarQube constituye una estimación
y no representa necesariamente el tiempo real necesario
para corregir las incidencias.

### 5.2. Gestión de la deuda técnica

Las incidencias detectadas se analizarán individualmente para determinar su impacto, prioridad y posible tratamiento.

El equipo decidirá qué incidencias deben corregirse de forma prioritaria y cuáles pueden aplazarse justificadamente.

| Deuda técnica aplazada | Motivo por el que se pospone | Prioridad | Acción futura |
|---|---|---|---|
| Pendiente de determinar | Pendiente de análisis y decisión del equipo | Por determinar | Revisar durante la sesión S8 |

Esta tabla se actualizará una vez realizado el análisis
y la priorización de las incidencias.

### 5.3. Evidencias

- [Métricas de mantenibilidad y deuda técnica](../evidences/s8/baseline_maintainability.png).
- [Resultados globales de SonarQube](../evidences/s8/baseline_overall_code.png).

> La deuda técnica debe ser visible, justificada y planificada.

---

## 6. Criterios de revisión actuales

Antes de considerar una issue lista para integrarse, se comprobará:

- [ ] Tiene criterios de aceptación.
- [ ] El cambio es trazable y está correctamente aislado cuando corresponde.
- [ ] El código compila.
- [ ] El proyecto ejecuta correctamente el comando `mvn clean verify`.
- [ ] Todas las pruebas automatizadas finalizan sin fallos ni errores.
- [ ] Se han incorporado o actualizado las pruebas necesarias.
- [ ] Se genera correctamente el informe de cobertura de JaCoCo.
- [ ] Se revisa el impacto del cambio sobre la cobertura de pruebas.
- [ ] Se revisan las incidencias de SonarQube cuando corresponde.
- [ ] Las condiciones incumplidas del Quality Gate quedan identificadas y justificadas.
- [ ] Las refactorizaciones mantienen el comportamiento funcional de la aplicación.
- [ ] Existe una Pull Request cuando el cambio vaya a integrarse en `main`.
- [ ] Otra persona ha revisado el cambio.
- [ ] El equipo comprende los cambios realizados.
- [ ] La documentación afectada está actualizada.
- [ ] El modelo está actualizado cuando corresponde.
- [ ] El uso relevante de IA está declarado.
- [ ] Las propuestas de la IA han sido revisadas por el equipo.
- [ ] No se han incluido credenciales o datos sensibles.

Las incidencias de calidad que no se corrijan inmediatamente deberán quedar registradas y justificadas, indicando su impacto y las acciones previstas para su tratamiento.

---

## 7. Acciones de mejora de la calidad

A partir de los resultados obtenidos durante las sesiones de pruebas, verificación automatizada y análisis de calidad, se establecen las siguientes acciones.

| Acción | Responsable | Fecha límite / sesión | Estado |
|---|---|---|---|
| Comprobar main desde limpio | Equipo | S8 | Realizado |
| Ejecutar las pruebas automatizadas mediante Maven | Equipo | S8 | Realizado |
| Generar el informe de cobertura de JaCoCo | Equipo | S8 | Realizado |
| Configurar SonarQube en el proyecto | Equipo | S8 | Realizado |
| Ejecutar el análisis actualizado de SonarQube | Equipo | S8 | Realizado |
| Obtener la línea base de calidad | Equipo | S8 | Realizado |
| Registrar las evidencias del análisis | Equipo | S8 | Realizado |
| Documentar la línea base en QUALITY_PLAN.md | Equipo | S8 | En progreso |
| Interpretar las condiciones incumplidas del Quality Gate | Equipo | S8 | En progreso |
| Analizar y priorizar las incidencias detectadas | Por asignar | S8 | Pendiente |
| Revisar el Security Hotspot detectado | Por asignar | S8 | Pendiente |
| Incorporar la skill de análisis de calidad en AGENTS.md | Por asignar | S8 | Pendiente |
| Analizar una incidencia con ayuda de IA agéntica | Por asignar | S8 | Pendiente |
| Registrar las decisiones sobre las incidencias | Por asignar | S8 | Pendiente |
| Seleccionar y justificar un candidato para el Hito 3 | Equipo | S8 | Pendiente |
| Mejorar la cobertura de las pruebas | Por asignar | Por planificar | Pendiente |
| Reducir la deuda técnica y las incidencias de mantenibilidad | Por asignar | Por planificar | Pendiente |
| Actualizar la planificación del proyecto | Equipo | S8 | Pendiente |
| Revisar la evolución de la calidad mediante un nuevo análisis | Por asignar | S9 | Pendiente |

El estado de estas acciones se actualizará conforme avance el proyecto. Las acciones de mejora deberán incorporarse a la planificación del equipo según su prioridad, impacto
y esfuerzo necesario.

---

## 8. Preparación para el siguiente bloque de trabajo

Tras las sesiones S6 y S7, Nexova dispone de pruebas automatizadas mediante JUnit, verificación mediante Maven y Surefire, y medición de cobertura mediante JaCoCo.

Durante la sesión S8 se ha incorporado SonarQube como herramienta de análisis de calidad y se ha obtenido una línea base que permite conocer el estado actual del proyecto.

Antes de la sesión S9, el equipo deberá:

- Analizar las incidencias detectadas por SonarQube.
- Comprender las reglas asociadas a cada incidencia.
- Evaluar su impacto real sobre el proyecto.
- Establecer prioridades de corrección.
- Identificar las incidencias que pueden aplazarse justificadamente.
- Seleccionar un candidato adecuado para el Hito 3.
- Realizar un diagnóstico humano previo a la intervención de la IA.
- Identificar los riesgos asociados a las posibles modificaciones.
- Determinar las pruebas necesarias para verificar que se mantiene
  el comportamiento funcional de la aplicación.

Estos elementos servirán como punto de partida para:

- **S9:** mantenimiento de la calidad y refactorización del código.
- **Hito 3:** mantenimiento y mejora de la calidad con IA agéntica.

Las mejoras realizadas deberán verificarse mediante las pruebas automatizadas y un nuevo análisis de SonarQube, comparando los resultados obtenidos con la línea base registrada durante la S8.

El equipo incorporará estas actividades a su planificación, teniendo en cuenta las prioridades de calidad.

---
---

## 9. Revisión del plan

El Plan de Calidad es un documento vivo que deberá actualizarse durante la evolución del proyecto.

Se revisará cuando:

- Se produzcan cambios relevantes en el alcance del proyecto.
- Se detecten nuevos problemas o limitaciones.
- Se identifique nueva deuda técnica.
- Se incorporen o modifiquen pruebas automatizadas.
- Se obtengan nuevos resultados de cobertura mediante JaCoCo.
- Se realicen nuevos análisis de SonarQube.
- Se produzcan cambios en las métricas de calidad.
- Se corrijan o aplacen incidencias de forma justificada.
- Se completen acciones de mejora de la calidad.
- Se realicen actividades de mantenimiento o refactorización.

Los resultados de los nuevos análisis de SonarQube se compararán con la línea base obtenida durante la sesión S8, registrando las mejoras, los problemas pendientes y las posibles regresiones.

### Próxima revisión prevista

- **Fecha / sesión:** S9.
- **Responsable:** Pendiente de asignación por el equipo.
- **Objetivo:** revisar la evolución de la calidad y los resultados de las acciones de mantenimiento y refactorización correspondientes al Hito 3.

---

## 10. Resumen

Los principales objetivos de calidad de Nexova son garantizar la fiabilidad de las funcionalidades, mantener una arquitectura comprensible y asegurar la trazabilidad de los cambios.
El análisis realizado mediante SonarQube durante la sesión S8 ha permitido identificar problemas de cobertura, incidencias de mantenibilidad y un Security Hotspot pendiente de revisión.
Las acciones prioritarias son mejorar la cobertura de las pruebas, analizar las incidencias detectadas y seleccionar un candidato adecuado para el Hito 3, garantizando que las mejoras no alteren el comportamiento funcional de la aplicación.

---
## 11. Línea base de calidad de SonarQube

### 11.1. Identificación del análisis

- **Proyecto:** Nexova.
- **Fecha del análisis:** 09/12/2026.
- **Sesión:** S8.
- **Commit analizado:** `812203f`.
- **Rama de referencia:** `main`.
- **Rama de trabajo:** `quality/sesion8-gestion-calidad`.
- **Versión del proyecto:** 0.0.1
- **Quality Gate:** PlayTime-Code-Gate.
- **Resultado del Quality Gate:** FAILED.

El análisis se ha realizado sobre una versión actualizada del proyecto, después de comprobar que la aplicación compila y que todas las pruebas automatizadas se ejecutan
correctamente.

### 11.2. Verificación previa al análisis

Antes de realizar el análisis de SonarQube se ejecutaron los siguientes comandos:

    .\mvnw.cmd clean verify
    .\mvnw.cmd sonar:sonar

La ejecución de Maven obtuvo los siguientes resultados:

| Métrica | Resultado |
|---|---|
| Pruebas ejecutadas | 11 |
| Pruebas superadas | 11 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Clases analizadas por JaCoCo | 19 |
| Generación del informe XML de JaCoCo | Correcta |
| Resultado de la construcción | BUILD SUCCESS |

### 11.3. Métricas del código completo (Overall Code)

| Métrica | Resultado |
|---|---|
| Vulnerabilidades abiertas | 0 |
| Calificación de seguridad | A |
| Bugs abiertos | 0 |
| Calificación de fiabilidad | A |
| Code Smells | 14 |
| Calificación de mantenibilidad | A |
| Cobertura global | 40,9 % |
| Cobertura global de condiciones | 19,2 % |
| Duplicación de código | 0,0 % |
| Deuda técnica estimada | 2 horas y 13 minutos |
| Ratio de deuda técnica | 0,5 % |
| Security Hotspots | 1 |
| Security Hotspots revisados | 0,0 % |
| Calificación de revisión de seguridad | E |

### 11.4. Métricas del código nuevo (New Code)

| Métrica | Resultado |
|---|---|
| Nuevas incidencias | 2 |
| Code Smells | 2 |
| Cobertura del código nuevo | 34,5 % |
| Duplicación de código nuevo | 0,0 % |
| Deuda técnica estimada | 20 minutos |
| Ratio de deuda técnica | 0,0 % |
| Calificación de mantenibilidad | A |

### 11.5. Valoración inicial

Los resultados muestran que Nexova presenta una calificación favorable en fiabilidad, seguridad y mantenibilidad, sin bugs ni vulnerabilidades abiertas detectadas por SonarQube.

Sin embargo, existen problemas relacionados con la cobertura de las pruebas y las incidencias de mantenibilidad que impiden superar el Quality Gate.

Además, se ha identificado un Security Hotspot que requiere una revisión específica para determinar si representa un riesgo real para la aplicación.

Estos resultados constituyen la línea base de referencia para evaluar las futuras mejoras de calidad del proyecto.

### 11.6. Evidencias del análisis

- [Baseline del código nuevo](../evidences/s8/baseline_new_code.png).
- [Baseline del código completo](../evidences/s8/baseline_overall_code.png).
- [Métricas de mantenibilidad](../evidences/s8/baseline_maintainability.png).
- [Security Hotspot detectado](../evidences/s8/security_hotspot.png).

---
## 12. Interpretación del Quality Gate

El análisis realizado el 09/12/2026 ha obtenido un resultado FAILED en el Quality Gate PlayTime-Code-Gate debido al incumplimiento de cuatro condiciones.

### 12.1. Condiciones incumplidas

| Condición | Resultado obtenido | Umbral exigido | Estado |
|---|---|---|---|
| Cobertura del código nuevo | 34,5 % | >= 60 % | Incumplida |
| Nuevas incidencias | 2 | 0 | Incumplida |
| Cobertura global de condiciones | 19,2 % | >= 60 % | Incumplida |
| Code Smells totales | 14 | <= 10 | Incumplida |

### 12.2. Análisis de las condiciones

#### Cobertura del código nuevo

La cobertura obtenida es del 34,5 %, inferior al mínimo del 60 % establecido por el Quality Gate.

Esto indica que una parte importante del código incorporado recientemente no está siendo ejecutada por las pruebas automatizadas.

Acción propuesta: incorporar pruebas sobre las nuevas funcionalidades, incluyendo casos válidos, inválidos y casos límite.

#### Nuevas incidencias

Se han detectado dos incidencias en el código nuevo, cuando el Quality Gate exige que no se introduzcan nuevas incidencias.

Acción propuesta: analizar las reglas asociadas, evaluar su impacto y determinar el tratamiento adecuado.

#### Cobertura global de condiciones

La cobertura global de condiciones es del 19,2 %, inferior al mínimo exigido del 60 %.

Esto indica que las pruebas no ejercitan suficientemente los distintos resultados de las condiciones presentes en el código.

Acción propuesta: ampliar las pruebas para cubrir las diferentes alternativas de ejecución, especialmente en validaciones y lógica de negocio.

#### Code Smells totales

SonarQube ha detectado 14 Code Smells, superando el máximo permitido de 10.

Estas incidencias representan aspectos mejorables relacionados con la mantenibilidad del código.

Acción propuesta: analizar y priorizar las incidencias, seleccionando aquellas cuya corrección aporte un beneficio real al proyecto.

### 12.3. Decisión inicial

El incumplimiento del Quality Gate no implica que la aplicación no funcione correctamente, ya que las 11 pruebas automatizadas existentes se ejecutan sin fallos ni errores.

Sin embargo, los resultados muestran que existen aspectos de calidad que deben mejorarse.

Se propone priorizar la mejora de la cobertura, el análisis de las incidencias de mantenibilidad y la revisión del Security Hotspot detectado.

No se realizarán modificaciones únicamente para mejorar las métricas de SonarQube. Las decisiones deberán estar justificadas por su impacto real sobre el proyecto.

### 12.4. Verificación de las mejoras

Después de realizar las acciones de mejora se deberá:

1. Ejecutar nuevamente las pruebas automatizadas.
2. Comprobar que la construcción finaliza correctamente.
3. Generar el informe actualizado de JaCoCo.
4. Ejecutar un nuevo análisis de SonarQube.
5. Comparar los resultados con la línea base de la S8.
6. Registrar las mejoras y las incidencias pendientes.
7. Actualizar el Plan de Calidad.

---
## 13. Registro y priorización de incidencias

Las incidencias detectadas durante el análisis de SonarQube se han documentado en el siguiente registro:

[Registro de incidencias de calidad](QUALITY_ISSUES.md).

El registro incluye las reglas afectadas, los problemas detectados, su impacto, las prioridades propuestas, las posibles acciones de mejora, las decisiones, las evidencias y los resultados.
Se han registrado los 14 Code Smells y el Security Hotspot identificados en la línea base de la sesión S8.
Las decisiones y los resultados se actualizarán conforme se aprueben y verifiquen las intervenciones.

## 14. Preparación del Hito 3

### Incidencia candidata

INC-01 — Complejidad cognitiva del método search() de PropertyService.java (java:S3776).

### Intervención propuesta

Extraer la validación de fechas a un método privado independiente, manteniendo el comportamiento funcional y los filtros de búsqueda existentes.

### Objetivo de calidad

Reducir la complejidad cognitiva del método hasta situarla dentro del límite establecido por SonarQube y mejorar la separación de responsabilidades.

### Criterios de aceptación

- Mantener el comportamiento funcional existente.
- Conservar las validaciones y los mensajes de error.
- Incorporar pruebas de regresión de búsqueda.
- Superar las pruebas automatizadas mediante Maven.
- Verificar la resolución de INC-01 mediante SonarQube.
- Comparar los resultados con la línea base de S8.

### Planificación

- Sesión prevista: S9.
- Responsable: equipo nexova.
- Estado: propuesta pendiente de aprobación.
- Referencia: [Registro de incidencias](QUALITY_ISSUES.md).

La intervención se realizará en una rama independiente y será revisada antes de su integración en main.