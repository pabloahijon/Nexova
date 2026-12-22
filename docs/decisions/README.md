# Decisiones técnicas de Nexova

Este documento reúne las decisiones técnicas más importantes del proyecto. Cada decisión indica el motivo, la alternativa que se descartó y el documento donde se tomó o se registró con más detalle.

## Arquitectura y persistencia

| ID | Decisión | Motivo | Alternativa descartada | Dónde |
|---|---|---|---|---|
| DT-01 | Arquitectura por capas: Controller, Service, Repository y entidades | Separar responsabilidades y mantener las reglas de negocio fuera de los controladores. Facilita probar los servicios con Mockito | Poner la lógica en los controladores | S4, [AGENTS.md](../../AGENTS.md), [modelo](../diagrams/README.md) |
| DT-02 | Persistencia con Spring Data JPA y H2 en memoria, con `ddl-auto=update` | Es la configuración de laboratorio de la Sesión 4. Las tablas se crean a partir de las entidades y los datos se comprueban con la consola H2 | Guardar H2 en un archivo, que propuso el agente en el Hito 1 | [AI-01](../ai/AI-01-hito-funcional.md) |
| DT-03 | Interfaz web con Thymeleaf | La aplicación se sirve completa desde Spring Boot, sin un frontend aparte | No se valoró otra | [AI-01](../ai/AI-01-hito-funcional.md) |
| DT-04 | El propietario no entra en la HU-04. Se añade después como relación `@ManyToOne` opcional entre `Property` y `User` | Los criterios de la HU-04 no pedían guardar el propietario. Se incorporó en el Sprint 3, con los usuarios y los roles | Crear `Owner` y la autenticación dentro del Hito 1 | [AI-01](../ai/AI-01-hito-funcional.md), [modelo](../diagrams/README.md) |
| DT-05 | Relaciones navegadas solo desde el lado "muchos" | Evita colecciones en las entidades y problemas de carga. Las consultas se hacen desde los repositorios | Relaciones bidireccionales con `@OneToMany` | [modelo](../diagrams/README.md) |

## Funcionalidad y seguridad

| ID | Decisión | Motivo | Alternativa descartada | Dónde |
|---|---|---|---|---|
| DT-06 | Spring Security con dos roles, `TENANT` y `OWNER`, y contraseñas cifradas con BCrypt | Publicar inmuebles y gestionar solicitudes solo puede hacerlo un propietario | Guardar las contraseñas en claro o no distinguir roles | [Base técnica](../technical/README.md), apartado Seguridad |
| DT-07 | Pago simulado: solo se guarda el método de pago | No se guardan datos de tarjeta en una aplicación de laboratorio | Integrar una pasarela de pago real | `ReservationService.pay()` |
| DT-08 | El reembolso lo calcula el enumerado `CancellationPolicy` | La regla queda en el dominio y se prueba por separado en `CancellationPolicyTest` | Calcularlo en el controlador | [Plan de pruebas](../testing/TEST_PLAN.md) |
| DT-09 | Las reservas pendientes y confirmadas ocupan las fechas del inmueble | Evita aceptar dos reservas para las mismas noches mientras el propietario decide | Bloquear solo las reservas confirmadas | `ReservationService.validateAvailability()` |
| DT-10 | Separar publicar y buscar en la página de inmuebles (INC-16) | Mezclar las dos tareas confundía al propietario | Mantener el formulario siempre visible | [QUALITY_ISSUES](../quality/QUALITY_ISSUES.md), INC-16 |

## Pruebas y calidad

| ID | Decisión | Motivo | Alternativa descartada | Dónde |
|---|---|---|---|---|
| DT-11 | Priorizar que las pruebas detecten defectos frente al porcentaje de cobertura | Una prueba que pasa pero no comprueba el resultado no protege nada | Añadir pruebas solo para subir la cobertura | [AI-02](../ai/AI-02-hito-pruebas-verificacion.md), [TEST_PLAN](../testing/TEST_PLAN.md) apartado 10.3 |
| DT-12 | No cambiar código solo para mejorar las métricas de SonarQube | Cada cambio debe tener un impacto real y estar justificado | Corregir todas las incidencias sin analizarlas | [QUALITY_PLAN](../quality/QUALITY_PLAN.md) apartado 12.3 |
| DT-13 | Escribir pruebas de regresión antes de modificar el código en el Hito 3 | Asegurar que el comportamiento no cambia con la refactorización | Refactorizar y probar después | [AI-03](../ai/AI-03-hito-mantenimiento-calidad.md), INC-01 e INC-09 |
| DT-14 | Corregir INC-02 e INC-12 en un solo commit y dejar la complejidad de `ReservationService.create()` | Son cambios mecánicos y de bajo riesgo, y con ellos se cumple la condición de incidencias Critical | Refactorizar también `create()` antes de la entrega | [QUALITY_ISSUES](../quality/QUALITY_ISSUES.md), INC-12 |
| DT-15 | Mantener los nombres de las pruebas en español | Son más descriptivos para el equipo | Renombrarlas para cumplir las reglas de SonarQube | [QUALITY_ISSUES](../quality/QUALITY_ISSUES.md), INC-13 |
| DT-16 | Aceptar la deuda técnica restante (INC-03, INC-07, INC-14 e INC-15) | Se prioriza entregar una versión estable frente a cambios de última hora sin tiempo para revisarlos | Tratar toda la deuda antes de la entrega | [QUALITY_PLAN](../quality/QUALITY_PLAN.md) apartado 19, issue #57 |
| DT-17 | Fijar la versión del plugin de SonarQube que ya usaba el build (INC-17) | Quitar el aviso de Maven sin cambiar el comportamiento del análisis | Actualizar el plugin a la última versión | [QUALITY_ISSUES](../quality/QUALITY_ISSUES.md), INC-17 |
| DT-18 | El token de SonarQube nunca se guarda en el repositorio | Es una credencial personal. Se pasa en el comando de cada análisis | Guardarlo en el `pom.xml` | [AGENTS.md](../../AGENTS.md), [Base técnica](../technical/README.md) |

## Proceso

| ID | Decisión | Motivo | Dónde |
|---|---|---|---|
| DT-19 | Los cambios entran en `main` mediante Pull Request. Cada PR la acepta un integrante que no es autor de sus commits | Que haya una revisión independiente. La norma se definió durante el proyecto, así que no todas las PR anteriores la cumplen | [README](../../README.md), Gestión de configuración |
| DT-20 | El agente de IA propone y el equipo decide. El agente no aprueba ni integra cambios | La responsabilidad del código entregado es del equipo | [AGENTS.md](../../AGENTS.md), [AI_USAGE](../../AI_USAGE.md) |
