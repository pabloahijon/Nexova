# AI-04 — Hito 3 · Mantenimiento de la calidad con IA agéntica (S9)

> **Ingeniería del Software II · Laboratorio 2026-2027**
>
> Esta ficha documenta la intervención de mantenimiento del **Hito 3 de IA agéntica** realizada durante **S9 (mantenimiento, evolución y refactorización)**.
>
> Continúa el trabajo iniciado en S8 y documentado en [AI-03](AI-03-hito-mantenimiento-calidad.md), seleccionando un nuevo objetivo de mantenimiento a partir del [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).
>
> El objetivo no es “poner Sonar en verde”, sino demostrar que el equipo **selecciona un problema real, realiza un diagnóstico humano previo, contrasta después la propuesta del agente, aprueba conscientemente una intervención, la verifica mediante regresión y compara evidencias antes/después**.

---

## 1. Identificación

- **Equipo / empresa:** Nexova (Grupo 05).
- **Integrantes:** Pablo Ahijón Hormigos, Irene Caraballo Jerez, Anaís Chiquito Patiño, Hugo Fernández Blanco y Ronald Denis Pilataxi Lema.
- **Repositorio:** https://github.com/pabloahijon/Nexova
- **Rama de trabajo:** quality/sesion9-mantenimiento-calidad.
- **Commit / versión de partida:** 3712a6d, 0.0.1-SNAPSHOT.
- **Problema de calidad / deuda / issue seleccionada:** INC-09, expresión regular potencialmente lenta en UserService.register().
- **Regla Sonar, métrica o referencia asociada:** java:S5852 (Security Hotspot, categoría Denial of Service).
- **Quality Profile activo:** Sonar way (Java).
- **Quality Gate aplicado:** PlayTime-Code-Gate.
- **Responsable principal de la intervención:** Irene Caraballo Jerez.
- **Participantes y contribución de cada uno:** Irene Caraballo Jerez (selección, diagnóstico y pruebas de regresión) y Pablo Ahijón Hormigos (análisis con el agente, refactorización y verificación).

---

## 2. Punto de partida y selección del objetivo

### Evidencia de partida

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

### Motivo de selección

El registro de usuarios es un flujo funcional relevante. La expresión regular utilizada para validar el correo electrónico puede provocar un consumo excesivo de CPU ante entradas largas y maliciosas, y el servidor no limita la longitud del correo. Es la única incidencia pendiente de prioridad alta y su causa está localizada en un único punto del código.

### Comprensión de Quality Profile y Quality Gate

El Quality Profile Sonar way determina que la regla java:S5852 se aplique al código Java. Al tratarse de un Security Hotspot, SonarQube no lo considera una vulnerabilidad confirmada, sino un punto que requiere revisión humana. Mientras no se revise, la calificación de revisión de seguridad permanece en E.

El Quality Gate PlayTime-Code-Gate no incluye una condición específica sobre hotspots, por lo que esta intervención no busca cambiar su estado. No se modificarán el Quality Profile ni el Quality Gate durante la intervención.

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

> Esta sección se completó **antes de solicitar el análisis del agente**.

El diagnóstico humano completo se recoge en el apartado 8 del [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).

### Comprensión del problema

En la expresión regular `^[^@\s]+@[^@\s]+\.[^@\s]+$`, el bloque del dominio `[^@\s]+` también acepta puntos y se solapa con el `\.` siguiente. Ante un correo largo sin punto en el dominio se produce backtracking y el tiempo de validación crece de forma cuadrática. Además, el servidor no limita la longitud del correo.

### Alternativas consideradas por el equipo

1. Limitar la longitud del correo a 254 caracteres.
2. Reescribir la expresión regular sin solapamiento.
3. Sustituir la expresión regular por una validación manual (descartada).
4. Marcar el hotspot como seguro (descartada).

### Propuesta humana inicial

1. Comprobar la longitud máxima del correo antes de aplicar la expresión regular.
2. Reescribir la expresión regular sin solapamiento.
3. Mantener el resto de validaciones y mensajes de error.
4. Verificar mediante pruebas de regresión, `clean verify` y un nuevo análisis de SonarQube.

**Alternativa preferida inicialmente:** combinación de las alternativas 1 y 2.

---

## 4. Contexto proporcionado al agente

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

### Prompt principal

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

---

## 5. Análisis y propuesta del agente

### Interpretación del problema

La regla java:S5852 señala expresiones regulares cuyo tiempo de ejecución puede crecer de forma superlineal con la longitud de la entrada debido al backtracking.

En `^[^@\s]+@[^@\s]+\.[^@\s]+$`, la parte del dominio está formada por `[^@\s]+`, un punto literal y otro `[^@\s]+`. Como el primer bloque también acepta puntos, una misma entrada puede repartirse de muchas formas entre los tres elementos.

El agente matiza el caso de riesgo descrito en el diagnóstico humano:

- Un correo largo **sin ningún punto** en el dominio se rechaza en tiempo lineal, ya que el motor solo busca un punto que no existe.
- El caso problemático es un dominio con **muchos puntos consecutivos seguido de un carácter que impide la coincidencia final**, por ejemplo `"a@" + "." * n + "@"`. Para cada posible reparto de los puntos entre el primer bloque y el punto literal, el segundo bloque vuelve a recorrer el resto de la cadena antes de fallar, por lo que el tiempo crece de forma **cuadrática**.

### ¿Es un riesgo real en Nexova?

Sí. El método register() aplica la expresión regular sin comprobar antes la longitud del correo, y la restricción `type="email"` del formulario solo actúa en el navegador. Con el tamaño máximo de petición por defecto de Tomcat (2 MB) es posible enviar un correo de cerca de dos millones de caracteres, lo que podría mantener ocupado un hilo del servidor durante un tiempo muy elevado.

