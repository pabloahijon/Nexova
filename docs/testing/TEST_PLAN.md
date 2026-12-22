# TEST_PLAN — Plan de Pruebas del Proyecto

> **Ingeniería del Software II · Laboratorio 2026-2027**  
> Este documento recoge la estrategia global de pruebas del proyecto y se actualiza progresivamente durante las sesiones S6–S9 y el resto del desarrollo.
>
> **Es un único documento para todo el proyecto.** No debe duplicarse por cada issue, historia de usuario o prueba. Los casos y pruebas relevantes se registran de forma resumida en las tablas y solo se documentan con mayor detalle cuando exista una decisión, carencia, defecto o evidencia especialmente significativa.
>
> El objetivo no es maximizar el número de tests ni alcanzar un porcentaje aislado de cobertura, sino comprobar comportamientos relevantes mediante pruebas comprensibles, reproducibles y capaces de detectar defectos.

---

## 1. Identificación

- **Equipo / empresa:** Nexova (Grupo 05).
- **Repositorio:** https://github.com/pabloahijon/Nexova
- **Versión del documento:** 1.0.
- **Responsable de mantener el plan:** Equipo Nexova.
- **Sprint / iteración actual:** Sprints 1 a 5 completados.
- **Última actualización:** 22/12/2026.

---

## 2. Estrategia general de pruebas

### Objetivo

El objetivo de las pruebas automatizadas de Nexova es comprobar que las funcionalidades principales del sistema funcionan correctamente y cumplen los requisitos establecidos.

Se dará prioridad a las reglas de negocio, las validaciones de datos y la persistencia de información, con el fin de detectar errores y evitar regresiones durante el desarrollo.

Durante S6 y S7 se priorizaron las pruebas de publicación de inmuebles (HU-04), comprobando que los datos válidos se guardan correctamente y que los datos inválidos son rechazados.

Durante S8 se amplió la estrategia de pruebas para proteger la búsqueda de inmuebles, las validaciones de fechas, los filtros y la disponibilidad de los alojamientos.

Durante S9 y la revisión previa a la entrega se añadieron pruebas del registro de usuarios, las reservas, los pagos, las cancelaciones, la disponibilidad, la lista de deseos y los controladores web.

Estas pruebas permiten verificar que las intervenciones de mantenimiento y refactorización no alteran el comportamiento funcional existente.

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
| Web / controlador | Para comprobar las peticiones HTTP y los formularios | Publicación de inmuebles desde el formulario web y controladores de reservas y lista de deseos |

> El equipo no tiene que utilizar todos los tipos de prueba en todas las funcionalidades. Debe seleccionar el nivel de prueba adecuado al comportamiento que quiere proteger.

---

## 3. Funcionalidades y comportamientos prioritarios

> Registrar aquí los principales flujos o comportamientos que el equipo considera relevantes para probar. No es necesario incluir todas las issues del proyecto.

