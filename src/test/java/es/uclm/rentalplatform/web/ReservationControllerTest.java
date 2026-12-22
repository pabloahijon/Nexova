package es.uclm.rentalplatform.web;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import es.uclm.rentalplatform.domain.PaymentMethod;
import es.uclm.rentalplatform.domain.Reservation;
import es.uclm.rentalplatform.domain.ReservationStatus;
import es.uclm.rentalplatform.service.ReservationService;

class ReservationControllerTest {

    private static final String EMAIL = "ana@test.es";
    private static final Long ID = 1L;
    private static final String REDIRECT_RESERVATIONS = "redirect:/reservations";
    private static final String REDIRECT_OWNER = "redirect:/owner/reservations";

    private final ReservationService service = mock(ReservationService.class);
    private final ReservationController controller = new ReservationController(service);
    private final Principal principal = mock(Principal.class);
    private final Reservation reservation = mock(Reservation.class);
    private final RedirectAttributesModelMap redirect = new RedirectAttributesModelMap();
    private final ExtendedModelMap model = new ExtendedModelMap();

    private final LocalDate checkIn = LocalDate.now().plusDays(10);
    private final LocalDate checkOut = LocalDate.now().plusDays(12);

    ReservationControllerTest() {
        when(principal.getName()).thenReturn(EMAIL);
    }

    private Object success() {
        return redirect.getFlashAttributes().get("success");
    }

    private Object error() {
        return redirect.getFlashAttributes().get("error");
    }

    @Test
    void reservarConReservaInstantaneaQuedaConfirmada() {
        when(service.create(ID, EMAIL, checkIn, checkOut, 2)).thenReturn(reservation);
        when(reservation.getStatus()).thenReturn(ReservationStatus.CONFIRMED);

        String view = controller.reserve(ID, checkIn, checkOut, 2, principal, redirect);

        assertEquals(REDIRECT_RESERVATIONS, view, "Debe redirigir a las reservas del inquilino");
        assertEquals("Reserva confirmada. Ya puedes pagarla.", success(), "Mensaje de reserva confirmada");
    }

    @Test
    void reservarSinReservaInstantaneaQuedaPendiente() {
        when(service.create(ID, EMAIL, checkIn, checkOut, 2)).thenReturn(reservation);
        when(reservation.getStatus()).thenReturn(ReservationStatus.PENDING);

        String view = controller.reserve(ID, checkIn, checkOut, 2, principal, redirect);

        assertEquals(REDIRECT_RESERVATIONS, view, "Debe redirigir a las reservas del inquilino");
        assertEquals("Solicitud enviada. El propietario debe confirmarla antes de que puedas pagar.", success(),
                "Mensaje de solicitud pendiente");
    }

    @Test
    void reservarConDatosInvalidosVuelveAlInmueble() {
        when(service.create(ID, EMAIL, checkIn, checkOut, 9))
                .thenThrow(new IllegalArgumentException("Capacidad superada."));

        String view = controller.reserve(ID, checkIn, checkOut, 9, principal, redirect);

        assertEquals("redirect:/properties/1", view, "Debe volver a la ficha del inmueble");
        assertEquals("Capacidad superada.", error(), "Debe mostrarse el error del servicio");
    }

    @Test
    void mostrarReservasDelInquilino() {
        List<Reservation> reservas = List.of(reservation);
        when(service.findByTenant(EMAIL)).thenReturn(reservas);

        assertEquals("reservations", controller.myReservations(principal, model), "Vista de reservas");
        assertSame(reservas, model.getAttribute("reservations"), "Deben mostrarse las reservas del inquilino");
    }

    @Test
    void cancelarReservaMuestraElReembolso() {
        when(service.cancel(ID, EMAIL)).thenReturn(reservation);
        when(reservation.getRefundAmount()).thenReturn(new BigDecimal("120.00"));

        assertEquals(REDIRECT_RESERVATIONS, controller.cancel(ID, principal, redirect), "Redirección tras cancelar");
        assertEquals("Reserva cancelada. Reembolso: 120.00 €.", success(), "Mensaje con el reembolso");
    }

    @Test
    void cancelarReservaSinReembolsoMuestraCero() {
        when(service.cancel(ID, EMAIL)).thenReturn(reservation);
        when(reservation.getRefundAmount()).thenReturn(null);

        controller.cancel(ID, principal, redirect);

        assertEquals("Reserva cancelada. Reembolso: 0.00 €.", success(), "Sin reembolso debe mostrarse 0.00");
    }