### Alternativas propuestas

| Alternativa | Valoración del agente |
|---|---|
| 1. Limitar la longitud del correo a 254 caracteres antes de la expresión regular | Mitiga el riesgo: con 254 caracteres el peor caso es de unas 64.000 operaciones, un coste despreciable. No elimina la causa |
| 2. Reescribir la expresión regular como `^[^@\s]+@[^@\s.]+(\.[^@\s.]+)+$` | Elimina la causa: las etiquetas del dominio no admiten puntos y solo pueden separarse por un punto literal, por lo que no existe ambigüedad ni backtracking excesivo |
| 3. Utilizar la anotación `@Email` de Jakarta Bean Validation | Descartada: añade una dependencia, desplaza la validación fuera del servicio y cambia el conjunto de correos aceptados |
| 4. Marcar el Security Hotspot como seguro sin cambios | Descartada: el riesgo es explotable |

### Cambios de comportamiento detectados

La nueva expresión regular dejaría de aceptar correos que actualmente se aceptan:

- `a@.b.c` (dominio que empieza por punto).
- `a@b..c` (puntos consecutivos).
- `a@b.c.` (dominio que termina en punto), caso no identificado en el diagnóstico humano.

Ninguno de ellos es una dirección válida, por lo que el cambio se considera aceptable.

### Riesgos y pruebas de regresión recomendadas

- Correos válidos que deben seguir aceptándose: `ana@uclm.es`, `a.b@sub.dominio.com`, correos con mayúsculas o espacios al inicio y al final (se normalizan).
- Correos inválidos que deben seguir rechazándose: sin `@`, sin dominio, sin punto en el dominio, con espacios intermedios y con más de una `@`.
- Correo de 255 caracteres: debe rechazarse con el mensaje de formato no válido.
- Prueba de tiempo con `"a@" + "." * 50000 + "@"`: debe resolverse en menos de un segundo. **Con el código actual esta prueba fallará**, lo que sirve como evidencia del problema antes de la refactorización.
- Comprobar que los mensajes de error no cambian.

### Recomendación del agente

Aplicar la combinación de las alternativas 1 y 2, coincidiendo con la propuesta humana:

1. Añadir una constante `MAX_EMAIL_LENGTH = 254` y comprobar la longitud antes de aplicar la expresión regular, reutilizando el mensaje actual de formato no válido.
2. Sustituir EMAIL_PATTERN por la expresión regular sin solapamiento.

Tras el nuevo análisis, si SonarQube mantiene el Security Hotspot, el equipo deberá revisarlo manualmente y marcarlo como revisado, justificando la decisión.

El agente no ha modificado ningún archivo y queda a la espera de la aprobación humana.

---

## 6. Comparación humano–agente y decisión aprobada

### Comparación de los análisis

| Resultado | Detalle |
|---|---|
| **Coincide** | Misma regla, archivo y método afectados. Misma valoración de las alternativas 3 y 4. Misma recomendación: limitar la longitud a 254 caracteres y reescribir la expresión regular sin solapamiento. Mismas pruebas básicas de correos válidos e inválidos |
| **Aporta** | Identifica correctamente la entrada que provoca el backtracking cuadrático (dominio con muchos puntos consecutivos seguido de un carácter que impide la coincidencia). Cuantifica el riesgo con el tamaño máximo de petición de Tomcat. Detecta un cambio de comportamiento adicional (`a@b.c.`). Advierte de que el hotspot puede requerir una revisión manual en SonarQube |
| **Contradice** | El diagnóstico humano situaba el riesgo en un correo largo sin ningún punto en el dominio. El agente demuestra que ese caso se resuelve en tiempo lineal |
| **Rechazado** | No se ha rechazado ninguna parte de la propuesta: el agente no inventa datos, no oculta la incidencia, no cambia requisitos ni propone modificar código ajeno |

### Revisión humana de la propuesta

El equipo ha revisado la discrepancia sobre el caso de riesgo y acepta la corrección del agente, ya que el punto literal solo puede colocarse de muchas formas distintas cuando el dominio contiene puntos. La propuesta de tratamiento no cambia, pero la prueba de rendimiento se diseñará con la entrada indicada por el agente.

Se acepta que la nueva expresión regular rechace `a@.b.c`, `a@b..c` y `a@b.c.`, por no tratarse de direcciones válidas.

### Plan final aprobado

**Alcance**

- Archivo de producción: UserService.java.
- Elementos afectados: constante EMAIL_PATTERN, nueva constante MAX_EMAIL_LENGTH y la comprobación del correo en register().
- Archivo de pruebas nuevo: UserServiceTest.java.

**Cambio**

- Tipo de mantenimiento: preventivo.
- Añadir `MAX_EMAIL_LENGTH = 254` y rechazar los correos que la superen antes de aplicar la expresión regular, con el mensaje actual de formato no válido.
- Sustituir EMAIL_PATTERN por `^[^@\s]+@[^@\s.]+(\.[^@\s.]+)+$`.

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

### Límites de la intervención

- No se modifican el resto de validaciones de register(), los mensajes de error, el formulario de registro ni la entidad User.
- No se modifican el Quality Profile ni el Quality Gate.
- No se tratan otras incidencias del registro.
- El agente implementará únicamente el cambio aprobado. Cualquier cambio adicional requerirá una nueva aprobación humana.

---

## 7. Implementación o refactorización supervisada

Pendiente.

---

## 8. Pruebas de regresión y verificación

Pendiente.

---

## 9. Nuevo análisis de calidad y comparación antes/después

Pendiente.

---

## 10. Actualización de documentación y deuda técnica

Pendiente.
