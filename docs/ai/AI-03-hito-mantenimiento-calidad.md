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
- **Rama de trabajo:**  quality/sesion8-gestion-calidad.
- **Commit / versión de partida:**  812203f, 0.0.1-SNAPSHOT.
- **Problema de calidad / deuda / issue seleccionada:**  INC-01, complejidad cognitiva de PropertyService.search().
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

La propuesta acreditada es extraer las validaciones de fechas, con pruebas previas. Las demás alternativas concretas del agente quedan pendientes de contrastar con las capturas originales antes de registrarlas como tales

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
| Quality Profile | Pendiente de confirmar | Pendiente de confirmar | No se han realizado modificaciones intencionadas. |
| Quality Gate | FAILED | FAILED | Mejora parcial sin superar todavía el Quality Gate. |
| Condiciones incumplidas del Quality Gate | 4 | 3 | Se supera la condición de cobertura del código nuevo. |
| Code Smells | 14 | 13 | Se elimina una incidencia de mantenibilidad. |
| Incidencias en código nuevo | 2 | 1 | Reducción de una incidencia. |
| Ratio de deuda técnica global | 0,5 % | 0,4 % | Mejora de la mantenibilidad. |
| Security Hotspots | 1 | 1 | Pendiente de revisión. |
| Problemas de fiabilidad | 0 | 0 | No aparecen nuevos problemas. |
| Problemas de seguridad | 0 | 0 | No aparecen nuevas incidencias de seguridad. |

### Consistencia de la comparación

- **¿Se ha utilizado el mismo Quality Profile antes y después?:** si
- **¿Se ha utilizado el mismo Quality Gate antes y después?:** Sí, PlayTime-Code-Gate.
- **Si alguno ha cambiado, justificar el motivo y explicar cómo afecta a la comparación:** No se han realizado modificaciones intencionadas en el Quality Profile ni en el Quality Gate para mejorar artificialmente los resultados.

Ambos análisis se han realizado sobre el mismo proyecto de SonarQube y con el mismo criterio de código nuevo.

La línea base corresponde al commit 812203f, mientras que el análisis posterior corresponde al commit e3156b1 de la rama quality/sesion8-gestion-calidad.

SonarQube muestra los resultados bajo main, aunque el segundo análisis se ha realizado desde la rama de trabajo, todavía pendiente de integración.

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
- [ ] Se ha registrado el Quality Profile y Quality Gate utilizados cuando sean relevantes.
- [x] Se ha indicado el commit / fecha correspondiente.
- [x] Se han actualizado las acciones de mejora correspondientes.

Documentación relacionada:

- [Plan de Calidad](../quality/QUALITY_PLAN.md).
- [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).

### Deuda pendiente

- **Qué queda pendiente después del Hito 3:** Tras la intervención realizada durante S8, permanecen 13 Code Smells, un Security Hotspot pendiente de revisión y tres condiciones incumplidas del Quality Gate. El estado definitivo del Hito 3 se actualizará durante S9 y S10.
- **Qué se acepta conscientemente:** Se mantiene temporalmente la deuda técnica restante, sin realizar correcciones adicionales fuera del alcance aprobado. Su aceptación definitiva o aplazamiento deberá justificarse.
- **Motivo:** Se prioriza una intervención acotada, comprensible y verificable frente a una modificación generalizada del código destinada únicamente a mejorar las métricas.
- **Prioridad futura:** Revisar el Security Hotspot, mejorar la cobertura global de condiciones, analizar las incidencias de mantenibilidad pendientes y seleccionar un candidato adecuado para las próximas actividades de mantenimiento.

---

## 11. Evidencias

| Evidencia | Captura / enlace |
|---|---|
| Línea base Sonar / evidencia inicial | [Código nuevo](../evidences/s8/baseline_new_code.png), [Código completo](../evidences/s8/baseline_overall_code.png), [Mantenibilidad](../evidences/s8/baseline_maintainability.png) |
| Quality Profile y reglas relevantes | Pendiente de confirmar el perfil. [Regla java:S3776](../evidences/s8/incidencia_complejidad_cognitiva.png) |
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
| Pull Request / revisión | Pendiente de creación y revisión. |

