# TEST_PLAN — Plan de Pruebas del Proyecto

> **Ingeniería del Software II · Laboratorio 2026-2027**  
> Este documento recoge la estrategia global de pruebas del proyecto y se actualiza progresivamente durante las sesiones S6–S8 y el resto del desarrollo.
>
> **Es un único documento para todo el proyecto.** No debe duplicarse por cada issue, historia de usuario o prueba. Los casos y pruebas relevantes se registran de forma resumida en las tablas y solo se documentan con mayor detalle cuando exista una decisión, carencia, defecto o evidencia especialmente significativa.
>
> El objetivo no es maximizar el número de tests ni alcanzar un porcentaje aislado de cobertura, sino comprobar comportamientos relevantes mediante pruebas comprensibles, reproducibles y capaces de detectar defectos.

---

## 1. Identificación

- **Equipo / empresa:** Nexova 
- **Repositorio:**  https://github.com/pabloahijon/Nexova
- **Versión del documento:** 0.1  
- **Responsable de mantener el plan:** Equipo Nexova
- **Sprint / iteración actual:**  Sprint 2/Sesion 6
- **Última actualización:**  11/11/2026

---

## 2. Estrategia general de pruebas

### Objetivo

El objetivo de las pruebas automatizadas de Nexova es comprobar que
las funcionalidades principales del sistema funcionan correctamente
y cumplen los requisitos establecidos.

Se dará prioridad a las reglas de negocio, las validaciones de datos
y la persistencia de información, con el fin de detectar errores
y evitar regresiones durante el desarrollo.

Durante la Sesión 6 se priorizarán las pruebas de publicación
de inmuebles (HU-04), comprobando que los datos válidos se guardan
correctamente y que los datos inválidos son rechazados.
### Prioridades actuales

- Flujos funcionales críticos.
- Reglas de negocio relevantes.
- Validaciones y errores controlados.
- Persistencia y consultas significativas.
- Comportamientos propensos a fallo.
- Funcionalidades modificadas o susceptibles de regresión.

### Tipos de prueba utilizados

| Tipo | Cuándo se utiliza | Ejemplos en el proyecto |
|---|---|---|
| Unitaria | Para comprobar una clase o regla de negocio de forma aislada | Validación del título y la ciudad en PropertyService |
| Integración | Para comprobar la colaboración entre componentes y la base de datos | Guardado y recuperación de inmuebles mediante JPA y H2 |
| Web / controlador | Para comprobar las peticiones HTTP y los formularios | Publicación de inmuebles desde el formulario web |

> El equipo no tiene que utilizar todos los tipos de prueba en todas las funcionalidades. Debe seleccionar el nivel de prueba adecuado al comportamiento que quiere proteger.

---

## 3. Funcionalidades y comportamientos prioritarios

> Registrar aquí los principales flujos o comportamientos que el equipo considera relevantes para probar. No es necesario incluir todas las issues del proyecto.

| ID | Funcionalidad / comportamiento | Issue o requisito relacionado | Motivo de prioridad | Estado de pruebas |
|---|---|---|---|---|
| FP-01 | Publicar un inmueble con datos válidos | HU-04 | Garantizar que los inmuebles se guardan correctamente | Parcial |
| FP-02 | Rechazar inmuebles sin título válido | HU-04 | Evitar almacenar inmuebles con información obligatoria incorrecta | Parcial |
| FP-03 | Rechazar inmuebles sin ciudad válida | HU-04 | Garantizar la integridad de los datos almacenados | Parcial |

---

## 4. Catálogo de casos de prueba

