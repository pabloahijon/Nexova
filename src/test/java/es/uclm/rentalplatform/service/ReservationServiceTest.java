package es.uclm.rentalplatform.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.Reservation;
import es.uclm.rentalplatform.domain.ReservationStatus;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.AvailabilityPeriodRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;
import es.uclm.rentalplatform.repository.ReservationRepository;
import es.uclm.rentalplatform.repository.UserRepository;

class ReservationServiceTest {

    private final ReservationRepository reservations = mock(ReservationRepository.class);
    private final PropertyRepository properties = mock(PropertyRepository.class);
    private final UserRepository users = mock(UserRepository.class);
    private final AvailabilityPeriodRepository availability = mock(AvailabilityPeriodRepository.class);
    private final ReservationService service =
            new ReservationService(reservations, properties, users, availability);

    @Test
    void crearReservaPendienteCalculandoElPrecioPorNoches() {
        Property piso = new Property("Piso", "Madrid", "PISO", null);
        piso.setPricePerNight(new BigDecimal("50"));
        piso.setMaxGuests(2);
        when(users.findByEmail("ana@test.es")).thenReturn(Optional.of(mock(User.class)));
        when(properties.findById(1L)).thenReturn(Optional.of(piso));
        when(reservations.save(any(Reservation.class))).thenAnswer(i -> i.getArgument(0));
        LocalDate entrada = LocalDate.now().plusDays(1);

        Reservation r = service.create(1L, "ana@test.es", entrada, entrada.plusDays(3), 2);

        assertEquals(new BigDecimal("150"), r.getTotalPrice());
        assertEquals(ReservationStatus.PENDING, r.getStatus());
    }

    @Test
void rechazarReservaConDemasiadosHuespedes() {
    Property piso = new Property("Piso", "Madrid", "PISO", null);
    piso.setMaxGuests(2);
    piso.setPricePerNight(new BigDecimal("50"));
    when(users.findByEmail("ana@test.es")).thenReturn(Optional.of(mock(User.class)));
    when(properties.findById(1L)).thenReturn(Optional.of(piso));
    LocalDate entrada = LocalDate.now().plusDays(1);

    IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
            () -> service.create(1L, "ana@test.es", entrada, entrada.plusDays(3), 3));

    assertEquals("El alojamiento admite como máximo 2 huéspedes.", error.getMessage());
    verify(reservations, never()).save(any(Reservation.class));
}
}