---

## 12. Pull Request, integración y revisión

- **PR:** Pendiente de creación.
- **Issue / deuda vinculada:** INC-01 — Complejidad cognitiva en PropertyService.java, documentada en QUALITY_ISSUES.md.
- **Rama origen:** quality/sesion8-gestion-calidad.
- **Rama destino:** main.
- **Revisor/a:** Pendiente de asignación.
- **Estado:** Pendiente de apertura.

### Revisión de la PR

- [ ] El problema de calidad está claramente identificado.
- [ ] La intervención está justificada.
- [ ] El alcance es correcto.
- [ ] El diff es comprensible y acotado.
- [ ] Las pruebas de regresión son suficientes.
- [ ] Build y tests son correctos.
- [ ] Existe evidencia Sonar antes/después.
- [ ] El Quality Profile y Quality Gate utilizados están identificados y comprendidos.
- [ ] Cualquier cambio de Quality Profile / Quality Gate está justificado y no busca únicamente mejorar métricas.
- [ ] La documentación afectada está actualizada.
- [ ] El uso de IA está declarado.
- [ ] Las decisiones humanas relevantes son trazables.

### Observaciones del revisor

- Pendiente de revisión por otro integrante del equipo.
- La integración en main se realizará tras la revisión y aprobación de la Pull Request.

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
- **Qué deuda queda pendiente:** 13 Code Smells, un Security Hotspot pendiente de revisión y tres condiciones incumplidas del Quality Gate.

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
- [ ] PR revisable / integrada según corresponda.

### Resumen breve para defensa

**Problema seleccionado:** Complejidad cognitiva excesiva del método search() de PropertyService.java.

**Evidencia inicial:** SonarQube detectó una complejidad cognitiva de 16 puntos frente al límite establecido de 15.

**Diagnóstico humano:** El método concentra demasiadas responsabilidades al combinar las validaciones de fechas y los filtros de búsqueda.

**Qué propuso el agente:** Extraer las validaciones de fechas a un método privado y ampliar las pruebas de regresión.

**Qué aceptó / modificó / rechazó el equipo:** Se aceptó la propuesta principal del agente, limitando el alcance de la intervención y exigiendo pruebas antes y después de la refactorización.

**Cambio realizado:** Creación del método privado validateSearchDates() y extracción de las tres validaciones de fechas existentes.

**Regresión ejecutada:** Incorporación de nueve pruebas nuevas y ejecución de las 20 pruebas automatizadas sin fallos ni errores antes y después de la refactorización.

**Resultado Sonar antes/después:** INC-01 resuelta, reducción de 14 a 13 Code Smells, disminución de seis minutos de deuda técnica y aumento de la cobertura global del 40,9 % al 51,9 %. Las condiciones incumplidas del Quality Gate se redujeron de cuatro a tres.

**Quality Profile / Quality Gate utilizados:** Quality Profile de Java pendiente de confirmar y Quality Gate PlayTime-Code-Gate.

**Conclusión:** La intervención ha permitido mejorar la mantenibilidad del código sin detectar regresiones en las pruebas ejecutadas. El uso de IA ha estado supervisado mediante diagnóstico humano previo, aprobación de la propuesta, revisión del código y verificación de los resultados.

La intervención realizada durante S8 queda documentada como avance para el Hito 3, cuyo desarrollo y cierre definitivo se completarán conforme a la planificación de S9 y S10.

---

### Regla final

> **La IA puede analizar y proponer una intervención de mantenimiento, e incluso implementarla tras aprobación, pero no puede decidir por sí sola qué problema merece ser corregido ni validar su propio resultado.**
>
> **El equipo debe seleccionar, diagnosticar, comparar, aprobar, verificar y justificar la intervención con evidencias de regresión y calidad antes/después.**