    @Test
    void cancelarReservaAjenaMuestraError() {
        when(service.cancel(ID, EMAIL)).thenThrow(new IllegalArgumentException("Reserva no encontrada."));

        assertEquals(REDIRECT_RESERVATIONS, controller.cancel(ID, principal, redirect), "Redirección tras el error");
        assertEquals("Reserva no encontrada.", error(), "Debe mostrarse el error del servicio");
    }

    @Test
    void mostrarFormularioDePagoDeReservaConfirmada() {
        when(service.getForTenant(ID, EMAIL)).thenReturn(reservation);
        when(reservation.getStatus()).thenReturn(ReservationStatus.CONFIRMED);
        when(reservation.isPaid()).thenReturn(false);

        assertEquals("payment", controller.paymentForm(ID, principal, model, redirect), "Vista de pago");
        assertSame(reservation, model.getAttribute("reservation"), "Debe mostrarse la reserva");
        assertArrayEquals(PaymentMethod.values(), (Object[]) model.getAttribute("methods"),
                "Deben ofrecerse todos los métodos de pago");
    }

    @Test
    void rechazarFormularioDePagoDeReservaPendiente() {
        when(service.getForTenant(ID, EMAIL)).thenReturn(reservation);
        when(reservation.getStatus()).thenReturn(ReservationStatus.PENDING);

        assertEquals(REDIRECT_RESERVATIONS, controller.paymentForm(ID, principal, model, redirect),
                "Debe volver a las reservas");
        assertEquals("Esta reserva no está pendiente de pago.", error(), "Mensaje de reserva no pagable");
    }

    @Test
    void rechazarFormularioDePagoDeReservaYaPagada() {
        when(service.getForTenant(ID, EMAIL)).thenReturn(reservation);
        when(reservation.getStatus()).thenReturn(ReservationStatus.CONFIRMED);
        when(reservation.isPaid()).thenReturn(true);

        assertEquals(REDIRECT_RESERVATIONS, controller.paymentForm(ID, principal, model, redirect),
                "Debe volver a las reservas");
        assertEquals("Esta reserva no está pendiente de pago.", error(), "Mensaje de reserva ya pagada");
    }

    @Test
    void rechazarFormularioDePagoDeReservaAjena() {
        when(service.getForTenant(ID, EMAIL)).thenThrow(new IllegalArgumentException("Reserva no encontrada."));

        assertEquals(REDIRECT_RESERVATIONS, controller.paymentForm(ID, principal, model, redirect),
                "Debe volver a las reservas");
        assertEquals("Reserva no encontrada.", error(), "Debe mostrarse el error del servicio");
    }

    @Test
    void pagarReservaCorrectamente() {
        assertEquals(REDIRECT_RESERVATIONS, controller.pay(ID, PaymentMethod.values()[0], principal, redirect),
                "Redirección tras el pago");
        verify(service).pay(ID, EMAIL, PaymentMethod.values()[0]);
        assertEquals("Pago realizado correctamente.", success(), "Mensaje de pago correcto");
    }

    @Test
    void pagarSinMetodoVuelveAlFormulario() {
        when(service.pay(ID, EMAIL, null)).thenThrow(new IllegalArgumentException("Selecciona un método de pago."));

        assertEquals("redirect:/reservations/1/payment", controller.pay(ID, null, principal, redirect),
                "Debe volver al formulario de pago");
        assertEquals("Selecciona un método de pago.", error(), "Debe mostrarse el error del servicio");
    }

    @Test
    void mostrarReservasDelPropietario() {
        List<Reservation> reservas = List.of(reservation);
        when(service.findByOwner(EMAIL)).thenReturn(reservas);

        assertEquals("owner-reservations", controller.ownerReservations(principal, model), "Vista del propietario");
        assertSame(reservas, model.getAttribute("reservations"), "Deben mostrarse las reservas recibidas");
    }

    @Test
    void confirmarSolicitudDeReserva() {
        assertEquals(REDIRECT_OWNER, controller.confirm(ID, principal, redirect), "Redirección del propietario");
        verify(service).confirm(ID, EMAIL);
        assertEquals("Reserva confirmada.", success(), "Mensaje de confirmación");
    }

    @Test
    void rechazarSolicitudDeReserva() {
        assertEquals(REDIRECT_OWNER, controller.reject(ID, principal, redirect), "Redirección del propietario");
        verify(service).reject(ID, EMAIL);
        assertEquals("Reserva rechazada.", success(), "Mensaje de rechazo");
    }

    @Test
    void confirmarSolicitudAjenaMuestraError() {
        when(service.confirm(ID, EMAIL)).thenThrow(new IllegalArgumentException("Reserva no encontrada."));

        assertEquals(REDIRECT_OWNER, controller.confirm(ID, principal, redirect), "Redirección del propietario");
        assertEquals("Reserva no encontrada.", error(), "Debe mostrarse el error del servicio");
    }
}
