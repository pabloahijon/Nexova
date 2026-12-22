# AI-03 — Hito 3 · Mantenimiento de la calidad con IA agéntica

> **Ingeniería del Software II · Laboratorio 2026-2027**
>
> Esta ficha documenta el **Hito 3 de IA agéntica**, centrado en una intervención de mantenimiento de la calidad sobre código existente.
>
> El hito parte de la **línea base de calidad y las incidencias priorizadas en S8**, se desarrolla principalmente durante **S9 (mantenimiento, evolución y refactorización)** y deja evidencias preparadas para su **auditoría y cierre en S10**.
>
> El objetivo no es “poner Sonar en verde”, sino demostrar que el equipo **selecciona un problema real, realiza un diagnóstico humano previo, contrasta después la propuesta del agente, aprueba conscientemente una intervención, la verifica mediante regresión y compara evidencias antes/después**.

---

## 1. Identificación

- **Equipo / empresa:**  - Nexova (Grupo 05).
- **Integrantes:**  - Pablo Ahijón Hormigos, Irene Caraballo Jerez, Anaís Chiquito Patiño, Hugo Fernández Blanco y Ronald Denis Pilataxi Lema.
- **Repositorio:**  https://github.com/pabloahijon/Nexova
- **Rama de trabajo:**  quality/sesion8-gestion-calidad (S8) y quality/sesion9-mantenimiento-calidad (S9).
- **Commit / versión de partida:**  812203f, 0.0.1-SNAPSHOT.
- **Problema de calidad / deuda / issue seleccionada:**  INC-01, complejidad cognitiva de PropertyService.search() (S8); INC-09, expresión regular potencialmente lenta en UserService.register() (S9, apartado 14).
- **Regla Sonar, métrica o referencia asociada, si procede:**  java:S3776
- **Quality Profile activo:**  Sonar way
- **Quality Gate aplicado:**  PlayTime-Code-Gate.
- **Responsable principal del Hito 3:**  Hugo Fernández Blanco
- **Participantes y contribución de cada uno:**  Hugo ha trabajado en el diagnóstico, supervisión y documentación de S8

---

## 2. Punto de partida y selección del objetivo

> Completar antes de pedir al agente una propuesta de intervención.

### Evidencia de partida

- **Referencia en `docs/quality/QUALITY_PLAN.md`:**  [QUALITY_PLAN.md](../quality/QUALITY_PLAN.md), apartados 11–15; [QUALITY_ISSUES.md](../quality/QUALITY_ISSUES.md), INC-01.
- **Línea base Sonar utilizada:**  [código nuevo](../evidences/s8/baseline_new_code.png), [código completo](../evidences/s8/baseline_overall_code.png).
- **Fecha del análisis:**  09/12/2026.
- **Rama / commit analizado:**  referencia main, 812203f
- **Quality Profile activo:**  Sonar Way
- **Reglas relevantes del Quality Profile relacionadas con el problema seleccionado:** regla Java S3776 activa, límite 15.
- **Quality Gate aplicado:**  PlayTime-Code-Gate
- **Estado del Quality Gate:** FAIL  
- **Condición(es) del Quality Gate relevantes para el análisis, si procede:**  cobertura nueva 34,5 % (mínimo 60 %), 2 incidencias nuevas (máximo 0), cobertura de condiciones 19,2 % (mínimo 60 %), 14 Code Smells (máximo 10).
- **Métrica, issue o deuda relevante:** complejidad cognitiva 16 frente a 15; deuda estimada 6 minutos. 
- **Archivo / componente afectado:**  PropertyService.java, método search().

### Motivo de selección

La búsqueda es una funcionalidad relevante. El método reúne validaciones de fechas y filtros, dificultando su mantenimiento. La causa es localizable y permite una extracción pequeña, sin añadir funcionalidad. No se ha identificado un defecto funcional asociado. 

### Comprensión de Quality Profile y Quality Gate

> El equipo debe identificar y comprender la configuración de calidad que se está aplicando al proyecto. No es obligatorio modificar el Quality Profile ni el Quality Gate, pero sí saber interpretar su función y justificar cualquier cambio realizado.

El perfil determina las reglas aplicadas al código; el gate establece las condiciones de aceptación del análisis. Se revisó la regla Java S3776 por superar el límite de complejidad. El nombre exacto del perfil y su evidencia quedan pendientes. Las cuatro condiciones incumplidas se detallan arriba y en QUALITY_PLAN. No se realizaron cambios intencionados de perfil ni gate durante la intervención. El gate no se modifica para conseguir un resultado verde.

> **Recordatorio:** el **Quality Profile** define qué reglas se aplican al análisis; el **Quality Gate** define qué condiciones debe cumplir el resultado para considerarse aceptable. No deben modificarse únicamente para “obtener verde”.

### Comprobación de que es un buen candidato

- [x] Está respaldado por una evidencia real de calidad.
- [x] La causa puede localizarse y comprenderse.
- [x] El cambio previsto tiene un alcance acotado.
- [x] No exige añadir funcionalidad innecesaria.
- [x] Requiere una decisión técnica justificable.
- [x] Su efecto puede comprobarse mediante pruebas.
- [x] Permite comparar evidencia de calidad antes/después.

---

## 3. Diagnóstico humano previo

> Esta sección debe completarse **antes de solicitar el análisis del agente**.

### Comprensión del problema

El diagnóstico previo quedó registrado en QUALITY_ISSUES, apartado 6. La complejidad de 16 supera el límite 15 debido a la combinación de validaciones y filtros. Se deben conservar el orden de validación, las excepciones y mensajes, los filtros y la disponibilidad. El riesgo es introducir regresiones al modificar una funcionalidad relevante. 

### Alternativas consideradas por el equipo

La alternativa humana documentada fue extraer únicamente las validaciones de fechas. No consta una tabla contemporánea de otras alternativas humanas; no se reconstruye como si hubiera existido antes del análisis.

### Propuesta humana inicial

1. Separar las validaciones de fechas en un método privado.
2. Mantener los filtros y el comportamiento existente.
3. Verificar fechas, búsqueda y disponibilidad mediante regresión y Sonar.

**Alternativa preferida inicialmente:**  extracción acotada, por separar responsabilidades sin rediseñar la búsqueda.

---

## 4. Contexto proporcionado al agente

- [x] Repositorio abierto.
- [x] Rama correcta.
- [x] `AGENTS.md` y skills aplicables.
- [x] `docs/quality/QUALITY_PLAN.md`.
- [x] Evidencia de Sonar / issue / métrica seleccionada.
- [ ] Quality Profile activo y reglas relevantes.
- [x] Quality Gate aplicado y condición(es) relevantes.
- [x] Código afectado y contexto necesario.
- [x] Pruebas existentes relacionadas.
- [x] Diagnóstico humano ya realizado.

**Herramienta / agente:** OpenAI Codex 
**Entorno:**  Visual Studio Code, Windows y PowerShell
**Modelo, si procede:**  No registrado

### Prompt principal

Analiza la incidencia INC-01 de SonarQube (java:S3776), relativa a la complejidad cognitiva del método search() de PropertyService.java, aplicando la skill Software quality analysis definida en AGENTS.md.

Consulta el Plan de Calidad (docs/quality/QUALITY_PLAN.md), el registro de incidencias (docs/quality/QUALITY_ISSUES.md) y el código afectado.

1. Explica la regla y por qué aparece la incidencia.
2. Evalúa su impacto en el contexto de Nexova.
3. Propón alternativas de tratamiento.
4. Indica los riesgos y las pruebas de regresión necesarias.
5. Recomienda una acción justificada.
6. No modifiques ningún archivo todavía.
7. Espera la aprobación humana.

> El prompt debe pedir análisis y alternativas antes de modificar archivos, y debe exigir aprobación humana previa a cualquier implementación.

---

## 5. Análisis y propuesta del agente

### Interpretación del problema

El agente identificó S3776 y coincidió en que las validaciones de fechas mezcladas con los filtros dificultaban la comprensión. Estimó una reducción de 16 a 11 puntos al extraerlas; 11 es una estimación, no una medición final confirmada. La intervención se relaciona con los objetivos de mantenibilidad y regresión del plan y con la reducción de incidencias del gate.

### Alternativas propuestas

Según las capturas del análisis del agente, se propusieron tres alternativas:

1. **Extraer la validación de fechas:** separa las precondiciones de la selección de alojamientos. Estimación de 11 puntos de complejidad para search() y 5 para el método auxiliar.
2. **Extraer también los filtros complejos con nombres de dominio:** aclara condiciones como la ciudad o los límites de precio, pero introduce más cambios y más puntos que revisar.
3. **Aplazar con justificación:** razonable si el equipo prioriza otra acción del Quality Gate o necesita preparar antes la cobertura de la búsqueda.

El agente recomendó la primera, con pruebas previas.

### Recomendación del agente