> Los casos se diseñan primero en lenguaje natural. Después, cuando proceda, se automatizan con JUnit.
| ID | Funcionalidad | Criterio protegido | Tipo de caso | Entrada / situación | Resultado esperado | Prioridad |
|---|---|---|---|---|---|---|
| CP-01 | Publicar inmueble | Guardado de datos válidos | Válido | Título y ciudad correctos | El inmueble se guarda correctamente | Alta |
| CP-02 | Publicar inmueble | Título obligatorio | Inválido | Título nulo | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-03 | Publicar inmueble | Título obligatorio | Inválido | Título vacío | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-04 | Publicar inmueble | Título obligatorio | Límite | Título formado solo por espacios | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-05 | Publicar inmueble | Ciudad obligatoria | Inválido | Ciudad nula | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-06 | Publicar inmueble | Ciudad obligatoria | Inválido | Ciudad vacía | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-07 | Publicar inmueble | Ciudad obligatoria | Límite | Ciudad formada solo por espacios | Se lanza IllegalArgumentException y no se guarda | Alta |
### Convención

- **Válido:** comprueba comportamiento esperado con datos correctos.
- **Inválido:** comprueba que una entrada o situación incorrecta se trata de forma controlada.
- **Límite:** comprueba valores frontera o casos especialmente sensibles.
- **Regresión:** protege un comportamiento ante cambios futuros.

---

## 5. Particiones de equivalencia y valores límite

> Utilizar esta sección únicamente en los comportamientos donde estas técnicas aporten valor. No es necesario rellenarla para cada prueba.

### Particiones de equivalencia
| Dato / condición | Partición válida | Partición inválida | Casos asociados |
|---|---|---|---|
| Título del inmueble | Texto no vacío con caracteres distintos de espacios | Valor nulo, cadena vacía o solo espacios | CP-01, CP-02, CP-03, CP-04 |
| Ciudad del inmueble | Texto no vacío con caracteres distintos de espacios | Valor nulo, cadena vacía o solo espacios | CP-01, CP-05, CP-06, CP-07 |

### Valores límite
| Dato / condición | Valores límite relevantes | Comportamiento esperado | Casos asociados |
|---|---|---|---|
| Título del inmueble | null, "", "   ", "A" | Rechazar valores nulos, vacíos o con solo espacios; aceptar un carácter válido | CP-01, CP-02, CP-03, CP-04 |
| Ciudad del inmueble | null, "", "   ", "A" | Rechazar valores nulos, vacíos o con solo espacios; aceptar un carácter válido | CP-01, CP-05, CP-06, CP-07 |

---

## 6. Pruebas automatizadas implementadas

> Relacionar los casos diseñados con las pruebas JUnit existentes. Una prueba puede cubrir uno o varios casos relacionados si está justificado.

| ID caso | Clase / método JUnit | Tipo | Comportamiento protegido | Estado |
|---|---|---|---|---|
| CP-01 | PropertyServiceTest / guardarInmuebleValido | Unitaria | Guardado correcto de un inmueble | Implementadas |
| CP-02 | PropertyServiceTest / rechazarTituloNulo | Unitaria | Rechazo de título nulo | Implementadas |
| CP-03 | PropertyServiceTest / rechazarTituloVacio | Unitaria | Rechazo de título vacío | Implementadas |
| CP-04 | PropertyServiceTest / rechazarTituloConEspacios | Unitaria | Rechazo de título con espacios | Implementadas |
| CP-05 | PropertyServiceTest / rechazarCiudadNula | Unitaria | Rechazo de ciudad nula | Implementadas |
| CP-06 | PropertyServiceTest / rechazarCiudadVacia | Unitaria | Rechazo de ciudad vacía | Implementadas |
| CP-07 | PropertyServiceTest / rechazarCiudadConEspacios | Unitaria | Rechazo de ciudad con espacios | Implementadas |
### Criterios de diseño

Las pruebas implementadas deberían, cuando resulte aplicable:

- seguir una estructura comprensible **Arrange – Act – Assert**;
- tener nombres descriptivos;
- utilizar datos de prueba claros;
- contener aserciones significativas;
- comprobar un objetivo entendible;
- fallar cuando se rompe el comportamiento protegido;
- evitar dependencias innecesarias de detalles internos;
- ser repetibles desde Maven.

---

## 7. Revisión de calidad de las pruebas

