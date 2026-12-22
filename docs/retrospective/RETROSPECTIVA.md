# Retrospectiva del proyecto — Nexova

- **Equipo:** Nexova (Grupo 05).
- **Fecha:** 22/12/2026.
- **Versión revisada:** main tras la auditoría final.

El objetivo de esta retrospectiva es entender qué pasó durante el proyecto, no quedar bien. Se organiza en lo que mantendríamos, lo que mejoraríamos y lo que evitaríamos, y después responde a las preguntas sobre producto, proceso, IA y equipo.

---

## 1. Mantener, mejorar y evitar

| Mantener | Mejorar | Evitar |
|---|---|---|
| Trabajar cada cambio en una rama con su Pull Request y que la acepte otra persona | Documentar a la vez que se programa, no al final | Dejar la documentación de varias sesiones para el último momento |
| Escribir pruebas de regresión antes de refactorizar (INC-01 e INC-09) | Revisar el diseño de las páginas con usuarios de cada rol desde el principio | Aceptar una propuesta de la IA sin ejecutar antes las pruebas |
| Pedir a la IA un análisis y comparar alternativas antes de aprobar un cambio | Pasar SonarQube con más frecuencia y no solo en las sesiones de calidad | Pull Requests grandes que mezclan varios objetivos |
| Registrar cada incidencia con su decisión, aunque sea aceptarla como deuda | Fijar desde el inicio las convenciones de ramas, commits y paquetes | Capturas sin contexto o con datos sensibles, como tokens |

---

## 2. Producto

**¿Qué quedó sólido?**
Las reservas, los pagos y las cancelaciones. Es la parte con más reglas de negocio (estados de la reserva, reserva inmediata, precio por noches, reembolso según la política de cancelación) y la que tiene más pruebas: ReservationServiceTest, CancellationPolicyTest y ReservationControllerTest.

**¿Qué quedó débil?**
El diseño de algunas páginas. El caso más claro fue la página de alojamientos, que mezclaba el formulario de publicar con el buscador (INC-16). Se detectó al usar la aplicación antes de la entrega, no durante el desarrollo de la historia de usuario.

**¿Qué deuda aceptamos?**
12 Code Smells en código anterior al periodo de código nuevo (INC-03, INC-07, INC-14 e INC-15), registrados en la issue #57. También aceptamos usar H2 en memoria y un pago simulado, porque así lo define el alcance del laboratorio.

---

## 3. Proceso

**¿Dónde perdimos tiempo?**
Sobre todo en documentar al final. Varias fichas, tablas de métricas y evidencias se completaron en la revisión previa a la entrega, cuando ya había que reconstruir qué se había hecho, en qué commit y con qué resultado.

**¿Qué decisión fue crítica?**
Exigir pruebas de regresión antes de tocar el código en el Hito 3. Gracias a eso las refactorizaciones de INC-01 e INC-09 no introdujeron regresiones. La misma red de pruebas detectó después el defecto INC-10 y el fallo de la primera versión de INC-16.

**¿Qué mejoraríamos?**
Documentar cada cambio en el mismo momento en que se integra, con su commit, su verificación y su captura. Así la documentación final sería un repaso y no una reconstrucción.

---

## 4. IA

**¿Dónde aportó?**
En el análisis de las incidencias de SonarQube y sus alternativas, en la propuesta de pruebas unitarias y de controladores, en la redacción de la documentación y en detectar qué partes del código tenían menos cobertura.

**¿Dónde falló?**
- En el Hito 2, la prueba propuesta comprobaba la excepción pero no que el inmueble inválido no se guardara. El equipo añadió esa comprobación.
- En la corrección de INC-16, la primera propuesta rompía una prueba existente. Se detectó al ejecutar `clean verify` y se corrigió antes de la entrega.

**¿Qué no aceptamos?**
- Guardar H2 en un archivo (Hito 1), porque no lo pedía el alcance.
- Implementar funcionalidades fuera de la issue, como el propietario o el inicio de sesión en el Hito 1.
- Cambiar el Quality Profile o excluir clases del análisis para mejorar las métricas.
- Refactorizar INC-14 sin tiempo para revisarlo.

---

## 5. Equipo

**¿Cómo nos organizamos?**
Con un Product Backlog de historias de usuario, cinco sprints en Milestones y un tablero en GitHub Projects. Cada funcionalidad se desarrolló en su rama y se integró mediante Pull Request.

**¿Qué asumió cada uno?**

| Integrante | Principales aportaciones |
|---|---|
| Pablo Ahijón Hormigos | Portavoz, creación del repositorio, Hito 1 (publicación y persistencia de inmuebles), primeras pruebas de S6, corrección de INC-10 y refactorización de INC-09 en S9 |
| Irene Caraballo Jerez | Organización de la documentación, diagnóstico y pruebas de regresión de INC-09 en S9, pruebas de cancelación y favoritos e incidencias Critical del código nuevo |
| Anaís Chiquito Patiño | Usuarios, inicio de sesión y roles, disponibilidad, búsquedas, reservas, pagos y favoritos, correcciones de Sonar, pruebas de los controladores y corrección de INC-16 |
| Hugo Fernández Blanco | AGENTS.md, pruebas CP-03 a CP-07 y ficha del Hito 2, configuración de SonarQube, intervención sobre INC-01 en S8 y documentación final |
| Ronald Denis Pilataxi Lema | Consulta de inmuebles, plan de pruebas y JaCoCo en S7, exclusión de `target/`, pruebas de reservas para mejorar la cobertura y corrección del paquete `web` |

**¿Qué aprendimos?**
- Una prueba que pasa no basta: hay que comprobar que falla cuando el código está mal.
- La calidad se mide con criterios acordados (Quality Gate) y las decisiones se justifican, también cuando se decide no corregir algo.
- La IA acelera el trabajo, pero sus propuestas hay que verificarlas como las de cualquier compañero.
- Un repositorio defendible es el que otra persona puede clonar, ejecutar y entender sin que se lo expliquemos.