| ID | Funcionalidad / comportamiento | Issue o requisito relacionado | Motivo de prioridad | Estado de pruebas |
|---|---|---|---|---|
| FP-01 | Publicar un inmueble con datos válidos | HU-04 (#4) | Garantizar que los inmuebles se guardan correctamente | Verificado |
| FP-02 | Rechazar inmuebles sin título válido | HU-04 (#4) | Evitar almacenar inmuebles con información obligatoria incorrecta | Verificado |
| FP-03 | Rechazar inmuebles sin ciudad válida | HU-04 (#4) | Garantizar la integridad de los datos almacenados | Verificado |
| FP-04 | Validar las fechas de búsqueda | HU-08 (#8) / INC-01 | Evitar búsquedas con fechas incompletas o incorrectas | Verificado |
| FP-05 | Buscar alojamientos mediante filtros | HU-07 (#7) / INC-01 | Garantizar que los filtros mantienen su comportamiento | Verificado |
| FP-06 | Consultar la disponibilidad de alojamientos | HU-06 (#6), HU-08 (#8) / INC-01 | Evitar mostrar inmuebles bloqueados para las fechas solicitadas | Verificado mediante prueba unitaria |
| FP-07 | Gestionar errores de búsqueda desde el controlador | HU-08 (#8) / INC-01 | Garantizar una respuesta controlada ante fechas incorrectas | Verificado |
| FP-08 | Validar el correo electrónico en el registro | INC-09 | Rechazar correos incorrectos sin aceptar entradas que provoquen tiempos de respuesta excesivos | Verificado |
| FP-09 | Mostrar el formulario de publicación tras un error | INC-10 | Evitar un error interno al mostrar el mensaje de validación | Verificado |
| FP-10 | Crear reserva con precio y estado correctos | HU-09 (#9) | Evitar cobros o estados erróneos | Verificado |
| FP-11 | Rechazar reservas inválidas o no disponibles | HU-09 (#9), HU-06 (#6) | Evitar reservas con datos incorrectos o fechas ocupadas | Verificado |
| FP-12 | Pagar y cancelar reservas | HU-11 (#11), HU-12 (#12) | Evitar dobles pagos y reembolsos erróneos | Verificado |
| FP-13 | Bloquear periodos de disponibilidad | HU-06 (#6) | Evitar bloqueos inválidos, solapados o ajenos | Verificado |
| FP-14 | Calcular el reembolso al cancelar | HU-12 (#12) | Evitar reembolsos que no correspondan a la política del alojamiento | Verificado |
| FP-15 | Gestionar la lista de deseos | HU-15 (#15) | Evitar favoritos duplicados, perdidos o de usuarios y alojamientos inexistentes | Verificado |
| FP-16 | Gestionar reservas desde la web | HU-09 (#9) a HU-12 (#12) | Mostrar al usuario el resultado correcto o el error de cada operación sobre una reserva | Verificado |
| FP-17 | Gestionar favoritos desde la web | HU-15 (#15) | Mostrar al usuario el resultado de añadir, quitar o consultar favoritos | Verificado |
| FP-18 | Separar la publicación y la búsqueda de inmuebles | HU-04 (#4), HU-07 (#7) / INC-16 | Evitar que el propietario vea el formulario de publicar cuando quiere buscar | Prueba manual |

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
| CP-08 | Buscar inmuebles | Fechas completas | Inválido | Entrada mañana y salida ausente | Se lanza IllegalArgumentException indicando que deben introducirse ambas fechas | Alta |
| CP-09 | Buscar inmuebles | Fechas completas | Inválido | Entrada ausente y salida dentro de dos días | Se lanza IllegalArgumentException indicando que deben introducirse ambas fechas | Alta |
| CP-10 | Buscar inmuebles | Fecha de entrada válida | Inválido | Entrada ayer y salida mañana | Se rechaza la búsqueda indicando que la entrada no puede estar en el pasado | Alta |
| CP-11 | Buscar inmuebles | Prioridad de las validaciones | Inválido | Entrada y salida iguales al día anterior | Se rechaza la búsqueda indicando primero que la entrada no puede estar en el pasado | Alta |
| CP-12 | Buscar inmuebles | Orden de las fechas | Límite | Entrada y salida dentro de dos días, ambas iguales | Se rechaza la búsqueda indicando que la salida debe ser posterior a la entrada | Alta |
| CP-13 | Buscar inmuebles | Orden de las fechas | Inválido | Entrada dentro de dos días y salida mañana | Se rechaza la búsqueda indicando que la salida debe ser posterior a la entrada | Alta |
| CP-14 | Buscar inmuebles | Aplicación de filtros | Regresión | Filtros combinados de ciudad, tipo, huéspedes, precio, reserva instantánea y equipamientos, sin fechas | Se devuelven únicamente los inmuebles compatibles, incluyendo los límites de precio, sin consultar disponibilidad | Alta |
| CP-15 | Buscar inmuebles | Disponibilidad | Límite / Regresión | Entrada hoy y salida dentro de dos días, con un inmueble disponible y otro bloqueado | Se acepta la búsqueda y se devuelve únicamente el inmueble disponible | Alta |
| CP-16 | Buscar inmuebles desde la web | Gestión de errores | Regresión | Petición GET /properties con ciudad y fecha de entrada, pero sin fecha de salida | Se muestra el mensaje de error y se recupera el listado completo | Alta |
| CP-17 | Registrar usuario | Formato del correo | Válido | ana@uclm.es, a.b@sub.dominio.com y ana-garcia_1@alu.uclm.es | El usuario se registra correctamente | Alta |
| CP-18 | Registrar usuario | Normalización del correo | Válido | Correo con mayúsculas y espacios al principio y al final | El correo se guarda en minúsculas y sin espacios | Media |
| CP-19 | Registrar usuario | Longitud del correo | Límite | Correo de 254 caracteres | El usuario se registra correctamente | Alta |
| CP-20 | Registrar usuario | Formato del correo | Inválido | Siete correos sin @, sin dominio, sin usuario, con espacios o con varias @ | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-21 | Registrar usuario | Longitud del correo | Límite | Correo de 255 caracteres | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-22 | Registrar usuario | Puntos en el dominio | Inválido | ana@.uclm.es, ana@uclm..es y ana@uclm.es. | Se lanza IllegalArgumentException y no se guarda | Alta |
| CP-23 | Registrar usuario | Tiempo de respuesta | Regresión | "a@" seguido de 100.000 puntos y "@" | Se rechaza el correo en menos de un segundo | Alta |
| CP-24 | Publicar inmueble desde la web | Gestión de errores | Regresión | Petición POST /properties con ciudad formada solo por espacios | Se muestra el mensaje de error, se conservan los datos y no se guarda el inmueble | Alta |
| CP-25 | Crear reserva | Precio y estado inicial | Válido | Piso de 50 €, 3 noches, 2 huéspedes | Total 150 € y estado PENDING | Alta |
| CP-26 | Crear reserva | Capacidad máxima | Inválido | 3 huéspedes en un piso para 2 | Se rechaza con mensaje de máximo de huéspedes y no se guarda | Alta |
| CP-27 | Crear reserva | Fechas completas | Inválido | Salida ausente y entrada ausente | Se rechaza y no se guarda | Alta |
| CP-28 | Crear reserva | Entrada válida | Inválido | Entrada en el pasado | Se rechaza y no se guarda | Alta |
| CP-29 | Crear reserva | Orden de fechas | Límite | Entrada y salida iguales | Se rechaza y no se guarda | Alta |
| CP-30 | Crear reserva | Huéspedes mínimos | Límite | 0 huéspedes | Se rechaza y no se guarda | Alta |
| CP-31 | Crear reserva | Disponibilidad del propietario | Inválido | Fechas bloqueadas por el propietario | Se rechaza | Alta |
| CP-32 | Crear reserva | Disponibilidad | Inválido | Fechas solapadas con otra reserva | Se rechaza | Alta |
| CP-33 | Crear reserva | Reserva instantánea | Válido | Alojamiento con reserva instantánea | La reserva queda CONFIRMED | Media |
| CP-34 | Pagar reserva | Un solo pago | Válido / Inválido | Reserva confirmada pagada dos veces | El primer pago se acepta y el segundo se rechaza | Alta |
| CP-35 | Cancelar reserva | Reembolso | Válido | Reserva pendiente sin pagar | Estado CANCELLED y reembolso 0 | Media |
| CP-36 | Bloquear disponibilidad | Fechas completas | Inválido | Inicio ausente y fin ausente | Se rechaza y no se guarda | Alta |
| CP-37 | Bloquear disponibilidad | Orden de fechas | Inválido | Fin anterior al inicio | Se rechaza y no se guarda | Alta |
| CP-38 | Bloquear disponibilidad | Fechas pasadas | Inválido | Inicio en el pasado | Se rechaza y no se guarda | Alta |
| CP-39 | Bloquear disponibilidad | Permisos | Inválido | Usuario que no es el propietario | Se rechaza | Alta |
| CP-40 | Bloquear disponibilidad | Solapes | Inválido | Periodo que solapa con otro bloqueado | Se rechaza | Alta |
| CP-41 | Bloquear disponibilidad | Guardado | Válido | Periodo válido del propietario | Se guarda el periodo | Alta |
| CP-42 | Calcular reembolso | Política flexible | Límite | 1 y 0 días de antelación | 100 % y 0 % | Alta |
| CP-43 | Calcular reembolso | Política moderada | Límite | 5, 4, 2 y 1 días de antelación | 100 %, 50 %, 50 % y 0 % | Alta |
| CP-44 | Calcular reembolso | Política estricta | Límite | 7 y 6 días de antelación | 50 % y 0 % | Alta |
| CP-45 | Mostrar políticas de cancelación | Nombre y descripción | Válido | Las tres políticas | Todas tienen nombre y descripción | Baja |
| CP-46 | Marcar favorito | Alternar favorito | Válido | Alojamiento que no era favorito y alojamiento que ya lo era | El primero se guarda y el segundo se elimina | Alta |
| CP-47 | Marcar favorito | Datos inexistentes | Inválido | Usuario inexistente y alojamiento inexistente | Se rechaza con el mensaje correspondiente y no se guarda | Alta |
| CP-48 | Quitar y consultar favoritos | Eliminación y consulta | Válido | Favorito existente, favorito inexistente y consulta | Solo se borra si existe y la consulta devuelve el estado guardado | Media |
| CP-49 | Reservar desde la web | Resultado de la reserva | Válido | Reserva instantánea y reserva pendiente de confirmación | Se redirige a las reservas con el mensaje correspondiente | Alta |
| CP-50 | Reservar desde la web | Datos inválidos | Inválido | Reserva rechazada por el servicio | Se vuelve a la ficha del inmueble con el mensaje de error | Alta |
| CP-51 | Cancelar reserva desde la web | Reembolso | Válido / Inválido | Reserva con reembolso, sin reembolso y reserva ajena | Se muestra el importe reembolsado, 0,00 o el error | Alta |
| CP-52 | Pagar reserva desde la web | Estado de la reserva | Válido / Inválido | Reserva confirmada, pendiente, ya pagada, ajena y pago sin método | Solo se muestra el pago de reservas confirmadas y sin pagar, y los errores vuelven al formulario o a las reservas | Alta |
| CP-53 | Consultar reservas desde la web | Inquilino y propietario | Válido | Reservas del inquilino y reservas recibidas por el propietario | Se muestra la vista con las reservas del usuario | Media |
| CP-54 | Gestionar solicitudes desde la web | Confirmar y rechazar | Válido / Inválido | Confirmación, rechazo y solicitud ajena | Se muestra el mensaje de confirmación, de rechazo o el error | Alta |
| CP-55 | Gestionar favoritos desde la web | Añadir, quitar y consultar | Válido / Inválido | Favorito nuevo, favorito existente, alojamiento inexistente, eliminación y consulta | Se muestra el mensaje correspondiente y se vuelve a la página adecuada | Media |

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
| Fechas de búsqueda | Ambas fechas ausentes o ambas presentes y válidas | Una única fecha presente, entrada pasada o salida no posterior a la entrada | CP-08 a CP-15 |
| Filtros de búsqueda | Inmuebles que cumplen todos los filtros solicitados | Inmuebles que incumplen alguno de los filtros | CP-14 |
| Disponibilidad | Inmuebles disponibles durante el intervalo solicitado | Inmuebles bloqueados durante el intervalo solicitado | CP-15 |
| Correo electrónico | Usuario y dominio sin espacios, una sola @ y dominio con al menos un punto entre partes no vacías | Sin @, varias @, espacios, dominio sin punto o con puntos al principio, al final o seguidos | CP-17, CP-18, CP-20, CP-22 |

### Valores límite
| Dato / condición | Valores límite relevantes | Comportamiento esperado | Casos asociados |
|---|---|---|---|
| Título del inmueble | null, "", "   ", "A" | Rechazar valores nulos, vacíos o con solo espacios; aceptar un carácter válido | CP-01, CP-02, CP-03, CP-04 |
| Ciudad del inmueble | null, "", "   ", "A" | Rechazar valores nulos, vacíos o con solo espacios; aceptar un carácter válido | CP-01, CP-05, CP-06, CP-07 |
| Fecha de entrada | Ayer y hoy | Rechazar fechas pasadas y aceptar el día actual cuando el intervalo sea válido | CP-10, CP-11, CP-15 |
| Fecha de salida | Anterior, igual o posterior a la fecha de entrada | Aceptar únicamente fechas de salida posteriores a la entrada | CP-11, CP-12, CP-13, CP-15 |
| Precio mínimo | 49.99 y 50 euros | Excluir precios inferiores a 50 y aceptar el límite inferior | CP-14 |
| Precio máximo | 100 y 100.01 euros | Aceptar el límite superior de 100 y excluir precios superiores | CP-14 |
| Capacidad de huéspedes | 1 y 2 huéspedes | Excluir inmuebles con capacidad inferior a la solicitada y aceptar la capacidad mínima requerida | CP-14 |
| Longitud del correo | 254 y 255 caracteres | Aceptar hasta 254 caracteres y rechazar correos más largos | CP-19, CP-21 |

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
| CP-08 a CP-13 | PropertySearchTest / rechazarFechasInvalidasAntesDeConsultar | Unitaria parametrizada | Validaciones de fechas, prioridad de las validaciones, mensajes de error y ausencia de consultas a los repositorios | Implementadas |
| CP-14 | PropertySearchTest / aplicarTodosLosFiltrosSinConsultarDisponibilidadCuandoNoHayFechas | Unitaria | Filtros combinados, límites de precio y capacidad, y ausencia de consultas de disponibilidad cuando no hay fechas | Implementada |
| CP-15 | PropertySearchTest / aceptarEntradaHoyYExcluirAlojamientoBloqueado | Unitaria | Aceptación de la fecha actual y exclusión de inmuebles bloqueados | Implementada |
| CP-16 | PropertyPublicationTests / invalidSearchDatesShowErrorAndKeepFullListing | Integración / Web | Gestión de errores de búsqueda y recuperación del listado completo | Implementada |
| CP-17 | UserServiceTest / registrarUsuarioConEmailValido | Unitaria parametrizada | Registro con correos válidos | Implementada |
| CP-18 | UserServiceTest / normalizarEmailConMayusculasYEspacios | Unitaria | Normalización del correo | Implementada |
| CP-19 | UserServiceTest / aceptarEmailDeLongitudMaxima | Unitaria | Aceptación de la longitud máxima | Implementada |
| CP-20 | UserServiceTest / rechazarEmailConFormatoInvalido | Unitaria parametrizada | Rechazo de correos con formato incorrecto | Implementada |
| CP-21 | UserServiceTest / rechazarEmailQueSuperaLaLongitudMaxima | Unitaria | Rechazo de correos demasiado largos | Implementada |
| CP-22 | UserServiceTest / rechazarEmailConPuntosIncorrectosEnElDominio | Unitaria parametrizada | Rechazo de dominios con puntos incorrectos | Implementada |
| CP-23 | UserServiceTest / rechazarEntradaMaliciosaEnTiempoAcotado | Unitaria | Tiempo de respuesta acotado ante una entrada maliciosa | Implementada |
| CP-24 | PropertyPublicationTests / invalidFormShowsErrorAndPreservesInputWithoutSaving | Integración / Web | Gestión de errores del formulario de publicación | Implementada (corregida en S9) |
| CP-25 | ReservationServiceTest / crearReservaPendienteCalculandoElPrecioPorNoches | Unitaria | Precio total y estado inicial | Implementada |
| CP-26 | ReservationServiceTest / rechazarReservaConDemasiadosHuespedes | Unitaria | Capacidad máxima y ausencia de guardado | Implementada |
| CP-26 a CP-30 | ReservationServiceTest / rechazarDatosInvalidosAlCrear | Unitaria parametrizada | Validación de fechas y huéspedes (seis casos) | Implementadas |
| CP-31, CP-32 | ReservationServiceTest / rechazarFechasBloqueadasOReservadas | Unitaria | Bloqueo del propietario y solape con reservas | Implementadas |
| CP-33 | ReservationServiceTest / reservaInstantaneaQuedaConfirmada | Unitaria | Estado de reserva instantánea | Implementada |
| CP-34 | ReservationServiceTest / pagarReservaConfirmadaSoloUnaVez | Unitaria | Pago único | Implementada |
| CP-35 | ReservationServiceTest / cancelarReservaPendienteSinPagoNoReembolsa | Unitaria | Cancelación sin reembolso | Implementada |
| CP-36 a CP-38 | AvailabilityServiceTest / rechazarFechasInvalidasAlBloquear | Unitaria parametrizada | Validación de fechas al bloquear (cuatro casos) | Implementadas |
| CP-39 | AvailabilityServiceTest / rechazarSiNoEsElPropietario | Unitaria | Permisos del propietario | Implementada |
| CP-40 | AvailabilityServiceTest / rechazarPeriodoSolapado | Unitaria | Solape de bloqueos | Implementada |
| CP-41 | AvailabilityServiceTest / bloquearPeriodoValidoLoGuarda | Unitaria | Guardado de un periodo válido | Implementada |
| CP-42 a CP-44 | CancellationPolicyTest / calcularReembolsoSegunLosDiasDeAntelacion | Unitaria parametrizada | Valores límite de las tres políticas (ocho casos) | Implementadas |
| CP-45 | CancellationPolicyTest / mostrarNombreYDescripcionDeCadaPolitica | Unitaria parametrizada | Nombre y descripción de las políticas (tres casos) | Implementada |
| CP-46 | WishlistServiceTest / anadirFavoritoQueNoExistia, quitarFavoritoQueYaExistia | Unitaria | Alternar un favorito | Implementada |
| CP-47 | WishlistServiceTest / rechazarFavoritoDeUsuarioInexistente, rechazarFavoritoDeAlojamientoInexistente | Unitaria | Rechazo de datos inexistentes | Implementada |
| CP-48 | WishlistServiceTest / eliminarFavoritoExistente, eliminarFavoritoInexistenteNoBorraNada, consultarSiUnAlojamientoEsFavorito | Unitaria | Eliminación y consulta de favoritos | Implementada |
| CP-49 | ReservationControllerTest / reservarConReservaInstantaneaQuedaConfirmada, reservarSinReservaInstantaneaQuedaPendiente | Unitaria | Mensaje según el estado de la reserva | Implementada |
| CP-50 | ReservationControllerTest / reservarConDatosInvalidosVuelveAlInmueble | Unitaria | Gestión de errores al reservar | Implementada |
| CP-51 | ReservationControllerTest / cancelarReservaMuestraElReembolso, cancelarReservaSinReembolsoMuestraCero, cancelarReservaAjenaMuestraError | Unitaria | Cancelación y reembolso | Implementada |
| CP-52 | ReservationControllerTest / mostrarFormularioDePagoDeReservaConfirmada, rechazarFormularioDePagoDeReservaPendiente, rechazarFormularioDePagoDeReservaYaPagada, rechazarFormularioDePagoDeReservaAjena, pagarReservaCorrectamente, pagarSinMetodoVuelveAlFormulario | Unitaria | Formulario de pago y pago | Implementada |
| CP-53 | ReservationControllerTest / mostrarReservasDelInquilino, mostrarReservasDelPropietario | Unitaria | Consulta de reservas | Implementada |
| CP-54 | ReservationControllerTest / confirmarSolicitudDeReserva, rechazarSolicitudDeReserva, confirmarSolicitudAjenaMuestraError | Unitaria | Gestión de solicitudes del propietario | Implementada |
| CP-55 | WishlistControllerTest / mostrarFavoritosDelUsuario, anadirFavoritoMuestraConfirmacion, quitarFavoritoMuestraConfirmacion, marcarFavoritoInexistenteMuestraError, eliminarFavoritoDesdeLaLista | Unitaria | Gestión de favoritos desde la web | Implementada |

### Ampliación de las pruebas durante S8

Como preparación para la refactorización de INC-01 se incorporaron nueve ejecuciones de prueba adicionales:

- Seis casos de validación de fechas mediante una prueba parametrizada.
- Una prueba de filtros combinados.
- Una prueba de fechas válidas y disponibilidad.
- Una prueba de integración del controlador de búsqueda.

Las pruebas se incorporaron antes de modificar el código de producción y se ejecutaron nuevamente después de la refactorización.

No se eliminaron ni debilitaron las pruebas existentes.
### Ampliación de las pruebas durante S9

Como preparación para la intervención sobre INC-09 se creó UserServiceTest.java, con 7 métodos y 17 ejecuciones de prueba:

- Cinco casos de correos válidos, incluida la normalización y la longitud máxima.
- Once casos de correos inválidos, incluida la longitud máxima superada y los puntos incorrectos en el dominio.
- Una prueba de tiempo con una entrada maliciosa, que comprueba que la validación termina en menos de un segundo.

Las pruebas se incorporaron antes de modificar el código de producción. Cinco de ellas fallaban con la expresión original, como se esperaba, y todas se superan después de la refactorización.

La prueba invalidFormShowsErrorAndPreservesInputWithoutSaving ya fallaba en main antes de S9. No se modificó la prueba, sino el controlador, en la corrección de INC-10 (PR #44).

### Ampliación de las pruebas de reservas y disponibilidad

Tras S9 se incorporaron pruebas unitarias sobre los servicios de reservas y de disponibilidad, que hasta entonces no tenían ninguna:

- ReservationServiceTest: cálculo del precio y estado inicial, reserva instantánea, validación de fechas y huéspedes (prueba parametrizada de seis casos), alojamientos bloqueados o ya reservados, pago único y cancelación sin reembolso.
- AvailabilityServiceTest: validación de fechas al bloquear (prueba parametrizada de cuatro casos), permisos del propietario, solape de periodos y guardado de un periodo válido.

En total se añadieron 19 ejecuciones de prueba. Se priorizaron estas clases porque concentran reglas de negocio con dinero y fechas (HU-06, HU-09, HU-11 y HU-12) y tenían muchas condiciones sin ejercitar.

Las pruebas se añadieron sin modificar el código de producción. No se eliminaron ni debilitaron las pruebas existentes.

**Limitación:** varias pruebas parametrizadas comprueban el tipo de excepción, pero no el mensaje que contiene.

### Ampliación de las pruebas de cancelación y favoritos

Antes de la auditoría final se incorporaron pruebas unitarias sobre la política de cancelación y el servicio de la lista de deseos, que no tenían ninguna:

- CancellationPolicyTest: porcentaje de reembolso en los valores límite de las tres políticas (prueba parametrizada de ocho casos) y nombre y descripción de cada política (tres casos).
- WishlistServiceTest: añadir y quitar favoritos, rechazo de usuarios y alojamientos inexistentes, eliminación y consulta.

En total se añadieron 18 ejecuciones de prueba. El objetivo era proteger el cálculo de los reembolsos, que afecta al dinero devuelto, y la lista de deseos (HU-15), y asegurar con margen la cobertura global mínima del 60 % en SonarQube.

Las pruebas se añadieron sin modificar el código de producción. No se eliminaron ni debilitaron las pruebas existentes.

**Limitación:** SonarQube registraba 13 incidencias menores en estas pruebas. Nueve se debían a que los nombres de los métodos no siguen la convención de la regla java:S3578, ya que el equipo usa nombres descriptivos en español, y cuatro a aserciones sin mensaje (java:S2698). Se trataron igual que INC-11. El 21/12/2026 ambas reglas se desactivaron en el Quality Profile del servidor.

| Indicador | Antes (d2234ab) | Después (ba6d6ba) | Evolución |
|---|---:|---:|---|
| Pruebas automatizadas | 56 | 74 | +18 |
| Cobertura global | 60,4 % | 64,9 % | +4,5 puntos porcentuales |
| Cobertura de líneas | 63,5 % | 67,7 % | +4,2 puntos porcentuales |
| Cobertura de condiciones | 53,2 % | 58,3 % | +5,1 puntos porcentuales |
| Cobertura del código nuevo | 53,5 % | 63,5 % | +10,0 puntos porcentuales |

### Ampliación de las pruebas de los controladores

Antes de la auditoría final, el Quality Gate exigía una cobertura del código nuevo del 75 %, y se encontraba en el 64,7 %. La parte sin cubrir se concentraba en ReservationController.java (5,4 %) y WishlistController.java (20,0 %).

Se incorporaron pruebas unitarias de ambos controladores:

- ReservationControllerTest: reservar, consultar reservas, cancelar, formulario de pago, pagar y confirmar o rechazar solicitudes del propietario, con los casos correctos y de error (17 pruebas).
- WishlistControllerTest: consultar, añadir, quitar y eliminar favoritos, y error con un alojamiento inexistente (5 pruebas).

Cada prueba crea el controlador con el servicio simulado mediante Mockito y comprueba la página a la que se redirige y el mensaje que recibe el usuario. No se modificó el código de producción.

| Indicador | Antes (67ecd07) | Después (7970b7d) | Evolución |
|---|---:|---:|---|
| Pruebas automatizadas | 74 | 96 | +22 |
| Cobertura global | 65,3 % | 72,9 % | +7,6 puntos porcentuales |
| Cobertura de líneas | 67,8 % | 76,8 % | +9,0 puntos porcentuales |
| Cobertura de condiciones | 59,3 % | 63,3 % | +4,0 puntos porcentuales |
| Cobertura del código nuevo | 64,7 % | 81,1 % | +16,4 puntos porcentuales |

Con estas pruebas el Quality Gate pasa a estado PASSED. El detalle se recoge en el apartado 18 del [Plan de Calidad](../quality/QUALITY_PLAN.md).

**Limitación:** las pruebas no arrancan el contexto de Spring, por lo que no comprueban la seguridad ni las plantillas Thymeleaf. Estos aspectos se cubren en parte con PropertyPublicationTests.

### Prueba manual de FP-18

La corrección de INC-16 solo cambia plantillas HTML. Las pruebas automatizadas comprueban sobre todo la vista y los datos del modelo, así que se define una prueba manual con la aplicación arrancada.

El caso 5 también lo protege PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving. Esta prueba detectó que la primera versión del cambio (PR #54) no mostraba el formulario con el error cuando no había un propietario identificado. Se corrigió en la PR #55 y las 96 pruebas vuelven a superarse.

| Caso | Pasos | Resultado esperado |
|---|---|---|
| 1 | Entrar en "Alojamientos" sin iniciar sesión | Se muestran el buscador y el listado, sin formulario de publicación |
| 2 | Entrar en "Alojamientos" como inquilino | Se muestran el buscador y el listado, sin formulario de publicación |
| 3 | Entrar en "Alojamientos" como propietario | Se muestran el buscador y el listado, sin formulario de publicación |
| 4 | Pulsar "+ Publicar alojamiento" en "Mis propiedades" y publicar un inmueble válido | Solo se muestra el formulario y el inmueble queda publicado |
| 5 | Enviar el formulario de publicación con un título vacío | Se vuelve a mostrar el formulario con el mensaje de error |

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
- [x] Se han detectado y corregido pruebas frágiles cuando ha sido necesario.
- [x] El equipo comprende qué protege cada prueba relevante.
- [x] Las pruebas pueden ejecutarse de forma reproducible con Maven.

### Pruebas frágiles, débiles o poco significativas detectadas

| Prueba | Problema detectado | Decisión | Estado |
|---|---|---|---|
| Pruebas de búsqueda de inmuebles | Cobertura insuficiente de las validaciones, filtros y disponibilidad antes de la refactorización | Incorporar nueve pruebas de regresión antes de modificar el código | Resuelto en S8 |
| UserServiceTest | SonarQube detecta 22 incidencias de mantenibilidad: mensajes de aserción ausentes (java:S2698), nombres de métodos (java:S3578) y lambdas con más de una llamada que puede lanzar excepciones (java:S5778) | Registrar como deuda en INC-11 sin modificar el comportamiento de las pruebas | Reglas desactivadas en el servidor |
| CP-23 — rechazarEntradaMaliciosaEnTiempoAcotado | El tiempo depende de la máquina. Con 50.000 caracteres la expresión original no siempre superaba el segundo | Usar 100.000 caracteres, con los que la expresión original sí falla de forma estable | Resuelto en S9 |

Las pruebas han detectado defectos reales del código de producción. PropertyPublicationTests.invalidFormShowsErrorAndPreservesInputWithoutSaving detectó el defecto INC-10 en S9 y un fallo en la primera versión de la corrección de INC-16 (apartado 6).

---

## 8. Defecto deliberado — Evidencia S6

> Durante S6 el equipo debe introducir de forma controlada al menos un defecto para comprobar si una prueba es capaz de detectarlo.

- **Prueba seleccionada:** CP-04 — rechazarTituloConEspacios.
- **Comportamiento protegido:** Rechazar inmuebles cuyo título contiene únicamente espacios.
- **Modificación temporal realizada:** Sustitución del título formado únicamente por espacios por un título válido ("Mi piso") en los datos de entrada de la prueba.
- **Resultado esperado:** La prueba debe fallar al no producirse la excepción esperada.
- **¿La prueba falló?:** Sí.
- **Corrección realizada:** Restauración del dato de entrada original.
- **Resultado después de corregir:** Las siete pruebas unitarias vuelven a superarse correctamente.

### Evidencia de ejecución

- [Fallo de la prueba](../evidences/s6/Error_rechazarTituloConEspacios.png).
- [Prueba corregida](../evidences/s6/correccion_rechazarTituloConEspacios.png).
- [Verificación con fallo](../evidences/s6/Verify_error.png).
- [Verificación correcta](../evidences/s6/Verify_correcto.png).

Referencia: [AI-02 — Hito 2](../ai/AI-02-hito-pruebas-verificacion.md).

---

## 9. Ejecución reproducible del conjunto de pruebas

### Comandos de referencia

En Windows:

```powershell
.\mvnw.cmd test
.\mvnw.cmd clean verify
```

En Linux:

```bash
./mvnw test
./mvnw clean verify
```

### Estado actual

- [x] El conjunto de pruebas puede ejecutarse desde Maven.
- [x] El build completo finaliza correctamente.
- [x] No se han detectado fallos durante la última ejecución.
- [x] No se han eliminado ni deshabilitado pruebas para obtener un build verde.
- [x] Se genera correctamente el informe de JaCoCo.

### Última ejecución

- **Fecha:** 22/12/2026.
- **Sesión:** S10, auditoría final en un clon limpio del repositorio.
- **Rama:** main.
- **Commit:** 86315d8.
- **Pruebas ejecutadas:** 96.
- **Pruebas superadas:** 96.
- **Fallos:** 0.
- **Errores:** 0.
- **Pruebas omitidas:** 0.
- **Resultado:** BUILD SUCCESS.
- **Informe XML:** target/site/jacoco/jacoco.xml.
- **Incidencias:** Ninguna durante la ejecución de las pruebas. Maven avisó de que faltaba la versión del plugin de SonarQube en el pom.xml (INC-17), que se corrige en la rama release/auditoria-cierre y se vuelve a verificar con las 96 pruebas superadas.

### Evidencia

- [Verificación antes de la refactorización (S8)](../evidences/s8/verify_antes_refactorizacion.png).
- [Verificación después de la refactorización (S8)](../evidences/s8/verify_despues_refactorizacion.png).
- [Verificación antes de la refactorización (S9)](../evidences/s9/verify_antes_refactorizacion.png).
- [Verificación después de la refactorización (S9)](../evidences/s9/verify_despues_refactorizacion.png).
- [Verificación tras añadir las pruebas de reservas y disponibilidad](../evidences/s9/Verify_pruebas_testn.png).
- [Verificación tras añadir las pruebas de cancelación y favoritos](../evidences/s9/verify_cobertura_cancelacion_favoritos.png).
- [SonarQube tras añadir las pruebas de los controladores](../evidences/s9/sonar_quality_gate_passed.png).
- [Auditoría final: ejecución de las 96 pruebas en un clon limpio (S10)](../evidences/s10/auditoria_verify.png).
- [Auditoría final: SonarQube con el Quality Gate superado (S10)](../evidences/s10/auditoria_sonar_dashboard.png).
- [Verificación tras corregir INC-17 (S10)](../evidences/s10/verify_inc17.txt).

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

- ![Resultado de `test`:](../evidences/s7/Resultado_defecto_test.png)
- ![Resultado de `verify`:](../evidences/s7/Resultado_defecto_verify.png)  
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
- **Evidencia / enlace:** `target/site/jacoco/index.html`, [informe JaCoCo](../evidences/s7/jacoco_index.png), [AI-02](../ai/AI-02-hito-pruebas-verificacion.md) 

### 10.4 Sonar — S8 · Contexto para nuevas necesidades de prueba

#### Problemas o incidencias detectadas

El análisis inicial de SonarQube permitió identificar:

- Cobertura insuficiente del código nuevo.
- Cobertura global de condiciones inferior al umbral establecido.
- Complejidad cognitiva excesiva en el método search() de PropertyService.java (INC-01).
- Necesidad de proteger el comportamiento de búsqueda antes de realizar una refactorización.

#### Decisión adoptada

Se decidió incorporar pruebas de regresión antes de modificar el código de producción.

Las pruebas debían proteger las validaciones de fechas, los mensajes de error, los filtros de búsqueda, la disponibilidad de los inmuebles y la respuesta del controlador ante entradas inválidas.

#### Pruebas añadidas

- PropertySearchTest.java: ocho ejecuciones de prueba.
- PropertyPublicationTests.java: una nueva prueba de integración.

Los casos correspondientes se recogen en el catálogo de pruebas, CP-08 a CP-16.

#### Verificación antes y después

| Indicador | Línea base S8 | Antes de refactorizar | Después de refactorizar |
|---|---:|---:|---:|
| Pruebas ejecutadas | 11 | 20 | 20 |
| Pruebas superadas | 11 | 20 | 20 |
| Fallos | 0 | 0 | 0 |
| Errores | 0 | 0 | 0 |
| Pruebas omitidas | 0 | 0 | 0 |
| Resultado Maven | BUILD SUCCESS | BUILD SUCCESS | BUILD SUCCESS |
| Informe JaCoCo generado | Sí | Sí | Sí |

#### Interpretación y decisión final

Las pruebas ejecutadas no han detectado regresiones en los comportamientos protegidos durante la intervención sobre INC-01.

La cobertura del código nuevo ha superado el umbral del 60 %, aunque todavía existen carencias relacionadas con la cobertura global de condiciones.

Se mantendrán las pruebas incorporadas y se valorará la ampliación de la cobertura en comportamientos relevantes durante las próximas iteraciones.

#### Documentación y evidencias

- [Verificación antes de refactorizar](../evidences/s8/verify_antes_refactorizacion.png).
- [Verificación después de refactorizar](../evidences/s8/verify_despues_refactorizacion.png).
- [Plan de Calidad — Comparación de métricas](../quality/QUALITY_PLAN.md).
- [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).
- [AI-03 — Intervención de mantenimiento](../ai/AI-03-hito-mantenimiento-calidad.md).

> La cobertura no se interpreta como un objetivo aislado. Debe relacionarse con requisitos, casos de prueba, defectos que se pretende detectar y zonas relevantes del código.

### 10.5 Mantenimiento — S9 · Pruebas de regresión de INC-09

#### Problema detectado

SonarQube detectó un Security Hotspot en la expresión regular que valida el correo electrónico en UserService.java (java:S5852). La expresión podía tardar un tiempo excesivo con algunas entradas maliciosas. UserService no tenía ninguna prueba antes de S9.

#### Decisión adoptada

Se decidió crear las pruebas de regresión antes de modificar la expresión. Las pruebas debían proteger los correos válidos, los inválidos, los límites de longitud y el tiempo de respuesta ante una entrada maliciosa.

#### Pruebas añadidas

- UserServiceTest.java: 17 ejecuciones de prueba.

Los casos correspondientes se recogen en el catálogo de pruebas, CP-17 a CP-23.

#### Verificación antes y después

| Indicador | Antes de refactorizar | Después de refactorizar |
|---|---:|---:|
| Commit | 9799943 | 987d2e0 |
| Pruebas ejecutadas | 37 | 37 |
| Pruebas superadas | 31 | 37 |
| Fallos | 5 | 0 |
| Errores | 1 | 0 |
| Pruebas omitidas | 0 | 0 |
| Resultado Maven | BUILD FAILURE | BUILD SUCCESS |

Antes de refactorizar, los cinco fallos corresponden a las pruebas nuevas que comprueban el comportamiento esperado tras el cambio. El error corresponde a CP-24, que ya fallaba en main y se corrigió en INC-10.

Después de refactorizar se superan las 37 pruebas sin fallos, errores ni pruebas omitidas.

#### Comandos ejecutados

```powershell
# Verificación antes y después de la refactorización
.\mvnw.cmd clean verify

# Análisis de SonarQube del commit inicial (3712a6d), con la prueba de INC-10 fallando
.\mvnw.cmd clean verify -Dmaven.test.failure.ignore=true
.\mvnw.cmd sonar:sonar

# Análisis de SonarQube del commit final (987d2e0)
.\mvnw.cmd clean verify
.\mvnw.cmd sonar:sonar
```

#### Limitaciones

- La prueba de tiempo depende de la máquina en la que se ejecuta. Se usa una entrada de 100.000 caracteres para que la expresión original falle de forma estable.
- Los resultados de SonarQube de S9 no se pueden comparar con los de S8, porque cambiaron el Quality Profile y el Quality Gate del servidor.
- Las pruebas de UserServiceTest son unitarias y usan dobles de UserRepository y PasswordEncoder. No comprueban el formulario de registro.
- En el momento de la intervención seguían sin pruebas automatizadas las reservas, la disponibilidad y la lista de deseos. Las pruebas de reservas y disponibilidad se incorporaron después (PR #47).

#### Interpretación y decisión final

Las pruebas confirman que la nueva expresión mantiene los correos válidos, rechaza los inválidos y responde en un tiempo acotado ante la entrada maliciosa.

Tras el primer cambio, SonarQube detectó un problema de fiabilidad en la expresión (java:S5998). Se corrigió haciendo posesivo el grupo repetido y las mismas 17 pruebas se volvieron a superar.

Se mantendrán las pruebas incorporadas. Las incidencias de mantenibilidad detectadas en UserServiceTest se registran como deuda en INC-11.

#### Documentación y evidencias

- [Verificación antes de refactorizar](../evidences/s9/verify_antes_refactorizacion.png).
- [Verificación después de refactorizar](../evidences/s9/verify_despues_refactorizacion.png).
- [Plan de Calidad — Comparación de S9](../quality/QUALITY_PLAN.md).
- [Registro de incidencias de calidad](../quality/QUALITY_ISSUES.md).
- [AI-03 — Intervención de mantenimiento](../ai/AI-03-hito-mantenimiento-calidad.md).

---

## 11. Pendientes y evolución del plan

| Pendiente / mejora | Motivo | Prioridad | Responsable | Estado |
|---|---|---|---|---|
| Implementar pruebas unitarias de PropertyService | Verificar las validaciones de HU-04 | Alta | Equipo Nexova | Realizado |
| Ejecutar pruebas con Maven | Garantizar una ejecución reproducible | Alta | Equipo Nexova | Realizado |
| Demostración verde-rojo-verde | Comprobar la capacidad de detección de errores | Alta | Equipo Nexova | Realizada sobre datos de prueba |
| Revisar calidad de las pruebas JUnit | Detectar pruebas débiles o frágiles | Alta | Equipo Nexova | Realizado (apartado 7) |
| Analizar cobertura con JaCoCo en S7 | Identificar comportamientos relevantes sin probar | Media | Equipo Nexova | Realizado |
| Analizar calidad con Sonar en S8 | Detectar nuevas necesidades de pruebas | Media | Equipo Nexova | Realizado |
| Incorporar pruebas de regresión de INC-01 | Proteger la búsqueda de inmuebles | Alta | Hugo Fernández Blanco | Realizado |
| Verificar INC-01 antes y después de refactorizar | Comprobar la ausencia de regresiones detectadas | Alta | Hugo Fernández Blanco | Realizado |
| Mejorar la cobertura global de condiciones | Proteger alternativas de ejecución relevantes | Media | Equipo Nexova | Realizado (63,3 %) |
| Ampliar las pruebas de controladores | Proteger comportamientos web relevantes | Media | Anaís Chiquito Patiño | Realizado en reservas y lista de deseos |
| Incorporar pruebas de integración de disponibilidad | Verificar las consultas reales de disponibilidad y sus intervalos | Media | Por asignar | Pendiente |
| Verificar main después de integrar los cambios de S8 | Garantizar la estabilidad de la versión integrada | Alta | Equipo Nexova | Realizado |
| Incorporar pruebas de regresión de INC-09 | Proteger la validación del correo electrónico | Alta | Irene Caraballo Jerez | Realizado |
| Verificar INC-09 antes y después de refactorizar | Comprobar la ausencia de regresiones detectadas | Alta | Pablo Ahijón Hormigos | Realizado |
| Corregir la prueba de publicación con error (CP-24) | Recuperar un build sin errores | Alta | Pablo Ahijón Hormigos | Realizado (INC-10) |
| Tratar las incidencias de UserServiceTest (INC-11) | Mejorar la mantenibilidad de las pruebas | Baja | Por asignar | Reglas desactivadas en el servidor |
| Ampliar las pruebas de reservas, disponibilidad y lista de deseos | Proteger funcionalidades sin pruebas automatizadas | Media | Ronald Denis Pilataxi Lema e Irene Caraballo Jerez | Realizado |
| Verificar main después de integrar los cambios de S9 | Garantizar la estabilidad de la versión final | Alta | Equipo Nexova | Realizado |
| Ampliar las pruebas de los controladores de reservas y lista de deseos | Superar el 75 % de cobertura del código nuevo | Alta | Anaís Chiquito Patiño | Realizado (PR #52) |
| Verificar la separación de publicar y buscar (INC-16) | Comprobar que el cambio de las plantillas no altera la publicación | Alta | Anaís Chiquito Patiño | Realizado (PR #55) |
| Repetir la verificación en un entorno limpio | Comprobar que el proyecto funciona fuera de los ordenadores de los integrantes | Alta | Pablo Ahijón Hormigos | Realizado en la auditoría final (S10) |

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

- **Principales comportamientos protegidos:** Publicación de inmuebles, separación entre publicar y buscar, validación de campos obligatorios, validación de fechas de búsqueda, filtros, disponibilidad, gestión de errores de búsqueda y de publicación, validación del correo electrónico en el registro, reservas, pagos, cancelaciones con reembolso y lista de deseos.
- **Pruebas automatizadas ejecutadas:** 96.
- **Pruebas incorporadas durante S8:** 9.
- **Pruebas incorporadas durante S9:** 17.
- **Pruebas de reservas y disponibilidad incorporadas tras S9:** 19.
- **Pruebas de cancelación y favoritos incorporadas antes de la auditoría final:** 18.
- **Pruebas de los controladores incorporadas antes de la auditoría final:** 22.
- **Cobertura global en SonarQube:** 72,9 % (líneas 76,8 %, condiciones 63,3 %).
- **Cobertura del código nuevo:** 81,1 %, por encima del 75 % exigido por el Quality Gate.
- **Resultado de la última verificación:** BUILD SUCCESS, sin fallos, errores ni pruebas omitidas.
- **Carencias actuales:** Cobertura baja en AvailabilityController, UserController y NexovaUserDetailsService, y ausencia de pruebas de integración de la disponibilidad con persistencia real.
- **Verificación en entorno limpio:** Realizada en la auditoría final (S10) sobre un clon nuevo de main, con las 96 pruebas superadas.
- **Próxima prioridad de pruebas:** Pruebas de integración de la disponibilidad y de los controladores con menos cobertura.
- **Estado general:** Completado para la entrega. Las 96 pruebas se superan y la deuda de pruebas restante está identificada en el apartado 11.

La evolución de las métricas de calidad se documenta en el [Plan de Calidad](../quality/QUALITY_PLAN.md).

Las pruebas específicas de las intervenciones de mantenimiento sobre INC-01 e INC-09 se relacionan con la [ficha AI-03](../ai/AI-03-hito-mantenimiento-calidad.md).