> Esta sección sirve para revisar el conjunto de pruebas, no para crear una ficha por cada test.

### Checklist general

- [x] Las pruebas están relacionadas con requisitos, criterios o comportamientos relevantes.
- [x] Existen casos válidos, inválidos y límite cuando corresponda.
- [x] Las aserciones comprueban resultados significativos.
- [x] Las pruebas pueden fallar ante defectos reales relacionados con el comportamiento protegido.
- [x] No existen pruebas vacías o que siempre pasen.
- [x] No se mezclan demasiados objetivos no relacionados en una misma prueba.
- [ ] Se han detectado y corregido pruebas frágiles cuando ha sido necesario.
- [x] El equipo comprende qué protege cada prueba relevante.
- [x] Las pruebas pueden ejecutarse de forma reproducible con Maven.

### Pruebas frágiles, débiles o poco significativas detectadas

| Prueba | Problema detectado | Decisión | Estado |
|---|---|---|---|
|  |  | Modificar / Dividir / Eliminar / Mantener justificada | Pendiente / Resuelto |
|  |  |  |  |

---

## 8. Defecto deliberado — Evidencia S6

> Durante S6 el equipo debe introducir de forma controlada al menos un defecto para comprobar si una prueba es capaz de detectarlo.

- **Prueba seleccionada:** CP-04 — rechazarTituloConEspacios
- **Comportamiento protegido:** Rechazar inmuebles cuyo título contiene únicamente espacios.
- **Defecto introducido:** Sustitución de isBlank() por isEmpty() en la validación del título de PropertyService.save().
- **Resultado esperado:** La prueba debe fallar porque el servicio deja de rechazar títulos formados únicamente por espacios.
- **¿La prueba falló?:** Sí.
- **Corrección realizada:** Restauración de isBlank() en la validación del título.
- **Resultado después de corregir:** Las 7 pruebas unitarias vuelven a superarse correctamente. 

### Evidencia de ejecución

```powershell
.\mvnw.cmd test
.\mvnw.cmd verify
```

-**Resultado antes del defecto: **
- **Resultado con el defecto:**  test
- **Resultado tras la corrección:**  verify

> La finalidad no es romper el proyecto sin motivo, sino demostrar que la prueba puede detectar el defecto que afirma proteger.

---

## 9. Ejecución reproducible del conjunto de pruebas

### Comandos de referencia

```powershell
.\mvnw.cmd test
.\mvnw.cmd verify
```

### Estado actual

- [x] El conjunto de pruebas puede ejecutarse desde Maven.
- [x] El build completo finaliza correctamente.
- [ ] Los fallos existentes están identificados y documentados.
- [ ] No existen pruebas deshabilitadas o eliminadas únicamente para obtener un build verde.

### Última ejecución

- **Fecha:** 11/11/2026
- **Resultado:** BUILD SUCCESS 
- **Incidencias:** Ninguna durante la ejecución.

---

## 10. Verificación y relación con cobertura y calidad

> Esta sección se completa progresivamente durante S7 y S8.
>
> **Importante:** la cobertura y Sonar aportan evidencias complementarias, pero no sustituyen el diseño de buenos casos de prueba. El **Hito 2** se cierra en **S7** con pruebas y verificación automatizada; Sonar pertenece a la dimensión de **Calidad** y prepara información para el mantenimiento posterior.

### 10.1 Verificación — S7 · Maven y Surefire

> Registrar aquí la evidencia mínima de que el conjunto de pruebas puede ejecutarse de forma reproducible fuera del IDE.

- **Fecha de verificación:**  18/11/2026
- **Rama / commit verificado:**  docs/documentacion-test
- **Comandos ejecutados:** 

```powershell
.\mvnw.cmd test
.\mvnw.cmd verify
```

