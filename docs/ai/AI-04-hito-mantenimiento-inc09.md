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

Pendiente.

---

## 6. Comparación humano–agente y decisión aprobada

Pendiente.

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
