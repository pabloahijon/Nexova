package es.uclm.rentalplatform.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import es.uclm.rentalplatform.domain.PaymentMethod;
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
    
    private Property piso() {
    Property p = new Property("Piso", "Madrid", "PISO", null);
    p.setPricePerNight(new BigDecimal("50"));
    p.setMaxGuests(2);
    return p;
    }

    private void prepararReserva(Property p) {
    when(users.findByEmail("ana@test.es")).thenReturn(Optional.of(mock(User.class)));
    when(properties.findById(1L)).thenReturn(Optional.of(p));
    }

    private Reservation reservaDeAna(ReservationStatus estado) {
    User ana = mock(User.class);
    when(ana.getEmail()).thenReturn("ana@test.es");
    LocalDate in = LocalDate.now().plusDays(5);
    Reservation r = new Reservation(piso(), ana, in, in.plusDays(2), 2, new BigDecimal("100"), estado);
    when(reservations.findById(5L)).thenReturn(Optional.of(r));
    when(reservations.save(any(Reservation.class))).thenAnswer(i -> i.getArgument(0));
    return r;
    }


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

@ParameterizedTest
@CsvSource({"1,,2", ",3,2", "-1,2,2", "2,2,2", "1,3,0", "1,3,3"})
void rechazarDatosInvalidosAlCrear(Integer entrada, Integer salida, Integer huespedes) {
    prepararReserva(piso());
    LocalDate in = entrada == null ? null : LocalDate.now().plusDays(entrada);
    LocalDate out = salida == null ? null : LocalDate.now().plusDays(salida);

    assertThrows(IllegalArgumentException.class,
            () -> service.create(1L, "ana@test.es", in, out, huespedes));
    verify(reservations, never()).save(any(Reservation.class));
}

@Test
void rechazarFechasBloqueadasOReservadas() {
    prepararReserva(piso());
    LocalDate in = LocalDate.now().plusDays(1);
    when(availability.existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(
            anyLong(), any(LocalDate.class), any(LocalDate.class))).thenReturn(true);
    assertThrows(IllegalArgumentException.class,
            () -> service.create(1L, "ana@test.es", in, in.plusDays(2), 2));

    when(availability.existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(
            anyLong(), any(LocalDate.class), any(LocalDate.class))).thenReturn(false);
    when(reservations.existsByPropertyIdAndStatusInAndCheckInLessThanAndCheckOutGreaterThan(
            anyLong(), anyList(), any(LocalDate.class), any(LocalDate.class))).thenReturn(true);
    assertThrows(IllegalArgumentException.class,
            () -> service.create(1L, "ana@test.es", in, in.plusDays(2), 2));
}

@Test
void reservaInstantaneaQuedaConfirmada() {
    Property p = piso();
    p.setInstantBooking(true);
    prepararReserva(p);
    when(reservations.save(any(Reservation.class))).thenAnswer(i -> i.getArgument(0));
    LocalDate in = LocalDate.now().plusDays(1);

    assertEquals(ReservationStatus.CONFIRMED,
            service.create(1L, "ana@test.es", in, in.plusDays(1), 1).getStatus());
}

@Test
void pagarReservaConfirmadaSoloUnaVez() {
    reservaDeAna(ReservationStatus.CONFIRMED);

    assertTrue(service.pay(5L, "ana@test.es", PaymentMethod.values()[0]).isPaid());
    assertThrows(IllegalArgumentException.class,
            () -> service.pay(5L, "ana@test.es", PaymentMethod.values()[0]));
}

@Test
void cancelarReservaPendienteSinPagoNoReembolsa() {
    reservaDeAna(ReservationStatus.PENDING);

    Reservation r = service.cancel(5L, "ana@test.es");

    assertEquals(ReservationStatus.CANCELLED, r.getStatus());
    assertEquals(0, BigDecimal.ZERO.compareTo(r.getRefundAmount()));
}
}