Modificar PropertyService.java mediante un método privado y añadir pruebas de fechas, filtros y disponibilidad antes de refactorizar. Evitar una reestructuración completa.
---

## 6. Comparación humano–agente y decisión aprobada

### Comparación de los análisis

| Aspecto | Diagnóstico humano | Análisis del agente | Coincidencia / diferencia |
|---|---|---|---|
| Causa | El método search() concentra las validaciones de fechas y los filtros de búsqueda. | Identifica la acumulación de condiciones y responsabilidades como causa de la complejidad cognitiva de 16 puntos. | Coincidencia en la causa del problema. |
| Impacto | Dificulta la comprensión y el mantenimiento del método, aumentando el riesgo de introducir errores. | Considera que la complejidad afecta a la mantenibilidad de una funcionalidad relevante del proyecto. | Ambos identifican un problema de mantenibilidad, no un fallo funcional. |
| Alternativas | Extraer las validaciones de fechas a un método privado independiente. | Recomienda extraer las validaciones de fechas y estima una reducción de la complejidad cognitiva de 16 a 11 puntos. | Coincidencia en la solución propuesta. El agente aporta una estimación de la mejora. |
| Riesgos | Alterar las validaciones, los mensajes de error o los resultados de búsqueda. | Identifica los mismos riesgos y destaca la necesidad de conservar el orden de las validaciones, los filtros y la disponibilidad. | Coincidencia en los riesgos. El agente aporta un análisis más detallado. |
| Verificación | Ejecutar pruebas de regresión, Maven y un nuevo análisis de SonarQube. | Propone ampliar las pruebas de regresión para cubrir fechas válidas e inválidas, filtros de búsqueda y disponibilidad. | Coincidencia en la estrategia. El agente concreta los casos de prueba necesarios. |

### Revisión humana de la propuesta

- [x] Coincidimos con la propuesta del agente.
- [ ] La modificamos antes de implementarla.
- [ ] La rechazamos y elegimos otra alternativa.
- [ ] Decidimos no intervenir y justificamos la deuda / posposición.

**Qué se acepta:**  

La propuesta del agente de extraer las validaciones de fechas del método search() de PropertyService.java a un método privado denominado validateSearchDates(). También se acepta la incorporación de pruebas de regresión antes de realizar la refactorización.

**Qué se modifica o rechaza:**  

No se modifica ni se rechaza la solución principal propuesta por el agente. Se limita la intervención a la extracción de las validaciones de fechas, evitando modificaciones innecesarias en los filtros de búsqueda y en otras funcionalidades.

**Justificación de la decisión:**  

La propuesta coincide con el diagnóstico humano inicial y permite reducir la complejidad cognitiva del método mediante un cambio acotado, comprensible y verificable. Además, mejora la separación de responsabilidades sin introducir nuevas funcionalidades ni alterar el comportamiento existente.

### Plan final aprobado

1. Incorporar pruebas de regresión que comprueben las validaciones de fechas, los filtros de búsqueda y la disponibilidad de los alojamientos.
2. Ejecutar Maven y JaCoCo antes de modificar el código de producción para establecer una referencia de verificación.
3. Extraer las validaciones de fechas al método privado validateSearchDates() y revisar el diff generado por el agente.
4. Ejecutar nuevamente las pruebas automatizadas y realizar un nuevo análisis de SonarQube para verificar la resolución de INC-01 y comparar los resultados con la línea base.

### Límites de la intervención

- **Qué archivos / componentes se pueden modificar:** PropertyService.java, PropertySearchTest.java y PropertyPublicationTests.java, además de la documentación y las evidencias relacionadas con la intervención.
- **Qué queda fuera de alcance:** La modificación de otras funcionalidades, la corrección de otras incidencias de SonarQube, los cambios en la arquitectura y las modificaciones del Quality Profile o del Quality Gate.
- **Qué comportamiento debe permanecer inalterado:** Las validaciones de fechas, el orden de las comprobaciones, los tipos de excepciones, los mensajes de error, los filtros de búsqueda y la comprobación de disponibilidad de los alojamientos.
- **Qué comprobaciones son obligatorias antes de integrar:** Revisar el diff, ejecutar las 20 pruebas automatizadas sin fallos ni errores, comprobar que Maven finaliza con BUILD SUCCESS, generar el informe de JaCoCo, verificar la resolución de INC-01 mediante SonarQube y comparar los resultados antes y después de la intervención.
---

## 7. Implementación o refactorización supervisada

### Tipo de mantenimiento

- [x] Preventivo.
- [ ] Perfectivo.
- [x] Refactorización orientada a calidad interna.
- [x] Resolución de deuda técnica documentada.
- [ ] Otro.

### Cambios realizados

| Archivo / componente | Cambio realizado | Motivo |
|---|---|---|
| PropertyService.java | Extracción de las tres validaciones de fechas del método search() al método privado validateSearchDates(). | Reducir la complejidad cognitiva y mejorar la separación de responsabilidades. |
| PropertySearchTest.java | Creación de ocho pruebas de regresión sobre validaciones de fechas, filtros de búsqueda y disponibilidad. | Comprobar que la refactorización no altera el comportamiento existente. |
| PropertyPublicationTests.java | Incorporación de una prueba de integración sobre la búsqueda con fechas incompletas. | Verificar el tratamiento del error y la respuesta del controlador ante una búsqueda inválida. |

### Revisión del diff

- [x] El cambio corresponde al problema seleccionado.
- [x] No se ha ampliado innecesariamente el alcance.
- [x] No se ha añadido funcionalidad no solicitada.
- [x] El comportamiento observable esperado se mantiene.
- [x] El equipo comprende el cambio realizado.
- [x] No se han eliminado tests para facilitar el cambio.
- [x] No se han debilitado aserciones o requisitos.
- [x] No se han ocultado o suprimido issues solo para mejorar métricas.
- [x] No aparecen archivos generados, temporales o ajenos.

### Problemas o ajustes durante la implementación

| Problema detectado | Decisión / corrección |
|---|---|
| Cobertura insuficiente de las pruebas existentes sobre el método search(). | Incorporar nueve pruebas de regresión antes de modificar el código de producción. |
| Riesgo de alterar las validaciones de fechas durante la refactorización. | Mantener las condiciones, el orden de las comprobaciones, las excepciones y los mensajes originales. |

No se detectaron errores de compilación ni fallos en las pruebas durante la refactorización. Las 20 pruebas automatizadas se ejecutaron correctamente antes y después de la intervención.

La refactorización queda registrada en el commit `e3156b1` de la rama `quality/sesion8-gestion-calidad`.

---

## 8. Pruebas de regresión y verificación

### Riesgo de regresión identificado

- **Qué podría romperse con la intervención:** Las validaciones de fechas, los mensajes de error, los filtros de búsqueda y la comprobación de disponibilidad de los alojamientos.
- **Qué comportamiento debe protegerse:** El funcionamiento original del método search(), tanto para búsquedas válidas como para búsquedas con datos incorrectos.

### Pruebas existentes reutilizadas

- PropertyServiceTest.java: pruebas unitarias relacionadas con las validaciones y la publicación de inmuebles.
- PropertyPublicationTests.java: pruebas de integración relacionadas con la publicación y consulta de inmuebles.

### Pruebas añadidas o modificadas

| Prueba | Qué protege | Motivo |
|---|---|---|
| PropertySearchTest.java — Validaciones de fechas (6 casos parametrizados) | Fechas incompletas, fechas pasadas y fechas de salida incorrectas, incluyendo sus mensajes de error. | Garantizar que las validaciones mantienen su comportamiento después de la refactorización. |
| PropertySearchTest.java — Búsqueda mediante filtros | Ciudad, tipo de alojamiento, huéspedes, precio, reserva instantánea y servicios. | Comprobar que los filtros de búsqueda no se ven afectados. |
| PropertySearchTest.java — Búsqueda con disponibilidad | Validación de fechas correctas y exclusión de alojamientos no disponibles. | Mantener el comportamiento de la búsqueda por disponibilidad. |
| PropertyPublicationTests.java — Búsqueda con fechas incompletas | Respuesta del controlador, mensaje de error y recuperación del listado de inmuebles. | Verificar el comportamiento observable desde la aplicación. |

### Ejecución reproducible

```powershell
.\mvnw.cmd test
.\mvnw.cmd clean verify
```

- **Resultado de tests:** Todas las pruebas superadas antes y después de la refactorización.
- **Resultado del build:** BUILD SUCCESS.
- **Número de tests, si procede:** 20 pruebas automatizadas, de las cuales 9 se incorporaron durante esta intervención.
- **Fallos / errores:** 0 fallos, 0 errores y 0 pruebas omitidas.
- **Observaciones:** Se ha generado correctamente el informe XML de JaCoCo. No se han eliminado pruebas existentes ni se han debilitado sus aserciones. La verificación completa se realizó mediante clean verify.

### Evidencia de no regresión

