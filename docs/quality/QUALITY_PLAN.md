# Plan de Calidad — Nexova

> **Objetivo:** definir qué entendemos por calidad en el proyecto,
> identificar los problemas, limitaciones y deuda técnica conocidos
> y planificar las acciones de mejora.

Esta versión recoge la línea base de calidad obtenida mediante SonarQube durante S8, la intervención de mantenimiento realizada durante S9, la revisión de calidad previa a la entrega, la evolución de las métricas y la planificación de las acciones de mejora.

El análisis detallado de las incidencias se recoge en [QUALITY_ISSUES.md](QUALITY_ISSUES.md), mientras que la intervención de mantenimiento con IA agéntica se documenta en [AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

El Plan de Calidad se actualizará conforme evolucione el proyecto y se evaluará íntegramente en la entrega final.

## 1. Identificación

- **Equipo / empresa:** Nexova (Grupo 05).
- **Fecha:** 22/12/2026.
- **Versión del documento:** 1.0
- **Responsable de mantener el plan:** Equipo Nexova.
- **Sprint actual del equipo:** Sprints 1 a 5 completados.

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

Los análisis de SonarQube realizados durante S8 y S9 han permitido identificar los principales aspectos de calidad que requieren seguimiento.

| Aspecto | Tipo | Acción prevista | Responsable | Estado |
|---|---|---|---|---|
| Quality Gate no superado | Calidad | Tratar las condiciones incumplidas | Equipo | Superado (apartado 18) |
| Cobertura del código nuevo | Verificación | Mantener una cobertura mínima del 60 % | Equipo | Objetivo alcanzado |
| Cobertura global de condiciones | Verificación | Ampliar las pruebas hasta alcanzar el 60 % | Equipo | Realizado (63,3 %) |
| Incidencias de mantenibilidad | Mantenibilidad | Priorizar y tratar las incidencias pendientes | Equipo | De 39 a 12. El resto se acepta como deuda (apartado 19) |
| Security Hotspot | Seguridad | Evaluar el riesgo real asociado | Irene Caraballo Jerez | Resuelto en S9 (INC-09) |
| Integración de las mejoras de S8 | Configuración | Revisar e integrar la Pull Request | Equipo | Realizado (PR #43) |
| Cambio del Quality Profile y del Quality Gate | Configuración | Comparar solo análisis realizados con la misma configuración | Equipo | Documentado (apartado 16.2) |
| Incidencias en las pruebas añadidas en S9 | Mantenibilidad | Mejorar mensajes y nombres de las pruebas (INC-11) | Por asignar | Reglas desactivadas en el servidor |
| Cobertura global inferior al 60 % | Pruebas | Añadir pruebas de reservas, disponibilidad, cancelación y favoritos | Ronald Denis Pilataxi Lema e Irene Caraballo Jerez | Realizado (64,9 %) |
| Incidencias Critical del código nuevo | Mantenibilidad | Sustituir literales duplicados por constantes (INC-02 e INC-12) | Irene Caraballo Jerez | Realizado |
| Nuevo cambio del Quality Profile y del Quality Gate (21 y 22/12/2026) | Configuración | Repetir el análisis con la nueva configuración y documentar el cambio | Equipo | Documentado (apartado 18.1) |
| Incidencias del código nuevo con la nueva configuración | Mantenibilidad | Corregir las 21 incidencias del código nuevo (apartado 18.2) | Anaís Chiquito Patiño y Ronald Denis Pilataxi Lema | Realizado |
| Cobertura del código nuevo inferior al 75 % | Pruebas | Añadir pruebas de los controladores de reservas y lista de deseos | Anaís Chiquito Patiño | Realizado (81,1 %) |
| Complejidad de PropertyService.save (INC-14) | Mantenibilidad | Extraer las validaciones a métodos privados | Por asignar | Deuda aceptada (apartado 19) |
| Formulario de publicación visible al buscar (INC-16) | Usabilidad | Separar la publicación y la búsqueda en la vista de inmuebles | Anaís Chiquito Patiño | Realizado (PR #54 y #55) |

El diagnóstico, impacto, prioridad, tratamiento y estado individual de las incidencias se mantienen en el [Registro de incidencias de calidad](QUALITY_ISSUES.md).

La evolución cuantitativa de estos aspectos se recoge en los apartados 15 a 18.

---

## 5. Deuda técnica conocida

### 5.1. Deuda técnica detectada por SonarQube

La deuda técnica se identifica mediante los análisis de SonarQube y se evalúa teniendo en cuenta su impacto real sobre el proyecto.

La evolución de la deuda técnica, su ratio y la calificación de mantenibilidad se recoge en los apartados 11, 15 y 16.

El esfuerzo indicado por SonarQube constituye una estimación y no representa necesariamente el tiempo real necesario para corregir las incidencias.

### 5.2. Gestión de la deuda técnica

Las incidencias se clasifican según su impacto, prioridad, esfuerzo estimado y riesgo asociado a su tratamiento.

Su diagnóstico, decisión, responsable, estado y evidencias se mantienen en el [Registro de incidencias de calidad](QUALITY_ISSUES.md).

La deuda que no se corrija inmediatamente deberá quedar registrada y su aplazamiento deberá justificarse.

### 5.3. Evidencias

Las evidencias de la deuda técnica inicial y su evolución se encuentran en los apartados 11, 15 y 16 de este documento.

> La deuda técnica debe ser visible, justificada y planificada.

---

## 6. Criterios de revisión actuales

Antes de considerar una issue lista para integrarse, se comprobará:

- [ ] Tiene criterios de aceptación.
- [ ] El cambio es trazable y está correctamente aislado cuando corresponde.
- [ ] El código compila.
- [ ] El proyecto ejecuta correctamente el comando `.\mvnw.cmd clean verify` en Windows o `./mvnw clean verify` en Linux.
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
| Verificar el proyecto mediante Maven y JaCoCo | Equipo | S8 | Realizado |
| Configurar SonarQube y obtener la línea base | Equipo | S8 | Realizado |
| Interpretar el Quality Gate | Equipo | S8 | Realizado |
| Registrar y priorizar las incidencias detectadas | Equipo | S8 | Realizado |
| Incorporar la skill de calidad en AGENTS.md | Equipo | S8 | Realizado |
| Diagnosticar, tratar y verificar INC-01 | Hugo Fernández Blanco | S8 | Realizado |
| Ampliar las pruebas de regresión | Hugo Fernández Blanco | S8 | Realizado |
| Comparar los resultados de calidad antes y después | Hugo Fernández Blanco | S8 | Realizado |
| Mejorar la cobertura del código nuevo hasta superar el 60 % | Equipo | S8 | Realizado |
| Revisar el Security Hotspot (INC-09) | Irene Caraballo Jerez | S9 | Realizado |
| Mejorar la cobertura global de condiciones | Equipo | Antes de la entrega | Realizado (63,3 %) |
| Seleccionar un candidato para continuar el Hito 3 | Equipo | S9 | Realizado (INC-09) |
| Actualizar la planificación del proyecto | Equipo | S8 | Realizado |
| Integrar los cambios mediante Pull Request | Equipo | S8 | Realizado (PR #43) |
| Comprobar main después de la integración | Equipo | S8 | Realizado |
| Comparar los resultados de calidad antes y después de INC-09 | Irene Caraballo Jerez | S9 | Realizado |
| Corregir el defecto de publicación de inmuebles (INC-10) | Pablo Ahijón Hormigos | S9 | Realizado (PR #44) |
| Integrar la intervención de S9 mediante Pull Request | Equipo | S9 | Realizado (PR #45 y #46) |
| Tratar las incidencias de las pruebas de S9 (INC-11) | Por asignar | Por planificar | Reglas desactivadas en el servidor |
| Alcanzar una cobertura global mínima del 60 % | Ronald Denis Pilataxi Lema e Irene Caraballo Jerez | Antes de la entrega | Realizado |
| Reducir las incidencias Critical del código nuevo (INC-02 e INC-12) | Irene Caraballo Jerez | Antes de la entrega | Realizado |
| Tratar las incidencias de las pruebas de cancelación y favoritos (INC-13) | Por asignar | Por planificar | Reglas desactivadas en el servidor |
| Corregir las incidencias del código nuevo detectadas el 22/12/2026 | Anaís Chiquito Patiño y Ronald Denis Pilataxi Lema | Antes de la entrega | Realizado |
| Superar el Quality Gate | Equipo | Antes de la entrega | Realizado |
| Separar la publicación y la búsqueda de inmuebles (INC-16) | Anaís Chiquito Patiño | Antes de la entrega | Realizado (PR #54 y #55) |
| Tratar INC-03, INC-07, INC-14 e INC-15 | Por asignar | Después de la entrega | Deuda aceptada (apartado 19) |

El desarrollo detallado de las intervenciones sobre INC-01 e INC-09 se recoge en la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

Las acciones de mejora deberán incorporarse a la planificación del equipo según su prioridad, impacto y esfuerzo necesario.

---

## 8. Preparación para el siguiente bloque de trabajo

Tras las sesiones S6, S7 y S8, Nexova dispone de un proceso de verificación automatizada mediante JUnit, Maven, Surefire, JaCoCo y SonarQube.

Durante S8 se ha establecido una línea base de calidad, se han priorizado las incidencias detectadas y se ha realizado una intervención acotada sobre INC-01.

Estos resultados servirán como punto de partida para:

- **Seguimiento II:** revisión de las decisiones, evidencias y evolución de la calidad.
- **S9:** mantenimiento, evolución y refactorización del código.
- **Hito 3:** continuación de las actividades de mantenimiento de la calidad con IA agéntica.
- **S10:** auditoría y cierre del Hito 3.

Las próximas intervenciones deberán partir del registro de incidencias, contar con aprobación humana y verificarse mediante pruebas de regresión y análisis de calidad.

La planificación específica del Hito 3 se recoge en el apartado 14.

Durante S9 se ha realizado una segunda intervención sobre INC-09, cuya comparación de resultados se recoge en el apartado 16.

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

- **Fecha / sesión:** S10. Realizada el 22/12/2026 (apartado 20).
- **Responsable:** Equipo Nexova.
- **Objetivo:** realizar la auditoría final del proyecto y cerrar el Hito 3.

---

## 10. Resumen

Los principales objetivos de calidad de Nexova son garantizar la fiabilidad de las funcionalidades, mantener una arquitectura comprensible y asegurar la trazabilidad de los cambios.

Durante S8 se ha establecido una línea base de calidad mediante SonarQube y se ha realizado una primera intervención de mantenimiento sobre INC-01.

Los resultados muestran una mejora de la mantenibilidad y de la cobertura, sin detectar regresiones en las pruebas ejecutadas.

Durante S9 se ha resuelto INC-09, eliminando el único Security Hotspot del proyecto, sin regresiones en las pruebas. La intervención introduce nuevas incidencias de mantenibilidad en las pruebas, que se registran como deuda (INC-11).

En la revisión previa a la entrega se ha alcanzado una cobertura global del 72,9 % y del 81,1 % en el código nuevo, se han corregido todas las incidencias del código nuevo y el Quality Gate ha pasado a estado PASSED. También se ha corregido INC-16, un defecto de usabilidad de la página de inmuebles.

La versión final tiene 96 pruebas superadas, 0 bugs, 0 vulnerabilidades, 0 Security Hotspots y 12 Code Smells. Esos 12 Code Smells se aceptan como deuda técnica y se recogen en el apartado 19.

### Documentación relacionada

- [Registro de incidencias de calidad](QUALITY_ISSUES.md).
- [Plan de pruebas y verificación](../testing/TEST_PLAN.md).
- [AI-03 — Mantenimiento de la calidad con IA agéntica](../ai/AI-03-hito-mantenimiento-calidad.md).
- [Declaración de uso de IA](../../AI_USAGE.md).
- [Instrucciones para agentes](../../AGENTS.md).

---
## 11. Línea base de calidad de SonarQube

### 11.1. Identificación del análisis

- **Proyecto:** Nexova.
- **Fecha del análisis:** 09/12/2026.
- **Sesión:** S8.
- **Commit analizado:** `812203f`.
- **Rama de referencia:** `main`.
- **Rama de trabajo:** `quality/sesion8-gestion-calidad`.
- **Versión del proyecto:** 0.0.1-SNAPSHOT.
- **Quality Profile:** Sonar way (Java).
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
## 12. Interpretación inicial del Quality Gate

El análisis realizado el 09/12/2026 ha obtenido un resultado FAILED en el Quality Gate PlayTime-Code-Gate debido al incumplimiento de cuatro condiciones.
El Quality Profile Sonar way establece las reglas aplicables al análisis del código Java, mientras que el Quality Gate PlayTime-Code-Gate determina las condiciones que deben cumplirse para considerar aceptable el resultado del análisis.

No se han realizado modificaciones intencionadas en estos mecanismos durante la intervención de S8.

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

Los resultados de la aplicación de este procedimiento durante S8 se recogen en el apartado 15.

---
## 13. Registro y priorización de incidencias

Las incidencias detectadas mediante SonarQube se documentan en el [Registro de incidencias de calidad](QUALITY_ISSUES.md).

Este registro constituye la referencia principal para consultar:

- Identificador y regla asociada.
- Archivo y componente afectado.
- Descripción del problema.
- Impacto sobre el proyecto.
- Prioridad y esfuerzo estimado.
- Diagnóstico humano.
- Propuesta de tratamiento.
- Decisión adoptada.
- Estado y evidencias.

Las incidencias se priorizan según su impacto real sobre el proyecto, y no únicamente según la severidad asignada automáticamente por SonarQube.

El registro se actualizará conforme se realicen nuevas intervenciones o se detecten nuevos problemas de calidad.

---

## 14. Preparación del Hito 3

### 14.1. Candidato inicial

INC-01 — Complejidad cognitiva del método search() de PropertyService.java (java:S3776).

Esta incidencia se seleccionó por presentar un problema de mantenibilidad localizado, comprensible y verificable mediante pruebas de regresión.

### 14.2. Intervención realizada durante S8

Durante S8 se ha realizado una intervención acotada sobre INC-01 mediante diagnóstico humano, análisis agéntico, aprobación, refactorización y verificación.

- **Rama:** quality/sesion8-gestion-calidad.
- **Commit de refactorización:** e3156b1.
- **Resultado:** incidencia resuelta y verificada.
- **Integración en main:** PR #43.

El proceso completo, incluyendo el diagnóstico, la comparación humano–agente, el plan aprobado, la implementación y las pruebas de regresión, se documenta en:

[AI-03 — Hito 3 · Mantenimiento de la calidad con IA agéntica](../ai/AI-03-hito-mantenimiento-calidad.md).

### 14.3. Preparación de futuras intervenciones

Para continuar las actividades de mantenimiento durante S9 se valorará la selección de un nuevo candidato entre las incidencias pendientes.

La selección deberá tener en cuenta:

- El impacto real sobre la mantenibilidad.
- La existencia de una causa concreta y localizable.
- La posibilidad de realizar un cambio acotado.
- La disponibilidad de pruebas de regresión.
- La posibilidad de verificar los resultados mediante SonarQube.

### 14.4. Objetivo de mantenimiento seleccionado en S9

Durante S9 el equipo ha seleccionado como nuevo objetivo de mantenimiento:

**INC-09 — Expresión regular potencialmente lenta en UserService.java (java:S5852, Security Hotspot).**

- **Archivo y método:** UserService.java, register(User user), línea 43.
- **Elemento afectado:** constante EMAIL_PATTERN utilizada para validar el correo electrónico.
- **Tipo de mantenimiento previsto:** preventivo.
- **Responsable:** Irene Caraballo Jerez.
- **Rama de trabajo:** quality/sesion9-mantenimiento-calidad.

Se selecciona porque:

- Es la única incidencia pendiente de prioridad alta.
- Mantiene la calificación de revisión de seguridad en E.
- Afecta a un flujo funcional relevante, el registro de usuarios.
- La causa es concreta y está localizada en un único punto del código.
- Permite un cambio acotado, verificable mediante pruebas de regresión y un nuevo análisis de SonarQube.
- Requiere una decisión justificada entre varias alternativas de tratamiento.

El diagnóstico humano, el análisis agéntico, el plan aprobado y la verificación se documentarán en el [Registro de incidencias de calidad](QUALITY_ISSUES.md) y en el apartado 14 de la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

La intervención realizada durante S8 constituye un avance del Hito 3, pero no supone su cierre definitivo.

---
## 15. Comparación de calidad antes y después de la intervención (S8)

### 15.1. Intervención realizada

Durante S8 se incorporaron nueve pruebas de regresión y se realizó una refactorización acotada para resolver INC-01.

El desarrollo detallado de la intervención se recoge en la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

### 15.2. Identificación de los análisis

| Elemento | Antes | Después |
|---|---|---|
| Fecha | 09/12/2026 | 09/12/2026 |
| Commit | 812203f | e3156b1 |
| Proyecto | Nexova | Nexova |
| Versión | 0.0.1-SNAPSHOT | 0.0.1-SNAPSHOT |
| Quality Gate | PlayTime-Code-Gate | PlayTime-Code-Gate |

El Quality Profile identificado es Sonar way (Java). No se han realizado cambios intencionados en el perfil durante la intervención. En S9 se comprobó en el historial del servidor que era el perfil aplicado en S8.

El análisis posterior se realizó desde la rama quality/sesion8-gestion-calidad, utilizando el mismo proyecto y criterio de código nuevo en SonarQube.

Aunque SonarQube muestra los resultados bajo main, el segundo análisis corresponde a la rama de trabajo, que se integró después en main mediante la PR #43.

### 15.3. Comparación de métricas

| Métrica | Antes | Después | Evolución |
|---|---:|---:|---|
| Code Smells | 14 | 13 | -1 |
| Incidencias en código nuevo | 2 | 1 | -1 |
| Cobertura global | 40,9 % | 51,9 % | +11 puntos porcentuales |
| Cobertura de código nuevo | 34,5 % | 62,7 % | +28,2 puntos porcentuales |
| Cobertura global de condiciones | 19,2 % | 42,4 % | +23,2 puntos porcentuales |
| Duplicación | 0,0 % | 0,0 % | Sin cambios |
| Deuda técnica global | 2 h 13 min | 2 h 7 min | -6 min |
| Deuda técnica de código nuevo | 20 min | 14 min | -6 min |
| Ratio de deuda técnica global | 0,5 % | 0,4 % | -0,1 puntos porcentuales |
| Ratio de deuda técnica de código nuevo | 0,0 % | 0,0 % | Sin cambios |
| Calificación de mantenibilidad | A | A | Sin cambios |
| Security Hotspots | 1 | 1 | Sin cambios |
| Problemas de fiabilidad | 0 | 0 | Sin cambios |
| Problemas de seguridad | 0 | 0 | Sin cambios |
| Condiciones incumplidas | 4 | 3 | -1 |
| Quality Gate | FAILED | FAILED | Mejora parcial |

### 15.4. Evolución del Quality Gate

| Condición | Umbral | Antes | Después | Estado actual |
|---|---|---:|---:|---|
| Cobertura del código nuevo | >= 60 % | 34,5 % | 62,7 % | Cumplida |
| Nuevas incidencias | 0 | 2 | 1 | Incumplida |
| Cobertura global de condiciones | >= 60 % | 19,2 % | 42,4 % | Incumplida |
| Code Smells totales | <= 10 | 14 | 13 | Incumplida |

El Quality Gate continúa en estado FAILED, aunque se ha conseguido superar una de las cuatro condiciones inicialmente incumplidas.

### 15.5. Verificación de regresión

Las 20 pruebas automatizadas se ejecutaron correctamente antes y después de la refactorización, sin fallos, errores ni pruebas omitidas.

En ambos casos, Maven finalizó con BUILD SUCCESS y se generó correctamente el informe de JaCoCo.

El detalle de las pruebas se recoge en el [Plan de pruebas](../testing/TEST_PLAN.md) y en el apartado 8 de la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

### 15.6. Interpretación y decisión

El nuevo análisis de SonarQube confirma que no quedan incidencias abiertas correspondientes a la regla java:S3776.

La reducción de una incidencia de mantenibilidad y de seis minutos de deuda técnica refleja el efecto de la intervención sobre INC-01.

Las mejoras de cobertura corresponden al conjunto de cambios realizados, incluyendo la incorporación de nueve pruebas de regresión, por lo que no deben atribuirse exclusivamente a la refactorización.

Se acepta la corrección de INC-01 tras la revisión humana del código y la verificación de los resultados.

Las incidencias restantes se mantienen registradas para su tratamiento posterior. No se realizarán correcciones adicionales únicamente con el objetivo de superar el Quality Gate.

### 15.7. Evidencias

**Línea base:**

Las evidencias iniciales se encuentran en el apartado 11.6.

**Resultados posteriores:**

- [Nuevo análisis de SonarQube](../evidences/s8/analisis_sonar_despues_refactorizacion.png).
- [Resultados de código nuevo](../evidences/s8/despues_new_code.png).
- [Resultados globales](../evidences/s8/despues_overall_code.png).
- [Resultados de mantenibilidad](../evidences/s8/despues_maintainability.png).
- [Incidencias restantes](../evidences/s8/despues_issues.png).
- [Resolución de INC-01](../evidences/s8/inc01_resuelta.png).

Las evidencias específicas del uso de IA, la implementación y las pruebas de regresión se encuentran en la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

---

## 16. Comparación de calidad antes y después de la intervención (S9)

### 16.1. Intervención realizada

Durante S9 se incorporaron 17 pruebas de regresión y se modificó la validación del correo electrónico de UserService.java para resolver INC-09.

El desarrollo detallado de la intervención se recoge en el apartado 14 de la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

### 16.2. Identificación de los análisis

| Elemento | Antes | Después |
|---|---|---|
| Fecha | 19/12/2026 | 19/12/2026 |
| Commit | 3712a6d | 987d2e0 |
| Proyecto | Nexova | Nexova |
| Versión | 0.0.1-SNAPSHOT | 0.0.1-SNAPSHOT |
| Quality Profile | Software&Solutions | Software&Solutions |
| Quality Gate | Software&Solutions | Software&Solutions |

Entre S8 y S9 se modificaron en el servidor el Quality Profile y el Quality Gate asignados al proyecto. El Quality Profile pasó de Sonar way a Software&Solutions y, entre el 17/12/2026 y el 19/12/2026, se desactivaron varias de sus reglas. El Quality Gate pasó de PlayTime-Code-Gate a Software&Solutions.

Por este motivo, los resultados de S9 no se comparan con los de S8. Los dos análisis de S9 se realizaron el mismo día y con la misma configuración, analizando el commit anterior a la intervención y el commit final de la rama de trabajo.

El análisis anterior se realizó con la opción -Dmaven.test.failure.ignore=true, ya que en ese commit fallaba la prueba corregida posteriormente en INC-10.

### 16.3. Comparación de métricas

| Métrica | Antes | Después | Evolución |
|---|---:|---:|---|
| Security Hotspots | 1 | 0 | -1 |
| Calificación de revisión de seguridad | E | A | Mejora |
| Problemas de fiabilidad | 0 | 0 | Sin cambios |
| Problemas de seguridad | 0 | 0 | Sin cambios |
| Code Smells | 184 | 207 | +23 |
| Calificación de mantenibilidad | A | A | Sin cambios |
| Cobertura global | 38,5 % | 43,8 % | +5,3 puntos porcentuales |
| Cobertura global de líneas | 42,1 % | 47,4 % | +5,3 puntos porcentuales |
| Cobertura global de condiciones | 29,8 % | 35,3 % | +5,5 puntos porcentuales |
| Duplicación | 0,0 % | 0,0 % | Sin cambios |
| Deuda técnica global | 18 h 40 min | 20 h 35 min | +1 h 55 min |
| Ratio de deuda técnica global | 2,5 % | 2,7 % | +0,2 puntos porcentuales |
| Pruebas automatizadas | 20 | 37 | +17 |
| Quality Gate | FAILED | FAILED | Sin cambios |

### 16.4. Evolución del Quality Gate

| Condición | Umbral | Antes | Después | Estado actual |
|---|---|---:|---:|---|
| Cobertura del código nuevo | >= 75 % | 24,3 % | 27,0 % | Incumplida |
| Nuevas incidencias de severidad Blocker | 0 | 14 | 14 | Incumplida |
| Nuevas incidencias de severidad Critical | <= 1 | 6 | 6 | Incumplida |
| Nuevas incidencias | <= 50 | 83 | 108 | Incumplida |
| Calificación de mantenibilidad del código nuevo | A | A | A | Cumplida |
| Duplicación del código nuevo | <= 3 % | 0,0 % | 0,0 % | Cumplida |

El Quality Gate continúa en estado FAILED con las mismas condiciones incumplidas. Estas condiciones dependen del conjunto del código nuevo del proyecto y no de la intervención sobre INC-09.

### 16.5. Verificación de regresión

Antes de la refactorización se ejecutaron 37 pruebas. Fallaron las cinco pruebas que comprobaban el comportamiento esperado tras el cambio, incluida la prueba de tiempo con una entrada maliciosa.

Después de la refactorización se superan las 37 pruebas automatizadas, sin fallos, errores ni pruebas omitidas, y Maven finaliza con BUILD SUCCESS.

El detalle de las pruebas se recoge en el [Plan de pruebas](../testing/TEST_PLAN.md) y en el apartado 14.8 de la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

### 16.6. Interpretación y decisión

El nuevo análisis de SonarQube confirma que no quedan Security Hotspots en el proyecto y que la calificación de revisión de seguridad pasa de E a A.

No aparecen nuevos problemas de fiabilidad. La incidencia java:S5998, detectada tras el primer cambio, no aparece en el análisis final.

El aumento de 23 Code Smells se debe a las 22 incidencias de UserServiceTest (INC-11) y a una incidencia en PropertyController.java introducida al corregir INC-10. La mejora de la cobertura corresponde a las nuevas pruebas de regresión.

Se acepta la corrección de INC-09 tras la revisión humana del código y la verificación de los resultados. Las nuevas incidencias se registran como deuda técnica. No se realizarán correcciones adicionales únicamente con el objetivo de superar el Quality Gate.

### 16.7. Evidencias

- [SonarQube antes de la intervención](../evidences/s9/sonar_antes_overall.png).
- [Security Hotspots antes de la intervención](../evidences/s9/sonar_antes_hotspots.png).
- [SonarQube después de la intervención](../evidences/s9/sonar_despues_overall.png).
- [Security Hotspots después de la intervención](../evidences/s9/sonar_despues_hotspots.png).
- [Verificación antes de la refactorización](../evidences/s9/verify_antes_refactorizacion.png).
- [Verificación después de la refactorización](../evidences/s9/verify_despues_refactorizacion.png).

Las evidencias específicas del uso de IA, la implementación y las pruebas de regresión se encuentran en la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).

---

## 17. Revisión de calidad previa a la entrega

### 17.1. Objetivo

Antes de la auditoría final se revisó el estado de SonarQube con dos objetivos: alcanzar una cobertura global mínima del 60 % y reducir las incidencias Critical del código nuevo, que incumplían una condición del Quality Gate.

### 17.2. Acciones realizadas

- Integración de las pruebas de reservas y disponibilidad (PR #47), con 19 ejecuciones de prueba.
- Pruebas de la política de cancelación y de la lista de deseos, con 18 ejecuciones de prueba.
- Sustitución de literales duplicados por constantes en ReservationController.java y PropertyController.java (INC-02 e INC-12), en el commit 116abf8.

No se modificó el Quality Profile ni el Quality Gate, y no se excluyó ninguna clase del análisis.

### 17.3. Comparación de métricas

| Métrica | Antes (d2234ab) | Después (116abf8) | Evolución |
|---|---:|---:|---|
| Pruebas automatizadas | 56 | 74 | +18 |
| Cobertura global | 60,4 % | 64,9 % | +4,5 puntos porcentuales |
| Cobertura de líneas | 63,5 % | 67,7 % | +4,2 puntos porcentuales |
| Cobertura de condiciones | 53,2 % | 58,3 % | +5,1 puntos porcentuales |
| Bugs | 0 | 0 | Sin cambios |
| Vulnerabilidades | 0 | 0 | Sin cambios |
| Security Hotspots | 0 | 0 | Sin cambios |
| Code Smells | 164 | 172 | +8 |
| Deuda técnica | 15 h 23 min | 15 h 28 min | +5 min |
| Duplicación | 0,0 % | 0,0 % | Sin cambios |

El análisis de d2234ab corresponde a main tras integrar la PR #47. Todos los análisis de este apartado se realizaron el 20/12/2026 con el Quality Profile y el Quality Gate Software&Solutions.

El aumento de Code Smells se debe a las 13 incidencias menores de las nuevas pruebas (INC-13), compensado en parte por las 5 incidencias resueltas en INC-02 e INC-12.

### 17.4. Estado del Quality Gate

| Condición | Umbral | Antes (d2234ab) | Después (116abf8) | Estado actual |
|---|---|---:|---:|---|
| Cobertura del código nuevo | >= 75 % | 53,5 % | 63,8 % | Incumplida |
| Nuevas incidencias de severidad Blocker | 0 | 0 | 0 | Cumplida |
| Nuevas incidencias de severidad Critical | <= 1 | 6 | 1 | Cumplida |
| Nuevas incidencias | <= 50 | 99 | 107 | Incumplida |
| Calificación de mantenibilidad del código nuevo | A | A | A | Cumplida |
| Duplicación del código nuevo | <= 3 % | 0,0 % | 0,0 % | Cumplida |

El Quality Gate continúa en estado FAILED, pero pasa de tres a dos condiciones incumplidas.

### 17.5. Interpretación y decisión

La cobertura global supera el 60 % establecido y las calificaciones de seguridad, fiabilidad, revisión de seguridad y mantenibilidad son A.

Las dos condiciones pendientes no se fuerzan antes de la entrega:

- **Nuevas incidencias:** 66 de las 107 corresponden a los nombres de las pruebas (java:S3578) y a aserciones sin mensaje (java:S2698). Cambiar los nombres supondría abandonar la convención del equipo sin mejorar el comportamiento.
- **Cobertura del código nuevo:** la parte sin cubrir se concentra en ReservationController.java y AvailabilityController.java. Requiere pruebas de integración con usuarios autenticados y queda como prioridad futura.

Se acepta el estado actual como deuda técnica documentada. No se realizarán cambios únicamente con el objetivo de superar el Quality Gate.

### 17.6. Evidencias

- [Verificación tras añadir las pruebas de reservas y disponibilidad](../evidences/s9/Verify_pruebas_testn.png).
- [Verificación tras añadir las pruebas de cancelación y favoritos](../evidences/s9/verify_cobertura_cancelacion_favoritos.png).
- [Verificación tras sustituir los literales duplicados](../evidences/s9/verify_textos_repetidos.png).
- [SonarQube tras la revisión previa a la entrega](../evidences/s9/sonar_revision_final.png).

El detalle de las pruebas se recoge en el [Plan de pruebas](../testing/TEST_PLAN.md) y el de las incidencias en el [Registro de incidencias](QUALITY_ISSUES.md).

---

## 18. Revisión final de calidad: Quality Gate superado

### 18.1. Cambio de configuración del servidor

El 21/12/2026 y el 22/12/2026 se modificaron en el servidor el Quality Profile y el Quality Gate Software&Solutions. Estos cambios no los realizó el equipo.

- **Quality Profile:** se desactivaron reglas y el número de reglas activas pasó de 619 a 604. Entre ellas, java:S2698, java:S3578, java:S5778, java:S112 y java:S1130.
- **Quality Gate:** las condiciones de incidencias nuevas y de incidencias Critical nuevas pasaron a exigir un valor de 0.

Por este efecto, el análisis de 9951c81 registró 39 Code Smells, frente a los 172 del análisis de 116abf8, sin cambios en el código. Los resultados de este apartado se comparan solo entre análisis realizados con la nueva configuración.

### 18.2. Acciones realizadas

| Acción | Incidencias | Responsable | Integración |
|---|---|---|---|
| Añadir package-info.java a los paquetes | java:S1228 (6) | Anaís Chiquito Patiño | PR #49 |
| Renombrar el paquete Web a web (INC-08) | java:S120 (8) | Ronald Denis Pilataxi Lema | PR #50 y #51 |
| Sustituir números mágicos por constantes en CancellationPolicy | java:S109 (7) | Ronald Denis Pilataxi Lema | PR #50 |
| Añadir el salto de línea final a los archivos | java:S113 (1) | Anaís Chiquito Patiño | PR #50 |
| Compilar una sola vez la expresión regular del correo | java:S4248 (1) | Anaís Chiquito Patiño | PR #50 |
| Extraer las validaciones de ReservationService.create(...) | java:S1541 (1) | Anaís Chiquito Patiño | PR #50 |
| Separar confirmar y rechazar solicitudes de reserva | java:S2301 (1) | Anaís Chiquito Patiño | PR #50 |
| Sustituir números mágicos del reembolso por constantes | java:S109 (2) | Anaís Chiquito Patiño | PR #50 |
| Añadir pruebas de ReservationController y WishlistController | Cobertura del código nuevo | Anaís Chiquito Patiño | PR #52 |

No se modificó el Quality Profile ni el Quality Gate, y no se excluyó ninguna clase del análisis.

### 18.3. Comparación de métricas

| Métrica | Antes (9951c81) | Después (7970b7d) | Evolución |
|---|---:|---:|---|
| Pruebas automatizadas | 74 | 96 | +22 |
| Cobertura global | 64,9 % | 72,9 % | +8,0 puntos porcentuales |
| Cobertura de líneas | 67,7 % | 76,8 % | +9,1 puntos porcentuales |
| Cobertura de condiciones | 58,3 % | 63,3 % | +5,0 puntos porcentuales |
| Bugs | 0 | 0 | Sin cambios |
| Vulnerabilidades | 0 | 0 | Sin cambios |
| Security Hotspots | 0 | 0 | Sin cambios |
| Code Smells | 39 | 12 | -27 |
| Deuda técnica | 6 h 8 min | 1 h 22 min | -4 h 46 min |
| Ratio de deuda técnica | 0,8 % | 0,2 % | -0,6 puntos porcentuales |
| Duplicación | 0,0 % | 0,0 % | Sin cambios |

El análisis de 7970b7d corresponde a la rama test/cobertura-controladores. Su código coincide con el de main tras integrar la PR #52 (3d77e8b).

### 18.4. Estado del Quality Gate

| Condición | Umbral | Antes (9951c81) | Después (7970b7d) | Estado actual |
|---|---|---:|---:|---|
| Cobertura del código nuevo | >= 75 % | 63,8 % | 81,1 % | Cumplida |
| Nuevas incidencias de severidad Blocker | 0 | 0 | 0 | Cumplida |
| Nuevas incidencias de severidad Critical | 0 | 1 | 0 | Cumplida |
| Nuevas incidencias | 0 | 21 | 0 | Cumplida |
| Calificación de mantenibilidad del código nuevo | A | A | A | Cumplida |
| Duplicación del código nuevo | <= 3 % | 0,0 % | 0,0 % | Cumplida |

El Quality Gate pasa de FAILED a **PASSED**, con todas sus condiciones cumplidas.

### 18.5. Interpretación y decisión

La mejora corresponde a cambios reales en el código y a nuevas pruebas, y no a modificaciones de la configuración realizadas por el equipo. Las refactorizaciones se protegieron con las pruebas existentes y con las 22 pruebas nuevas de los controladores, y todas se superan.

Las 12 incidencias restantes son Code Smells en código anterior al periodo de código nuevo (INC-03, INC-07, INC-14 e INC-15). No afectan al Quality Gate y se mantienen registradas como deuda técnica.

Después se corrigió INC-16, que solo cambia plantillas HTML (PR #54 y #55). El análisis del 22/12/2026 sobre 74e39e2, con el mismo código que main tras la PR #55, mantiene el Quality Gate en PASSED, con 0 incidencias nuevas, 96 pruebas, un 72,9 % de cobertura global y un 81,1 % en el código nuevo.

### 18.6. Evidencias

- [SonarQube con el Quality Gate superado](../evidences/s9/sonar_quality_gate_passed.png).

El detalle de las pruebas se recoge en el [Plan de pruebas](../testing/TEST_PLAN.md) y el de las incidencias en el [Registro de incidencias](QUALITY_ISSUES.md).

---

## 19. Deuda técnica pendiente

| Incidencia | Qué es | Severidad | Esfuerzo estimado | Prioridad | Motivo para no tratarla |
|---|---|---|---:|---|---|
| INC-14 | Complejidad de PropertyService.save() | Critical | 27 min | Media | Requiere una refactorización con pruebas previas, como INC-01 |
| INC-03 | Literal "error" repetido en AvailabilityController.java | Critical | 8 min | Media | Mantenibilidad, sin impacto funcional |
| INC-07 | Pruebas de PropertyServiceTest para parametrizar | Major | 10 min | Baja | Afecta solo a la organización de las pruebas |
| INC-15 | Incidencias menores restantes | Minor | 35 min aprox. | Baja | Detalles de estilo sin impacto funcional |

La deuda técnica total estimada por SonarQube es de 1 h 22 min, con un ratio del 0,2 %. Todas las incidencias están en código anterior al periodo de código nuevo y no afectan al Quality Gate.

Se acepta esta deuda de forma consciente. Se prioriza entregar una versión estable y verificada frente a introducir cambios de última hora sin tiempo para revisarlos. La primera incidencia a tratar en el futuro es INC-14, siguiendo el proceso del Hito 3.

El detalle de cada incidencia se recoge en el [Registro de incidencias](QUALITY_ISSUES.md). La deuda queda abierta en GitHub en la issue #57.

---

## 20. Auditoría final (S10)

### 20.1. Objetivo

Comprobar que el proyecto se puede recuperar, construir, probar y analizar desde fuera, sin depender del ordenador de ningún integrante.

### 20.2. Entorno y procedimiento

- **Fecha:** 22/12/2026.
- **Commit auditado:** 86315d8 (main tras la PR #56).
- **Entorno:** clon nuevo del repositorio en una carpeta vacía, en Linux.
- **Comandos:** `git clone`, `git log --oneline -1`, `./mvnw clean verify sonar:sonar` con el token del servidor como parámetro.

### 20.3. Resultados

| Comprobación | Resultado |
|---|---|
| README útil para clonar, ejecutar y entender el proyecto | Sí |
| Build reproducible desde un clon limpio | BUILD SUCCESS |
| Pruebas | 96 ejecutadas, 0 fallos, 0 errores, 0 omitidas |
| Informe de JaCoCo | Generado (27 clases analizadas) |
| Análisis de SonarQube | Correcto. Quality Gate PASSED |
| Cobertura global / código nuevo | 72,9 % / 81,1 % |
| Bugs / vulnerabilidades / Security Hotspots | 0 / 0 / 0 |
| Code Smells y deuda | 12 Code Smells, 1 h 22 min (0,2 %) |
| Secretos versionados | No. El token se pasa como parámetro y no está en el repositorio |
| Archivos temporales versionados | No. `target/` está excluido en `.gitignore` |

### 20.4. Hallazgo de la auditoría

Maven avisó de que el `pom.xml` no fijaba la versión del plugin de SonarQube (`sonar-maven-plugin`). Sin versión, cada build puede usar una distinta y versiones futuras de Maven podrían rechazar el proyecto. Se registra como INC-17 y se corrige fijando la versión 5.9.0.7382, la misma que ya se estaba usando, en la rama `release/auditoria-cierre`. La nueva ejecución ya no muestra el aviso, supera las 96 pruebas y el análisis de SonarQube termina correctamente.

### 20.5. Cierre del Hito 3 y versión final

El Hito 3 queda cerrado con dos intervenciones completas (INC-01 en S8 e INC-09 en S9), cada una con diagnóstico humano, análisis del agente, plan aprobado, pruebas de regresión y comparación en SonarQube antes y después. La auditoría confirma que sus resultados se mantienen en la versión final.

La versión final se identifica con la etiqueta `v1.0` sobre main.

### 20.6. Evidencias

- [Clon de main en 86315d8](../evidences/s10/auditoria_clone_main.png).
- [Ejecución de las 96 pruebas](../evidences/s10/auditoria_verify.png).
- [Análisis de SonarQube correcto](../evidences/s10/auditoria_sonar_analisis.png).
- [Dashboard de SonarQube con el Quality Gate superado](../evidences/s10/auditoria_sonar_dashboard.png).
- [Verificación de INC-17: sin aviso de Maven, 96 pruebas y análisis correcto](../evidences/s10/verify_inc17.txt).

