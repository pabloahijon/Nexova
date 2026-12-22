# Modelo de Nexova

Este documento recoge el modelo de dominio, la arquitectura por capas y los estados de una reserva, tal y como están implementados en `main`. Los diagramas usan Mermaid y GitHub los muestra directamente.

## 1. Modelo de dominio

```mermaid
classDiagram
    direction LR

    class User {
        Long id
        String name
        String email
        String password
        Role role
    }

    class Property {
        Long id
        String title
        String city
        String type
        String description
        BigDecimal pricePerNight
        Integer maxGuests
        boolean instantBooking
        String imageUrl
        CancellationPolicy cancellationPolicy
        Set~Amenity~ amenities
    }

    class AvailabilityPeriod {
        Long id
        LocalDate startDate
        LocalDate endDate
        String reason
    }

    class Reservation {
        Long id
        LocalDate checkIn
        LocalDate checkOut
        int guests
        BigDecimal totalPrice
        ReservationStatus status
        boolean paid
        PaymentMethod paymentMethod
        BigDecimal refundAmount
        LocalDateTime createdAt
    }

    class Favorite {
        Long id
    }

    class Role {
        <<enumeration>>
        TENANT
        OWNER
    }

    class CancellationPolicy {
        <<enumeration>>
        FLEXIBLE
        MODERATE
        STRICT
        refundPercentage(daysBefore)
    }

    class ReservationStatus {
        <<enumeration>>
        PENDING
        CONFIRMED
        REJECTED
        CANCELLED
    }

    class PaymentMethod {
        <<enumeration>>
        CREDIT_CARD
        DEBIT_CARD
        PAYPAL
    }

    class Amenity {
        <<enumeration>>
        WIFI
        KITCHEN
        AIR_CONDITIONING
        HEATING
        WASHER
        TV
        PARKING
        POOL
        PETS_ALLOWED
    }

    Property "0..*" --> "0..1" User : owner
    AvailabilityPeriod "0..*" --> "1" Property : property
    Reservation "0..*" --> "1" Property : property
    Reservation "0..*" --> "1" User : tenant
    Favorite "0..*" --> "1" User : user
    Favorite "0..*" --> "1" Property : property

    User ..> Role
    Property ..> CancellationPolicy
    Property ..> Amenity
    Reservation ..> ReservationStatus
    Reservation ..> PaymentMethod
```

### Entidades

| Entidad | Tabla | Qué representa |
|---|---|---|
| `User` | `users` | Usuario registrado. El correo es único y obligatorio, la contraseña se guarda cifrada y el rol es `TENANT` u `OWNER` |
| `Property` | `property` | Inmueble publicado por un propietario. Los servicios se guardan en la tabla `property_amenities` |
| `AvailabilityPeriod` | `availability_periods` | Periodo en el que el propietario bloquea su inmueble |
| `Reservation` | `reservations` | Reserva de un inquilino sobre un inmueble, con su estado, pago y reembolso |
| `Favorite` | `favorites` | Inmueble guardado como favorito por un usuario |

### Relaciones

| Relación | Cardinalidad | Implementación |
|---|---|---|
| Un inmueble tiene un propietario | `Property` 0..* → 0..1 `User` | `@ManyToOne` en `Property.owner`. Es opcional porque en la HU-04 todavía no había usuarios. Desde el Sprint 3 todos los inmuebles se publican con propietario |
| Un inmueble tiene periodos bloqueados | `AvailabilityPeriod` 0..* → 1 `Property` | `@ManyToOne(optional = false)` |
| Una reserva es de un inmueble | `Reservation` 0..* → 1 `Property` | `@ManyToOne(optional = false)` |
| Una reserva es de un inquilino | `Reservation` 0..* → 1 `User` | `@ManyToOne(optional = false)` en `Reservation.tenant` |
| Un favorito une un usuario y un inmueble | `Favorite` 0..* → 1 `User` y 1 `Property` | Dos `@ManyToOne` y restricción única sobre `user_id` y `property_id`, para que no se repita |

Todas las relaciones se navegan desde el lado "muchos". Ninguna entidad tiene colecciones de otras entidades: las consultas se hacen desde los repositorios.

## 2. Arquitectura por capas

```mermaid
flowchart LR
    V[Vistas Thymeleaf<br/>templates] --> C[Controladores<br/>web]
    C --> S[Servicios<br/>service]
    S --> R[Repositorios<br/>repository]
    R --> E[Entidades<br/>domain]
    E --> DB[(H2 en memoria)]
    SEC[SecurityConfig<br/>config] -. protege .-> C
```

| Capa | Paquete | Responsabilidad |
|---|---|---|
| Vista | `templates` | Páginas HTML con Thymeleaf |
| Controlador | `web` | Recibir peticiones, llamar al servicio y elegir la vista. Sin reglas de negocio |
| Servicio | `service` | Validaciones y reglas de negocio |
| Repositorio | `repository` | Acceso a datos con Spring Data JPA |
| Dominio | `domain` | Entidades JPA y enumerados |
| Configuración | `config` | Seguridad, roles y cifrado de contraseñas |

## 3. Estados de una reserva

```mermaid
stateDiagram-v2
    [*] --> CONFIRMED : reserva con reserva inmediata
    [*] --> PENDING : reserva sin reserva inmediata
    PENDING --> CONFIRMED : el propietario acepta
    PENDING --> REJECTED : el propietario rechaza
    PENDING --> CANCELLED : el inquilino cancela
    CONFIRMED --> CANCELLED : el inquilino cancela
    REJECTED --> [*]
    CANCELLED --> [*]
```

- Solo se puede pagar una reserva `CONFIRMED` que no esté pagada. El pago es simulado: se guarda el método, no los datos de la tarjeta.
- Solo se puede cancelar antes de la fecha de entrada. Si la reserva estaba pagada, el reembolso lo calcula `CancellationPolicy` según los días que faltan.
- Las reservas `PENDING` y `CONFIRMED` ocupan las fechas del inmueble. Una reserva nueva no puede solaparse con ellas ni con un periodo bloqueado.

## Documentación relacionada

- [Decisiones técnicas](../decisions/README.md)
- [Base técnica](../technical/README.md)
- [README principal](../../README.md), apartado "Arquitectura y persistencia"