- **Caso funcional relevante comprobado:** Búsqueda de inmuebles con una única fecha introducida.
- **Resultado esperado:** Mostrar el mensaje "Indica tanto la fecha de entrada como la de salida." y recuperar el listado de inmuebles.
- **Resultado obtenido:** La prueba se supera tanto antes como después de la refactorización.
- **Qué demuestra:** La extracción de las validaciones de fechas conserva el comportamiento comprobado por las pruebas de regresión.

### Evidencias

- [Pruebas incorporadas mediante IA](../evidences/s8/ia_pruebas_regresion_inc01.png).
- [Verificación antes de la refactorización](../evidences/s8/verify_antes_refactorizacion.png).
- [Verificación después de la refactorización](../evidences/s8/verify_despues_refactorizacion.png).

---

## 9. Nuevo análisis de calidad y comparación antes/después

### Ejecución de Sonar

Los comandos utilizados durante la sesión S8 fueron:

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd sonar:sonar
```

- **Fecha de los análisis:** 09/12/2026.
- **Commit inicial:** `812203f`.
- **Commit posterior a la intervención:** `e3156b1`.
- **Rama de trabajo:** `quality/sesion8-gestion-calidad`.
- **Proyecto analizado:** Nexova.

### Comparación

| Indicador | Antes | Después | Interpretación |
|---|---:|---:|---|
| Issue / regla seleccionada (java:S3776) | 1 incidencia abierta | 0 incidencias abiertas | INC-01 resuelta. |
| Calificación de mantenibilidad | A | A | Se mantiene la calificación. |
| Deuda técnica global | 2 h 13 min | 2 h 7 min | Reducción de 6 minutos. |
| Deuda técnica del código nuevo | 20 min | 14 min | Reducción de 6 minutos. |
| Cobertura global | 40,9 % | 51,9 % | Incremento de 11 puntos porcentuales. |
| Cobertura del código nuevo | 34,5 % | 62,7 % | Se supera el mínimo exigido del 60 %. |
| Cobertura global de condiciones | 19,2 % | 42,4 % | Mejora parcial, todavía inferior al 60 %. |
| Duplicación | 0,0 % | 0,0 % | Sin cambios. |
| Quality Profile | Sonar way (Java) | Sonar way (Java) | No se han realizado modificaciones intencionadas. |
| Quality Gate | FAILED | FAILED | Mejora parcial sin superar todavía el Quality Gate. |
| Condiciones incumplidas del Quality Gate | 4 | 3 | Se supera la condición de cobertura del código nuevo. |
| Code Smells | 14 | 13 | Se elimina una incidencia de mantenibilidad. |
| Incidencias en código nuevo | 2 | 1 | Reducción de una incidencia. |
| Ratio de deuda técnica global | 0,5 % | 0,4 % | Mejora de la mantenibilidad. |
| Security Hotspots | 1 | 1 | Fuera del alcance de esta intervención. Se resolvió en S9 (INC-09). |
| Problemas de fiabilidad | 0 | 0 | No aparecen nuevos problemas. |
| Problemas de seguridad | 0 | 0 | No aparecen nuevas incidencias de seguridad. |

### Consistencia de la comparación

- **¿Se ha utilizado el mismo Quality Profile antes y después?:** si
- **¿Se ha utilizado el mismo Quality Gate antes y después?:** Sí, PlayTime-Code-Gate.
- **Si alguno ha cambiado, justificar el motivo y explicar cómo afecta a la comparación:** No se han realizado modificaciones intencionadas en el Quality Profile ni en el Quality Gate para mejorar artificialmente los resultados.

Ambos análisis se han realizado sobre el mismo proyecto de SonarQube y con el mismo criterio de código nuevo.

La línea base corresponde al commit 812203f, mientras que el análisis posterior corresponde al commit e3156b1 de la rama quality/sesion8-gestion-calidad.

SonarQube muestra los resultados bajo main, aunque el segundo análisis se ha realizado desde la rama de trabajo, que se integró después en main mediante la PR #43.

La comparación incluye tanto la incorporación de nueve pruebas de regresión como la refactorización del método search(). Por tanto, las mejoras de cobertura no pueden atribuirse exclusivamente a la refactorización.

### Resultado sobre el problema seleccionado

- [x] Resuelto.
- [ ] Mejorado parcialmente.
- [ ] Se mantiene, pero la decisión queda justificada.
- [ ] Ha aparecido un efecto no esperado que requiere revisión.

**Interpretación del cambio:**

La extracción de las validaciones de fechas ha permitido eliminar la incidencia de complejidad cognitiva detectada por SonarQube y reducir la deuda técnica estimada en seis minutos.

Las 20 pruebas automatizadas se han ejecutado correctamente antes y después de la refactorización, sin detectar regresiones.

**¿La mejora de la métrica corresponde realmente a una mejora del código?:** Sí.

**Justificación:**

El método search() presenta una separación de responsabilidades más clara al delegar las validaciones de fechas en validateSearchDates().

La mejora no se ha conseguido mediante la desactivación de reglas, la supresión de incidencias o la eliminación de pruebas, sino mediante una refactorización acotada y verificada.

No se ha confirmado numéricamente la complejidad cognitiva final, pero se ha comprobado que SonarQube ya no muestra incidencias abiertas asociadas a la regla java:S3776.

La mejora global de cobertura está relacionada también con la incorporación de nuevas pruebas de regresión.

> La comparación debe hacerse sobre el mismo proyecto y un contexto equivalente. Si cambia la rama, el commit, el alcance analizado o cualquier condición relevante, debe explicarse.

---
## 10. Actualización de documentación y deuda técnica

### `docs/quality/QUALITY_PLAN.md`

- [x] Se ha actualizado la incidencia / deuda seleccionada.
- [x] Se ha registrado la decisión adoptada.
- [x] Se ha añadido la evidencia antes/después.
- [x] Se ha registrado el Quality Profile y Quality Gate utilizados cuando sean relevantes.
- [x] Se ha indicado el commit / fecha correspondiente.
- [x] Se han actualizado las acciones de mejora correspondientes.

Documentación relacionada:

- [Plan de Calidad](../quality/QUALITY_PLAN.md).
- [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).

### Deuda pendiente

- **Qué queda pendiente después del Hito 3:** Tras la intervención realizada durante S8, permanecen 13 Code Smells, un Security Hotspot pendiente de revisión y tres condiciones incumplidas del Quality Gate. El Security Hotspot se resolvió en S9 (apartado 14).
- **Qué se acepta conscientemente:** Se mantiene temporalmente la deuda técnica restante, sin realizar correcciones adicionales fuera del alcance aprobado. Su aceptación definitiva o aplazamiento deberá justificarse.
- **Motivo:** Se prioriza una intervención acotada, comprensible y verificable frente a una modificación generalizada del código destinada únicamente a mejorar las métricas.
- **Prioridad futura:** Revisar el Security Hotspot, mejorar la cobertura global de condiciones, analizar las incidencias de mantenibilidad pendientes y seleccionar un candidato adecuado para las próximas actividades de mantenimiento.

---

## 11. Evidencias

| Evidencia | Captura / enlace |
|---|---|
| Línea base Sonar / evidencia inicial | [Código nuevo](../evidences/s8/baseline_new_code.png), [Código completo](../evidences/s8/baseline_overall_code.png), [Mantenibilidad](../evidences/s8/baseline_maintainability.png) |
| Quality Profile y reglas relevantes | Sonar way (Java). [Regla java:S3776](../evidences/s8/incidencia_complejidad_cognitiva.png) |
| Quality Gate y condiciones relevantes | [Quality Gate inicial](../evidences/s8/baseline_new_code.png), [Interpretación en QUALITY_PLAN.md](../quality/QUALITY_PLAN.md) |
| Problema / issue / deuda seleccionada | [INC-01](../evidences/s8/incidencia_complejidad_cognitiva.png) |
| Diagnóstico humano previo | [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md) |
| Prompt y análisis del agente | [Parte 1](../evidences/s8/analisis_ia_complejidad_cognitiva_1.png), [Parte 2](../evidences/s8/analisis_ia_complejidad_cognitiva_2.png), [Parte 3](../evidences/s8/analisis_ia_complejidad_cognitiva_3.png), [Parte 4](../evidences/s8/analisis_ia_complejidad_cognitiva_4.png) |
| Comparación humano–agente | Apartado 6 de esta ficha. |
| Plan final aprobado | Apartado 6 de esta ficha. |
| Diff / refactorización realizada | [Intervención del agente](../evidences/s8/ia_refactorizacion_inc01.png), [Commit e3156b1](https://github.com/pabloahijon/Nexova/commit/e3156b1) |
| Pruebas de regresión | [Pruebas incorporadas](../evidences/s8/ia_pruebas_regresion_inc01.png) |
| clean verify correcto | [Antes](../evidences/s8/verify_antes_refactorizacion.png), [Después](../evidences/s8/verify_despues_refactorizacion.png) |
| Sonar antes/después | [Línea base](../evidences/s8/baseline_overall_code.png), [Nuevo análisis](../evidences/s8/analisis_sonar_despues_refactorizacion.png), [Resultados globales posteriores](../evidences/s8/despues_overall_code.png) |
| Resolución de INC-01 | [Incidencia resuelta](../evidences/s8/inc01_resuelta.png) |
| Evolución de código nuevo | [Resultados posteriores](../evidences/s8/despues_new_code.png) |
| Evolución de mantenibilidad | [Resultados posteriores](../evidences/s8/despues_maintainability.png) |
| Incidencias restantes | [Incidencias después de la intervención](../evidences/s8/despues_issues.png) |
| QUALITY_PLAN.md actualizado | [Plan de Calidad](../quality/QUALITY_PLAN.md) |
| QUALITY_ISSUES.md actualizado | [Registro de incidencias](../quality/QUALITY_ISSUES.md) |
| Pull Request / revisión | [PR #43](https://github.com/pabloahijon/Nexova/pull/43) |

---

## 12. Pull Request, integración y revisión

- **PR:** [#43](https://github.com/pabloahijon/Nexova/pull/43), abierta por Hugo Fernández Blanco.
- **Issue / deuda vinculada:** INC-01 — Complejidad cognitiva en PropertyService.java, documentada en QUALITY_ISSUES.md.
- **Rama origen:** quality/sesion8-gestion-calidad.
- **Rama destino:** main.
- **Revisor/a:** Pablo Ahijón Hormigos.
- **Estado:** Aprobada e integrada en main.

### Revisión de la PR

- [x] El problema de calidad está claramente identificado.
- [x] La intervención está justificada.
- [x] El alcance es correcto.
- [x] El diff es comprensible y acotado.
- [x] Las pruebas de regresión son suficientes.
- [x] Build y tests son correctos.
- [x] Existe evidencia Sonar antes/después.
- [x] El Quality Profile y Quality Gate utilizados están identificados y comprendidos.
- [x] Cualquier cambio de Quality Profile / Quality Gate está justificado y no busca únicamente mejorar métricas.
- [x] La documentación afectada está actualizada.
- [x] El uso de IA está declarado.
- [x] Las decisiones humanas relevantes son trazables.

### Observaciones del revisor

- Revisada y aprobada por Pablo Ahijón Hormigos.
- Integrada en main tras la aprobación.

---

## 13. Conclusión y defensa

### Conclusión

- **Problema de calidad seleccionado:** Complejidad cognitiva excesiva del método search() de PropertyService.java, correspondiente a INC-01 y a la regla java:S3776.
- **Por qué se priorizó:** Afecta a una funcionalidad relevante de Nexova y permite realizar una intervención localizada, comprensible y verificable.
- **Qué diagnosticó inicialmente el equipo:** El método concentra las validaciones de fechas y los filtros de búsqueda, alcanzando una complejidad cognitiva de 16 puntos frente al límite de 15.
- **Qué aportó el agente:** OpenAI Codex confirmó el diagnóstico, propuso extraer las validaciones de fechas y concretó las pruebas de regresión necesarias.
- **En qué coincidieron o discreparon ambos análisis:** Ambos coincidieron en la causa, el impacto y la solución principal. El agente aportó un análisis más detallado de los riesgos y de las pruebas necesarias.
- **Qué decisión humana fue más importante:** Aprobar una intervención acotada y exigir la incorporación y ejecución de pruebas de regresión antes de modificar el código de producción.
- **Qué cambio se realizó:** Extracción de las tres validaciones de fechas al método privado validateSearchDates().
- **Cómo se protegió frente a regresiones:** Se incorporaron nueve pruebas y se ejecutaron las 20 pruebas automatizadas antes y después de la refactorización, sin fallos ni errores.
- **Qué cambió en Sonar / calidad:** Se resolvió INC-01, los Code Smells se redujeron de 14 a 13, la deuda técnica disminuyó seis minutos y la cobertura global aumentó del 40,9 % al 51,9 %. La cobertura del código nuevo alcanzó el 62,7 %.
- **Qué Quality Profile y Quality Gate se utilizaron y cómo influyeron en el análisis:** Se utilizó el Quality Profile activo de Java, Sonar Way, y el Quality Gate PlayTime-Code-Gate. Este último permitió identificar las condiciones de calidad incumplidas y comprobar su evolución.
- **Qué deuda queda pendiente:** 13 Code Smells, un Security Hotspot, resuelto después en S9, y tres condiciones incumplidas del Quality Gate.

### Estado final

Estado provisional de la intervención realizada durante S8:

- [x] Problema real de calidad seleccionado y justificado.
- [x] Diagnóstico humano realizado antes de usar IA.
- [x] Análisis agéntico documentado.
- [x] Comparación humano–agente realizada.
- [x] Plan aprobado explícitamente.
- [x] Cambio / refactorización revisado.
- [x] Pruebas de regresión ejecutadas.
- [x] Build completo correcto.
- [x] Sonar ejecutado antes y después.
- [x] Quality Profile identificado y reglas relevantes comprendidas.
- [x] Quality Gate identificado e interpretado correctamente.
- [x] Cualquier cambio de Quality Profile / Quality Gate está justificado.
- [x] Resultado interpretado, no solo capturado.
- [x] QUALITY_PLAN.md actualizado.
- [ ] Evidencias completadas.
- [x] PR revisable / integrada según corresponda.

### Resumen breve para defensa

**Problema seleccionado:** Complejidad cognitiva excesiva del método search() de PropertyService.java.

**Evidencia inicial:** SonarQube detectó una complejidad cognitiva de 16 puntos frente al límite establecido de 15.

**Diagnóstico humano:** El método concentra demasiadas responsabilidades al combinar las validaciones de fechas y los filtros de búsqueda.

**Qué propuso el agente:** Extraer las validaciones de fechas a un método privado y ampliar las pruebas de regresión.

**Qué aceptó / modificó / rechazó el equipo:** Se aceptó la propuesta principal del agente, limitando el alcance de la intervención y exigiendo pruebas antes y después de la refactorización.

**Cambio realizado:** Creación del método privado validateSearchDates() y extracción de las tres validaciones de fechas existentes.

**Regresión ejecutada:** Incorporación de nueve pruebas nuevas y ejecución de las 20 pruebas automatizadas sin fallos ni errores antes y después de la refactorización.

**Resultado Sonar antes/después:** INC-01 resuelta, reducción de 14 a 13 Code Smells, disminución de seis minutos de deuda técnica y aumento de la cobertura global del 40,9 % al 51,9 %. Las condiciones incumplidas del Quality Gate se redujeron de cuatro a tres.

**Quality Profile / Quality Gate utilizados:** Sonar way (Java) y PlayTime-Code-Gate.

**Conclusión:** La intervención ha permitido mejorar la mantenibilidad del código sin detectar regresiones en las pruebas ejecutadas. El uso de IA ha estado supervisado mediante diagnóstico humano previo, aprobación de la propuesta, revisión del código y verificación de los resultados.

La intervención realizada durante S8 queda documentada como avance para el Hito 3, cuyo desarrollo y cierre definitivo se completarán conforme a la planificación de S9 y S10.

---

## 14. Continuación del Hito 3 en S9: intervención sobre INC-09

> Durante S9 el Hito 3 continúa con una segunda intervención de mantenimiento, seleccionada a partir del [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md). Este apartado sigue la misma estructura que los apartados 1–13, aplicada a INC-09.

### 14.1. Identificación

- **Equipo / empresa:** Nexova (Grupo 05).
- **Integrantes:** Pablo Ahijón Hormigos, Irene Caraballo Jerez, Anaís Chiquito Patiño, Hugo Fernández Blanco y Ronald Denis Pilataxi Lema.
- **Repositorio:** https://github.com/pabloahijon/Nexova
- **Rama de trabajo:** quality/sesion9-mantenimiento-calidad (parte 1) y quality/sesion9-mantenimiento-calidad-parte2 (parte 2).
- **Commit / versión de partida:** 3712a6d, 0.0.1-SNAPSHOT.
- **Commit final de la intervención:** 987d2e0.
- **Problema de calidad / deuda / issue seleccionada:** INC-09, expresión regular potencialmente lenta en UserService.register().
- **Regla Sonar, métrica o referencia asociada:** java:S5852 (Security Hotspot, categoría Denial of Service).
- **Quality Profile activo:** Sonar way (Java) al iniciar la intervención. Software&Solutions en el análisis final (ver apartado 14.9).
- **Quality Gate aplicado:** PlayTime-Code-Gate al iniciar la intervención. Software&Solutions en el análisis final (ver apartado 14.9).
- **Responsable principal de la intervención:** Irene Caraballo Jerez.
- **Participantes y contribución de cada uno:** Irene Caraballo Jerez (selección, diagnóstico y pruebas de regresión) y Pablo Ahijón Hormigos (análisis con el agente, refactorización y verificación).


### 14.2. Punto de partida y selección del objetivo

#### Evidencia de partida

- **Referencia en `docs/quality/QUALITY_PLAN.md`:** [QUALITY_PLAN.md](../quality/QUALITY_PLAN.md), apartados 11, 15 y 14.4; [QUALITY_ISSUES.md](../quality/QUALITY_ISSUES.md), INC-09.
- **Línea base Sonar utilizada:** análisis posterior a la intervención de S8 ([resultados globales](../evidences/s8/despues_overall_code.png)).
- **Evidencia del problema:** [Security Hotspot detectado](../evidences/s8/security_hotspot.png).
- **Rama / commit analizado:** main, 3712a6d.
- **Quality Profile activo:** Sonar way (Java).
- **Regla relevante:** java:S5852 — uso de expresiones regulares vulnerables a backtracking excesivo.
- **Quality Gate aplicado:** PlayTime-Code-Gate.
- **Estado del Quality Gate:** FAILED (3 condiciones incumplidas tras S8).
- **Métrica relevante:** 1 Security Hotspot, 0,0 % de hotspots revisados, calificación de revisión de seguridad E.
- **Archivo / componente afectado:** UserService.java, constante EMAIL_PATTERN y método register().

#### Motivo de selección

El registro de usuarios es un flujo funcional relevante. La expresión regular utilizada para validar el correo electrónico puede provocar un consumo excesivo de CPU ante entradas largas y maliciosas, y el servidor no limita la longitud del correo. Es la única incidencia pendiente de prioridad alta y su causa está localizada en un único punto del código.

#### Comprensión de Quality Profile y Quality Gate

El Quality Profile Sonar way determina que la regla java:S5852 se aplique al código Java. Al tratarse de un Security Hotspot, SonarQube no lo considera una vulnerabilidad confirmada, sino un punto que requiere revisión humana. Mientras no se revise, la calificación de revisión de seguridad permanece en E.

El Quality Gate PlayTime-Code-Gate no incluye una condición específica sobre hotspots, por lo que esta intervención no busca cambiar su estado. No se modificarán el Quality Profile ni el Quality Gate durante la intervención.

#### Comprobación de que es un buen candidato

- [x] Está respaldado por una evidencia real de calidad.
- [x] La causa puede localizarse y comprenderse.
- [x] El cambio previsto tiene un alcance acotado.
- [x] No exige añadir funcionalidad innecesaria.
- [x] Requiere una decisión técnica justificable.
- [x] Su efecto puede comprobarse mediante pruebas.
- [x] Permite comparar evidencia de calidad antes/después.


### 14.3. Diagnóstico humano previo

> Esta sección se completó **antes de solicitar el análisis del agente**.

El diagnóstico humano completo se recoge en el apartado 8 del [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).

#### Comprensión del problema

En la expresión regular `^[^@\s]+@[^@\s]+\.[^@\s]+$`, el bloque del dominio `[^@\s]+` también acepta puntos y se solapa con el `\.` siguiente. Ante un correo largo sin punto en el dominio se produce backtracking y el tiempo de validación crece de forma cuadrática. Además, el servidor no limita la longitud del correo.

#### Alternativas consideradas por el equipo

1. Limitar la longitud del correo a 254 caracteres.
2. Reescribir la expresión regular sin solapamiento.
3. Sustituir la expresión regular por una validación manual (descartada).
4. Marcar el hotspot como seguro (descartada).

#### Propuesta humana inicial

1. Comprobar la longitud máxima del correo antes de aplicar la expresión regular.
2. Reescribir la expresión regular sin solapamiento.
3. Mantener el resto de validaciones y mensajes de error.
4. Verificar mediante pruebas de regresión, `clean verify` y un nuevo análisis de SonarQube.

**Alternativa preferida inicialmente:** combinación de las alternativas 1 y 2.


### 14.4. Contexto proporcionado al agente

- [x] Repositorio abierto.
- [x] Rama correcta.
- [x] `AGENTS.md` y skills aplicables.
- [x] `docs/quality/QUALITY_PLAN.md`.
- [x] Evidencia de Sonar / issue / métrica seleccionada.
- [x] Quality Profile activo y reglas relevantes.
- [x] Quality Gate aplicado y condición(es) relevantes.
- [x] Código afectado y contexto necesario.
- [x] Pruebas existentes relacionadas.
- [x] Diagnóstico humano ya realizado.

**Herramienta / agente:** Claude (Anthropic).
**Entorno:** aplicación de Claude con acceso al repositorio de GitHub.
**Modelo:** Claude Opus 5.5.

#### Prompt principal

Analiza la incidencia INC-09 de SonarQube (java:S5852), relativa a la expresión regular EMAIL_PATTERN utilizada en el método register() de UserService.java, aplicando la skill Software quality analysis definida en AGENTS.md.

Consulta el Plan de Calidad (docs/quality/QUALITY_PLAN.md), el registro de incidencias (docs/quality/QUALITY_ISSUES.md), incluido el diagnóstico humano del apartado 8, y el código afectado.

1. Explica la regla y por qué aparece el Security Hotspot.
2. Evalúa si el riesgo es real en el contexto de Nexova.
3. Contrasta el diagnóstico humano y señala coincidencias, aportaciones o discrepancias.
4. Propón alternativas de tratamiento.
5. Indica los riesgos y las pruebas de regresión necesarias.
6. Recomienda una acción justificada.
7. No modifiques ningún archivo todavía.
8. Espera la aprobación humana.


### 14.5. Análisis y propuesta del agente

#### Interpretación del problema

La regla java:S5852 señala expresiones regulares cuyo tiempo de ejecución puede crecer de forma superlineal con la longitud de la entrada debido al backtracking.

En `^[^@\s]+@[^@\s]+\.[^@\s]+$`, la parte del dominio está formada por `[^@\s]+`, un punto literal y otro `[^@\s]+`. Como el primer bloque también acepta puntos, una misma entrada puede repartirse de muchas formas entre los tres elementos.

El agente matiza el caso de riesgo descrito en el diagnóstico humano:

- Un correo largo **sin ningún punto** en el dominio se rechaza en tiempo lineal, ya que el motor solo busca un punto que no existe.
- El caso problemático es un dominio con **muchos puntos consecutivos seguido de un carácter que impide la coincidencia final**, por ejemplo `"a@" + "." * n + "@"`. Para cada posible reparto de los puntos entre el primer bloque y el punto literal, el segundo bloque vuelve a recorrer el resto de la cadena antes de fallar, por lo que el tiempo crece de forma **cuadrática**.

#### ¿Es un riesgo real en Nexova?

Sí. El método register() aplica la expresión regular sin comprobar antes la longitud del correo, y la restricción `type="email"` del formulario solo actúa en el navegador. Con el tamaño máximo de petición por defecto de Tomcat (2 MB) es posible enviar un correo de cerca de dos millones de caracteres, lo que podría mantener ocupado un hilo del servidor durante un tiempo muy elevado.

#### Alternativas propuestas

| Alternativa | Valoración del agente |
|---|---|
| 1. Limitar la longitud del correo a 254 caracteres antes de la expresión regular | Mitiga el riesgo: con 254 caracteres el peor caso es de unas 64.000 operaciones, un coste despreciable. No elimina la causa |
| 2. Reescribir la expresión regular como `^[^@\s]+@[^@\s.]+(\.[^@\s.]+)+$` | Elimina la causa: las etiquetas del dominio no admiten puntos y solo pueden separarse por un punto literal, por lo que no existe ambigüedad ni backtracking excesivo |
| 3. Utilizar la anotación `@Email` de Jakarta Bean Validation | Descartada: añade una dependencia, desplaza la validación fuera del servicio y cambia el conjunto de correos aceptados |
| 4. Marcar el Security Hotspot como seguro sin cambios | Descartada: el riesgo es explotable |

#### Cambios de comportamiento detectados

La nueva expresión regular dejaría de aceptar correos que actualmente se aceptan:

- `a@.b.c` (dominio que empieza por punto).
- `a@b..c` (puntos consecutivos).
- `a@b.c.` (dominio que termina en punto), caso no identificado en el diagnóstico humano.

Ninguno de ellos es una dirección válida, por lo que el cambio se considera aceptable.

#### Riesgos y pruebas de regresión recomendadas

- Correos válidos que deben seguir aceptándose: `ana@uclm.es`, `a.b@sub.dominio.com`, correos con mayúsculas o espacios al inicio y al final (se normalizan).
- Correos inválidos que deben seguir rechazándose: sin `@`, sin dominio, sin punto en el dominio, con espacios intermedios y con más de una `@`.
- Correo de 255 caracteres: debe rechazarse con el mensaje de formato no válido.
- Prueba de tiempo con `"a@" + "." * 50000 + "@"`: debe resolverse en menos de un segundo. **Con el código actual esta prueba fallará**, lo que sirve como evidencia del problema antes de la refactorización.
- Comprobar que los mensajes de error no cambian.

#### Recomendación del agente

Aplicar la combinación de las alternativas 1 y 2, coincidiendo con la propuesta humana:

1. Añadir una constante `MAX_EMAIL_LENGTH = 254` y comprobar la longitud antes de aplicar la expresión regular, reutilizando el mensaje actual de formato no válido.
2. Sustituir EMAIL_PATTERN por la expresión regular sin solapamiento.

Tras el nuevo análisis, si SonarQube mantiene el Security Hotspot, el equipo deberá revisarlo manualmente y marcarlo como revisado, justificando la decisión.

El agente no ha modificado ningún archivo y queda a la espera de la aprobación humana.


### 14.6. Comparación humano–agente y decisión aprobada

#### Comparación de los análisis

| Resultado | Detalle |
|---|---|
| **Coincide** | Misma regla, archivo y método afectados. Misma valoración de las alternativas 3 y 4. Misma recomendación: limitar la longitud a 254 caracteres y reescribir la expresión regular sin solapamiento. Mismas pruebas básicas de correos válidos e inválidos |
| **Aporta** | Identifica correctamente la entrada que provoca el backtracking cuadrático (dominio con muchos puntos consecutivos seguido de un carácter que impide la coincidencia). Cuantifica el riesgo con el tamaño máximo de petición de Tomcat. Detecta un cambio de comportamiento adicional (`a@b.c.`). Advierte de que el hotspot puede requerir una revisión manual en SonarQube |
| **Contradice** | El diagnóstico humano situaba el riesgo en un correo largo sin ningún punto en el dominio. El agente demuestra que ese caso se resuelve en tiempo lineal |
| **Rechazado** | No se ha rechazado ninguna parte de la propuesta: el agente no inventa datos, no oculta la incidencia, no cambia requisitos ni propone modificar código ajeno |

#### Revisión humana de la propuesta

El equipo ha revisado la discrepancia sobre el caso de riesgo y acepta la corrección del agente, ya que el punto literal solo puede colocarse de muchas formas distintas cuando el dominio contiene puntos. La propuesta de tratamiento no cambia, pero la prueba de rendimiento se diseñará con la entrada indicada por el agente.

Se acepta que la nueva expresión regular rechace `a@.b.c`, `a@b..c` y `a@b.c.`, por no tratarse de direcciones válidas.

#### Plan final aprobado

**Alcance**

- Archivo de producción: UserService.java.
- Elementos afectados: constante EMAIL_PATTERN, nueva constante MAX_EMAIL_LENGTH y la comprobación del correo en register().
- Archivo de pruebas nuevo: UserServiceTest.java.

**Cambio**

- Tipo de mantenimiento: preventivo.
- Añadir `MAX_EMAIL_LENGTH = 254` y rechazar los correos que la superen antes de aplicar la expresión regular, con el mensaje actual de formato no válido.
- Sustituir EMAIL_PATTERN por `^[^@\s]+@[^@\s.]+(\.[^@\s.]+)+$`.
- Alternativa elegida: combinación de las alternativas 1 y 2.
- Riesgo asumido: la nueva expresión rechaza `a@.b.c`, `a@b..c` y `a@b.c.`, que antes se aceptaban. El riesgo de rechazar algún correo válido se cubre con las pruebas de correos válidos.

**Orden de la intervención**

1. Añadir pruebas de correos válidos e inválidos, que deben superarse con el código actual.
2. Añadir la prueba de rendimiento, que debe fallar con el código actual como evidencia del problema.
3. Ejecutar `.\mvnw.cmd clean verify` y registrar el resultado previo.
4. Aplicar la refactorización aprobada.
5. Ejecutar `.\mvnw.cmd clean verify` y comprobar que todas las pruebas se superan.
6. Ejecutar un nuevo análisis de SonarQube y compararlo con la línea base.

**Criterio de aceptación**

- Todas las pruebas automatizadas se superan, sin eliminar ni debilitar pruebas existentes.
- La prueba de rendimiento se resuelve en menos de un segundo.
- El Security Hotspot desaparece o queda revisado y justificado en SonarQube.
- No aparecen nuevas incidencias en el código modificado.

**Criterio de reversión**

- Se revertirá el cambio si deja de aceptarse algún correo válido o si se produce cualquier regresión funcional.

#### Límites de la intervención

- No se modifican el resto de validaciones de register(), los mensajes de error, el formulario de registro ni la entidad User.
- No se modifican el Quality Profile ni el Quality Gate.
- No se tratan otras incidencias del registro.
- El agente implementará únicamente el cambio aprobado. Cualquier cambio adicional requerirá una nueva aprobación humana.

#### Ampliación del plan aprobado tras el análisis posterior

**Hallazgo:** el análisis de SonarQube realizado tras la refactorización (commit 5ce1861) detectó una nueva incidencia en la expresión regular introducida: java:S5998 — *Regular expressions should not overflow the stack* (Bug, severidad Major), en la constante EMAIL_PATTERN de UserService.java.

El grupo repetido `(\.[^@\s.]+)+` hace que el motor de expresiones regulares de Java utilice recursión por cada repetición. Se ha comprobado que la expresión regular, aplicada sin límite de longitud, provoca `StackOverflowError` a partir de unos 10.000 caracteres. En register() el riesgo está mitigado, ya que la longitud máxima de 254 caracteres se comprueba antes de aplicar la expresión regular, pero el plan aprobado exigía no introducir nuevas incidencias en el código modificado.

**Cambio aprobado:** sustituir el grupo repetido por un grupo no capturador con cuantificador posesivo:

`^[^@\s]+@[^@\s.]+(?:\.[^@\s.]+)++$`

El cuantificador posesivo evita la recursión y el backtracking sobre las repeticiones del grupo, manteniendo el mismo conjunto de correos aceptados y rechazados.

**Alcance:** únicamente la constante EMAIL_PATTERN. Se mantienen el límite de 254 caracteres, los mensajes de error y las pruebas existentes.

**Verificación prevista:**

- Las 37 pruebas automatizadas, incluidas las 17 de UserServiceTest, deben seguir superándose.
- En el nuevo análisis de SonarQube debe desaparecer java:S5998 y no debe reaparecer el Security Hotspot java:S5852.

**Criterio de reversión:** si falla alguna prueba o SonarQube mantiene alguna de las dos incidencias, se documentará el resultado y se decidirá de nuevo el tratamiento.

### 14.7. Implementación supervisada

- **Tipo de mantenimiento:** preventivo.
- **Archivo modificado:** UserService.java.
- **Cambios realizados:**
  - Nueva expresión regular `^[^@\s]+@[^@\s.]+(\.[^@\s.]+)+$`.
  - Nueva constante `MAX_EMAIL_LENGTH = 254`, comprobada antes de aplicar la expresión regular.
  - Se mantiene el mensaje de error y el resto de validaciones de register().
- **Commit de refactorización:** 26eac04.
- **Revisión del diff:** cambio de dos líneas en la lógica de validación y una constante nueva, sin cambios ajenos al plan aprobado.

**Segundo cambio, tras la ampliación del plan aprobado:**

- **Cambio realizado:** el grupo repetido pasa a ser un grupo no capturador con cuantificador posesivo. La expresión final es `^[^@\s]+@[^@\s.]+(?:\.[^@\s.]+)++$`.
- **Commit de refactorización:** 987d2e0.
- **Revisión del diff:** cambio de una sola línea en la constante EMAIL_PATTERN. No se modifican el límite de longitud, los mensajes de error ni las pruebas.

En la revisión previa a la entrega, EMAIL_PATTERN pasó a ser un Pattern compilado una sola vez (commit cd37f6d), con la misma expresión regular, para resolver la incidencia java:S4248.

### 14.8. Pruebas de regresión y verificación

- **Pruebas añadidas:** nueva clase UserServiceTest con 17 ejecuciones (correos válidos, normalización, longitud máxima, correos inválidos, puntos incorrectos en el dominio y entrada maliciosa).
- **Antes de la refactorización:** 37 pruebas, 5 fallos esperados en UserServiceTest (4 casos de comportamiento nuevo y el timeout de 1 s con la entrada maliciosa). [Evidencia](../evidences/s9/verify_antes_refactorizacion.png).
- **Después de la refactorización:** 37 pruebas y 0 fallos. UserServiceTest supera sus 17 pruebas en 0,43 s.
- **Después del segundo cambio (987d2e0):** 37 pruebas, 0 fallos y 0 errores. UserServiceTest supera sus 17 pruebas y Maven finaliza con BUILD SUCCESS. [Evidencia](../evidences/s9/verify_despues_refactorizacion.png).
- **Incidencia ajena detectada:** durante la verificación apareció un error ya existente en main en PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving. Al estar fuera del alcance aprobado, se corrigió de forma independiente en la PR #44.

### 14.9. Nuevo análisis de calidad y comparación antes/después

#### Ejecución de Sonar

Los comandos utilizados durante la sesión S9 fueron:

```powershell
.\mvnw.cmd clean verify -Dmaven.test.failure.ignore=true
.\mvnw.cmd sonar:sonar
```

- **Fecha de los análisis:** 19/12/2026.
- **Commit inicial:** 3712a6d.
- **Commit posterior a la intervención:** 987d2e0.
- **Rama de trabajo:** quality/sesion9-mantenimiento-calidad-parte2.
- **Proyecto analizado:** Nexova.

El commit inicial es el estado de main antes de la intervención, sin UserServiceTest. En él se usó la opción -Dmaven.test.failure.ignore=true, porque ya fallaba la prueba corregida después en INC-10. En el commit final todas las pruebas se superan.

#### Cambio de Quality Profile y Quality Gate

Entre el diagnóstico de la incidencia y el análisis final se cambiaron en el servidor el Quality Profile (de Sonar way a Software&Solutions) y el Quality Gate (de PlayTime-Code-Gate a Software&Solutions). Estos cambios no los hizo el equipo.

Para que la comparación sea válida, se volvió a analizar el commit inicial el mismo día y con la misma configuración que el commit final. No se compara con los análisis de S8.

#### Comparación

| Indicador | Antes | Después | Interpretación |
|---|---:|---:|---|
| Security Hotspots | 1 | 0 | Se resuelve INC-09 |
| Calificación de revisión de seguridad | E | A | Mejora al no quedar hotspots pendientes |
| Bugs | 0 | 0 | La incidencia java:S5998 del primer cambio no aparece en el análisis final |
| Code Smells | 184 | 207 | 22 en UserServiceTest (INC-11) y 1 en PropertyController.java (INC-10) |
| Incidencias en UserService.java | 6 | 6 | El cambio no añade incidencias al código de producción modificado |
| Cobertura global | 38,5 % | 43,8 % | Mejora por las nuevas pruebas |
| Cobertura de condiciones | 29,8 % | 35,3 % | Mejora por las nuevas pruebas |
| Deuda técnica | 18 h 40 min | 20 h 35 min | Aumenta por las incidencias de las pruebas |
| Pruebas | 20 | 37 | Se añaden las 17 pruebas de UserServiceTest |
| Quality Gate | FAILED | FAILED | Siguen incumplidas las mismas cuatro condiciones |

El detalle completo de la comparación se recoge en el apartado 16 del [Plan de Calidad](../quality/QUALITY_PLAN.md).

**Interpretación del cambio:**

La nueva expresión regular elimina el Security Hotspot sin cambiar los correos válidos aceptados. El límite de 254 caracteres reduce además el tamaño de las entradas que se validan.

El aumento de Code Smells no procede del código de producción modificado, sino de las pruebas nuevas y de la corrección de INC-10.

**¿La mejora de la métrica corresponde realmente a una mejora del código?:** Sí.

**Justificación:**

El hotspot no se ha marcado como seguro en SonarQube. Desaparece porque la expresión ya no tiene partes que se solapen.

La prueba con una entrada maliciosa fallaba con la expresión original y se supera con la nueva, lo que confirma la mejora fuera de SonarQube.

La mejora no se ha conseguido desactivando reglas, suprimiendo incidencias ni eliminando pruebas.

> La comparación se ha hecho sobre el mismo proyecto, el mismo día y con el mismo Quality Profile y Quality Gate.

### 14.10. Actualización de documentación y deuda técnica

#### docs/quality/QUALITY_PLAN.md

- [x] Se ha actualizado la incidencia seleccionada.
- [x] Se ha registrado la decisión adoptada.
- [x] Se ha añadido la evidencia antes/después.
- [x] Se ha registrado el Quality Profile y Quality Gate utilizados.
- [x] Se ha indicado el commit / fecha correspondiente.
- [x] Se han actualizado las acciones de mejora correspondientes.

Documentación relacionada:

- [Plan de Calidad](../quality/QUALITY_PLAN.md), apartado 16.
- [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md), INC-09, INC-10 e INC-11.
- [Plan de pruebas](../testing/TEST_PLAN.md), apartado 10.5.

#### Deuda pendiente

- **Qué queda pendiente después de la intervención:** 207 Code Smells, entre ellos las 22 incidencias de UserServiceTest (INC-11) y la de PropertyController.java. El Quality Gate sigue sin superarse por la cobertura del código nuevo y por el número de incidencias nuevas.
- **Qué se acepta conscientemente:** las incidencias de UserServiceTest, porque no afectan al comportamiento de las pruebas ni del código de producción.
- **Motivo:** se prioriza mantener una intervención acotada y no modificar código fuera del alcance aprobado solo para mejorar las métricas.
- **Prioridad futura:** tratar INC-11 y ampliar las pruebas de reservas, disponibilidad y lista de deseos.

### 14.11. Evidencias

| Evidencia | Captura / enlace |
|---|---|
| Línea base Sonar / evidencia inicial | [Código completo](../evidences/s9/sonar_antes_overall.png), [Security Hotspots](../evidences/s9/sonar_antes_hotspots.png) |
| Quality Profile y reglas relevantes | Apartado 14.9 de esta ficha y apartado 16.2 del [Plan de Calidad](../quality/QUALITY_PLAN.md) |
| Quality Gate y condiciones relevantes | Apartado 16.4 del [Plan de Calidad](../quality/QUALITY_PLAN.md) |
| Problema / issue / deuda seleccionada | INC-09 en el [Registro de incidencias](../quality/QUALITY_ISSUES.md) |
| Diagnóstico humano previo | Apartado 8 del [Registro de incidencias](../quality/QUALITY_ISSUES.md) |
| Prompt y análisis del agente | Apartados 14.4 y 14.5 de esta ficha |
| Comparación humano–agente | Apartado 14.6 de esta ficha |
| Plan final aprobado | Apartado 14.6 de esta ficha |
| Diff / refactorización realizada | [Commit 26eac04](https://github.com/pabloahijon/Nexova/commit/26eac04), [Commit 987d2e0](https://github.com/pabloahijon/Nexova/commit/987d2e0) |
| Pruebas de regresión | [Commit fc7af9c](https://github.com/pabloahijon/Nexova/commit/fc7af9c), [Commit 9799943](https://github.com/pabloahijon/Nexova/commit/9799943) |
| clean verify correcto | [Antes](../evidences/s9/verify_antes_refactorizacion.png), [Después](../evidences/s9/verify_despues_refactorizacion.png) |
| Sonar antes/después | [Antes](../evidences/s9/sonar_antes_overall.png), [Después](../evidences/s9/sonar_despues_overall.png) |
| Resolución de INC-09 | [Security Hotspots después de la intervención](../evidences/s9/sonar_despues_hotspots.png) |
| QUALITY_PLAN.md actualizado | [Plan de Calidad](../quality/QUALITY_PLAN.md) |
| QUALITY_ISSUES.md actualizado | [Registro de incidencias](../quality/QUALITY_ISSUES.md) |
| Pull Request / revisión | [PR #45](https://github.com/pabloahijon/Nexova/pull/45) y [PR #46](https://github.com/pabloahijon/Nexova/pull/46) |

### 14.12. Pull Request, integración y revisión

- **PR parte 1:** [#45](https://github.com/pabloahijon/Nexova/pull/45), integrada en main (5ce1861).
- **PR parte 2:** [#46](https://github.com/pabloahijon/Nexova/pull/46), integrada en main.
- **PR relacionada:** [#44](https://github.com/pabloahijon/Nexova/pull/44), corrección de INC-10, integrada en main.
- **Issue / deuda vinculada:** INC-09, documentada en QUALITY_ISSUES.md.
- **Rama origen:** quality/sesion9-mantenimiento-calidad (parte 1) y quality/sesion9-mantenimiento-calidad-parte2 (parte 2).
- **Rama destino:** main.
- **Revisor/a:** Hugo Fernández Blanco.
- **Estado:** las dos partes integradas en main.

La intervención se dividió en dos Pull Requests porque, tras integrar la PR #44 en main, la rama de trabajo no se podía actualizar desde GitHub. Se integró la parte 1 y la parte 2 continúa en una rama nueva creada desde main.

#### Revisión de la PR

- [x] El problema de calidad está claramente identificado.
- [x] La intervención está justificada.
- [x] El alcance es correcto.
- [x] El diff es comprensible y acotado.
- [x] Las pruebas de regresión son suficientes.
- [x] Build y tests son correctos.
- [x] Existe evidencia Sonar antes/después.
- [x] El Quality Profile y Quality Gate utilizados están identificados y comprendidos.
- [x] Cualquier cambio de Quality Profile / Quality Gate está justificado y no busca únicamente mejorar métricas.
- [x] La documentación afectada está actualizada.
- [x] El uso de IA está declarado.
- [x] Las decisiones humanas relevantes son trazables.

#### Observaciones del revisor

- La PR #44 se integró sin revisión previa de otro integrante. Se deja constancia en INC-10.
- La parte 2 la revisó e integró Hugo Fernández Blanco.

### 14.13. Conclusión y defensa

#### Conclusión

- **Problema de calidad seleccionado:** expresión regular potencialmente lenta en la validación del correo de UserService.register(), correspondiente a INC-09 y a la regla java:S5852.
- **Por qué se priorizó:** era el único Security Hotspot del proyecto, afecta al registro de usuarios y permite una intervención localizada y verificable.
- **Qué diagnosticó inicialmente el equipo:** el solapamiento entre el dominio y el punto de la expresión, y la falta de un límite de longitud.
- **Qué aportó el agente:** Claude identificó la entrada que provoca realmente el problema, detectó un cambio de comportamiento adicional y propuso las pruebas de regresión.
- **En qué coincidieron o discreparon ambos análisis:** coincidieron en la causa general y en el tratamiento. Discreparon en la entrada de riesgo, y el equipo aceptó la corrección del agente.
- **Qué decisión humana fue más importante:** exigir las pruebas antes del cambio y ampliar el plan cuando SonarQube detectó java:S5998, en lugar de aceptar el primer resultado.
- **Qué cambio se realizó:** límite de 254 caracteres y nueva expresión regular sin solapamiento y con grupo posesivo.
- **Cómo se protegió frente a regresiones:** con 17 pruebas nuevas y la ejecución de las 37 pruebas antes y después de cada cambio.
- **Qué cambió en Sonar / calidad:** el hotspot desaparece, la revisión de seguridad pasa de E a A, no hay bugs y la cobertura global sube del 38,5 % al 43,8 %.
- **Qué Quality Profile y Quality Gate se utilizaron y cómo influyeron en el análisis:** Software&Solutions en ambos análisis de S9. Su cambio en el servidor obligó a repetir el análisis inicial para poder comparar.
- **Qué deuda queda pendiente:** las 22 incidencias de UserServiceTest (INC-11), la incidencia de PropertyController.java y las cuatro condiciones incumplidas del Quality Gate.

#### Estado final

- [x] Problema real de calidad seleccionado y justificado.
- [x] Diagnóstico humano realizado antes de usar IA.
- [x] Análisis agéntico documentado.
- [x] Comparación humano–agente realizada.
- [x] Plan aprobado explícitamente.
- [x] Cambio / refactorización revisado.
- [x] Pruebas de regresión ejecutadas.
- [x] Build completo correcto.
- [x] Sonar ejecutado antes y después.
- [x] Quality Profile identificado y reglas relevantes comprendidas.
- [x] Quality Gate identificado e interpretado correctamente.
- [x] Cualquier cambio de Quality Profile / Quality Gate está justificado.
- [x] Resultado interpretado, no solo capturado.
- [x] QUALITY_PLAN.md actualizado.
- [x] Evidencias completadas.
- [x] PR revisable / integrada según corresponda.

#### Resumen breve para defensa

**Problema seleccionado:** expresión regular de validación del correo vulnerable a tiempos de respuesta excesivos.

**Evidencia inicial:** SonarQube detectó un Security Hotspot (java:S5852) en UserService.java y la revisión de seguridad tenía calificación E.

**Diagnóstico humano:** la parte del dominio se solapaba con el punto y no había límite de longitud.

**Qué propuso el agente:** limitar la longitud, reescribir la expresión sin solapamiento y añadir pruebas, incluida una con una entrada maliciosa.

**Qué aceptó / modificó / rechazó el equipo:** se aceptó la propuesta y la corrección sobre la entrada de riesgo. Después se amplió el plan para corregir java:S5998.

**Cambio realizado:** límite de 254 caracteres y nueva expresión `^[^@\s]+@[^@\s.]+(?:\.[^@\s.]+)++$`.

**Regresión ejecutada:** 17 pruebas nuevas. Antes del cambio fallaban las 5 esperadas y después se superan las 37.

**Resultado Sonar antes/después:** Security Hotspots de 1 a 0, revisión de seguridad de E a A, 0 bugs y cobertura global del 38,5 % al 43,8 %. Los Code Smells suben de 184 a 207 por las pruebas nuevas.

**Quality Profile / Quality Gate utilizados:** Software&Solutions en los dos análisis comparados.

**Conclusión:** la intervención elimina un riesgo real en el registro de usuarios sin regresiones. El uso de IA ha estado supervisado y el equipo no aceptó el primer resultado hasta comprobarlo en SonarQube.

---

## 15. Estado de la calidad y deuda técnica pendiente

### 15.1. Resultado de las intervenciones del Hito 3

| Intervención | Incidencia | Resultado |
|---|---|---|
| S8 | INC-01, complejidad cognitiva de PropertyService.search() | Resuelta. Se extrajo validateSearchDates() con 9 pruebas de regresión previas |
| S9 | INC-09, expresión regular del correo (Security Hotspot) | Resuelta. Hotspots de 1 a 0 y revisión de seguridad de E a A, con 17 pruebas de regresión previas |

Tras las dos intervenciones, en la revisión previa a la entrega se corrigieron las incidencias del código nuevo, se añadieron pruebas de los controladores y se corrigió el defecto de usabilidad INC-16. El estado final de SonarQube es el siguiente:

| Indicador | Valor |
|---|---:|
| Quality Gate | PASSED |
| Pruebas automatizadas | 96 |
| Cobertura global | 72,9 % |
| Cobertura del código nuevo | 81,1 % |
| Bugs / Vulnerabilidades / Security Hotspots | 0 / 0 / 0 |
| Calificaciones de seguridad, fiabilidad y mantenibilidad | A |
| Code Smells | 12 |
| Deuda técnica estimada | 1 h 22 min |

El detalle se recoge en el apartado 18 del [Plan de Calidad](../quality/QUALITY_PLAN.md).

### 15.2. Deuda técnica pendiente

| Incidencia | Qué es | Severidad | Motivo para no tratarla |
|---|---|---|---|
| INC-14 | Complejidad de PropertyService.save() (java:S1541 y java:S1067) | Critical | Requiere una refactorización con pruebas previas, como INC-01. No se aborda sin tiempo suficiente para revisarla |
| INC-03 | Literal "error" repetido en AvailabilityController.java | Critical | Mantenibilidad, sin impacto funcional |
| INC-07 | Seis pruebas de PropertyServiceTest que podrían ser una parametrizada | Major | Afecta solo a la organización de las pruebas |
| INC-15 | Ocho incidencias menores (configuración regional, EnumSet, tipo de parámetro y tabuladores) | Minor | Detalles de estilo sin impacto funcional |

Todas están en código anterior al periodo de código nuevo, por lo que no afectan al Quality Gate.

**Decisión:** se acepta esta deuda de forma consciente. Se prioriza entregar una versión estable y verificada frente a introducir cambios de última hora sin tiempo para revisarlos.

**Prioridad futura:** tratar primero INC-14, siguiendo el mismo proceso del Hito 3: diagnóstico humano, análisis del agente, plan aprobado, pruebas previas y comparación en SonarQube.

---

### 15.3. Cierre del Hito 3 en la auditoría final

En la auditoría final (S10) se clonó main en una carpeta vacía y se repitieron `clean verify` y el análisis de SonarQube. Las 96 pruebas, entre ellas las pruebas de regresión de INC-01 e INC-09, se superan, y SonarQube mantiene los resultados de este apartado. El detalle se recoge en el apartado 20 del [Plan de Calidad](../quality/QUALITY_PLAN.md).

| Elemento del cierre | INC-01 (S8) | INC-09 (S9) |
|---|---|---|
| Problema elegido | Complejidad cognitiva de PropertyService.search() | Security Hotspot en la expresión regular del correo |
| Diagnóstico humano | QUALITY_ISSUES, apartado 6 | QUALITY_ISSUES, apartado 8 |
| Análisis del agente y plan aprobado | Apartados 5 a 9 de esta ficha | Apartado 14 de esta ficha |
| Cambio acotado | Extracción de validateSearchDates() | Límite de longitud y nueva expresión regular |
| Regresión | 9 pruebas previas | 17 pruebas previas |
| clean verify | BUILD SUCCESS | BUILD SUCCESS |
| SonarQube después | INC-01 resuelta | Hotspots de 1 a 0 |
| Integración | PR #43 | PR #45 y #46 |

---

### Regla final

> **La IA puede analizar y proponer una intervención de mantenimiento, e incluso implementarla tras aprobación, pero no puede decidir por sí sola qué problema merece ser corregido ni validar su propio resultado.**
>
> **El equipo debe seleccionar, diagnosticar, comparar, aprobar, verificar y justificar la intervención con evidencias de regresión y calidad antes/después.**