- ![Resultado de `test`:](docs/evidences/s7/Resultado_defecto_test.png)
- ![Resultado de `verify`:](docs/evidences/s7/Resultado_defecto_verify.png)  
- **Número de tests ejecutados:**  11
- **Fallos o errores relevantes:**  0
- **Informe Surefire revisado:** `target/surefire-reports/`  
- **Evidencia / enlace:**  https://github.com/pabloahijon/Nexova/commit/75f58e4e60151f5018f24f0041c0eeb9a873e057

### 10.2 Cobertura — S7 · JaCoCo

- **Informe generado:** `target/site/jacoco/index.html`  
- **Cobertura observada de forma global:** instrucciones 76 % (40 de 168 sin cubrir), ramas 100 % (0 de 8 sin cubrir). 5 clases analizadas, 11 tests ejecutados.
- **Clase / paquete / comportamiento revisado:** paquete `service`, clase `PropertyService`, método `save(...)`: validación de título y ciudad obligatorios, que es la regla protegida por el defecto deliberado.
- **Zonas importantes con cobertura insuficiente:**
  - Paquete `Web`: 69 % de instrucciones, 3 métodos sin ejecutar. Contiene los controladores y no tiene tests directos.
  - Clase `RentalplatformApplication` (paquete raíz): 37 %, por el método `main`, que arranca la aplicación.

- **Ramas o casos relevantes no ejercitados:**
  - No hay ramas sin recorrer: JaCoCo muestra 0 de 8 ramas sin cubrir, es decir, todas las condiciones de `PropertyService` se ejecutan por sus dos caminos.
  - Los métodos sin ejecutar del paquete `Web` (3) pueden ocultar casos no probados; se revisan en la justificación.

- **Justificación de zonas no cubiertas cuando proceda:**
  - `RentalplatformApplication.main`: es código de arranque de Spring Boot, sin lógica propia. No aporta valor probarlo con un test unitario.
  - Paquete `Web`: la lógica de negocio está en `service`, que sí está cubierta. Se valorará añadir tests de los controladores si hay requisitos asociados.

> No se exige perseguir un porcentaje concreto por sí mismo. La cobertura debe interpretarse en relación con comportamientos, requisitos, casos de prueba y riesgos reales.

### 10.3 Interpretación y decisión — S7

> La cobertura debe provocar una decisión técnica explícita, aunque la decisión sea no añadir ninguna prueba.

- **Carencia o riesgo detectado:** El informe JaCoCo muestra una cobertura global de instrucciones del 76 % y de ramas del 100 %. Las zonas menos ejercitadas son el paquete `Web` (69 %, 3 métodos sin ejecutar, sin tests directos) y `RentalplatformApplication` (37 %, por el método `main`). La clase `PropertyService` alcanza un 87,5 % de instrucciones y un 100 % de ramas. El riesgo principal no es la falta de cobertura de la lógica de validación, sino que una cobertura alta no garantiza que las pruebas detecten defectos reales, y que los controladores web puedan tener errores de enlace (rutas, parámetros, respuesta) no detectados por los tests de servicio.
- **Caso(s) del plan afectados:** CP-01 a CP-07 (validación de título y ciudad en `PropertyService.save(...)`, FP-01 a FP-03, HU-04). En especial CP-04, trabajado en el Hito 2 (AI-02). No hay casos del plan asociados a los controladores `Web` ni a `main`.
- **Decisión:** Mantener sin cambios y Justificar no cobertura.
- **Cambio realizado:** Ninguno en código de producción ni en tests. Se han interpretado los resultados de JaCoCo y se ha documentado la decisión. Los controladores `Web` se registran como pendiente para futuras iteraciones (apartado 11).
- **Motivo:**
  - Las ramas de `PropertyService` están cubiertas al 100 % y los casos CP-01 a CP-07 protegen los criterios de aceptación de la HU-04 (válidos, inválidos y límite).
  - `RentalplatformApplication.main` solo arranca Spring Boot y no contiene lógica propia; un test unitario no aportaría valor.
  - El paquete `Web` no tiene requisitos ni casos de prueba definidos en el plan; añadir tests solo para subir el porcentaje no protegería ningún comportamiento relevante. Se valorará cuando se amplíen las funcionalidades.
  - Se prioriza la capacidad real de detección de defectos y la calidad de las aserciones sobre el incremento artificial de la cobertura.
- **Resultado tras repetir `test` / `verify`:** Sin cambios respecto a 10.1 y 10.2: 11 tests ejecutados, 0 fallos, 0 errores, BUILD SUCCESS y cobertura idéntica, al no haberse modificado código ni pruebas. *(Si repites los comandos hoy, indica la fecha de esta nueva ejecución.)*
- **Relación con AI-02, si procede:**
  La decisión de mantener las pruebas sin cambios y justificar las zonas no cubiertas queda documentada también en la ficha AI-02 del Hito 2. En ella se analizan los resultados de JaCoCo, la capacidad de detección de defectos de las pruebas y las decisiones técnicas adoptadas durante S7.
- **Evidencia / enlace:** `target/site/jacoco/index.html`, [informe JaCoCo](docs/evidences/s7/jacoco_index.png), [AI-02](docs/testing/AI-02-hito-pruebas-verificacion.md) 
### 10.4 Sonar — S8 · Contexto para nuevas necesidades de prueba

- Problemas o incidencias que sugieren añadir o revisar pruebas:
  - 
  - 

- Pruebas añadidas o modificadas como consecuencia del análisis de calidad:
  - 
  - 

> **La cobertura no se interpreta como un objetivo aislado.** Debe relacionarse con requisitos, casos de prueba, defectos que se pretende detectar y zonas relevantes del código.

---

## 11. Pendientes y evolución del plan

| Pendiente / mejora | Motivo | Prioridad | Responsable | Estado |
|---|---|---|---|---|
| Implementar pruebas unitarias de PropertyService | Verificar las validaciones de HU-04 mediante los casos CP-01 a CP-07 | Alta | Equipo Nexova | Realizado |
| Ejecutar pruebas con Maven | Comprobar que las pruebas funcionan correctamente y de forma reproducible | Alta | Equipo Nexova | Realizado |
| Realizar demostración verde-rojo-verde | Demostrar que una prueba detecta un defecto real | Alta | Equipo Nexova | Realizado |
| Revisar calidad de las pruebas JUnit | Detectar pruebas débiles o frágiles | Alta | Equipo Nexova | En revisión |
| Analizar cobertura con JaCoCo en S7 | Identificar comportamientos relevantes sin probar y justificar las zonas no cubiertas | Media | Equipo Nexova | Realizado |
| Analizar calidad con Sonar en S8 | Detectar problemas de calidad y nuevas necesidades de pruebas | Media | Equipo Nexova | Pendiente |

El plan debe actualizarse cuando:

- se incorporen nuevas funcionalidades relevantes;
- cambien criterios o reglas de negocio;
- se detecten defectos significativos;
- se añadan o eliminen pruebas importantes;
- se detecten pruebas frágiles;
- JaCoCo muestre zonas relevantes no ejercitadas;
- la verificación S7 produzca una decisión sobre añadir, mejorar o justificar pruebas;
- Sonar revele nuevas necesidades de verificación;
- cambie la estrategia de pruebas del equipo.

---

## 12. Resumen del estado de pruebas

- **Principales comportamientos protegidos:** Publicación de inmuebles con datos válidos y validación de los campos obligatorios (título y ciudad).
- **Pruebas automatizadas relevantes:** 11 pruebas ejecutadas relacionadas con HU-04, incluyendo los casos CP-01 a CP-07 de PropertyService.
- **Carencias actuales:** No existen tests directos de los controladores del paquete Web. Se mantiene pendiente valorar su incorporación cuando se definan requisitos y casos de prueba asociados.
- **Próxima prioridad de pruebas:** Revisar la necesidad de incorporar pruebas de los controladores Web y continuar con el análisis de calidad mediante Sonar en S8.
- **Estado general:** En progreso.
