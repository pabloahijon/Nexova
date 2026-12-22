package es.uclm.rentalplatform.web;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import es.uclm.rentalplatform.domain.PaymentMethod;
import es.uclm.rentalplatform.domain.Reservation;
import es.uclm.rentalplatform.domain.ReservationStatus;
import es.uclm.rentalplatform.service.ReservationService;

@Controller
public class ReservationController {

    private static final String SUCCESS = "success";
    private static final String ERROR = "error";
    private static final String REDIRECT_RESERVATIONS = "redirect:/reservations";
    private static final String RESERVATIONS_ATTRIBUTE = "reservations";
    private static final String RESERVATIONS_VIEW = "reservations";

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/properties/{id}/reserve")
    public String reserve(@PathVariable Long id,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
            @RequestParam(required = false) Integer guests,
            Principal principal, RedirectAttributes redirect) {
        try {
            Reservation reservation = reservationService.create(id, principal.getName(), checkIn, checkOut, guests);
            if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
                redirect.addFlashAttribute(SUCCESS, "Reserva confirmada. Ya puedes pagarla.");
            } else {
                redirect.addFlashAttribute(SUCCESS,
                        "Solicitud enviada. El propietario debe confirmarla antes de que puedas pagar.");
            }
            return REDIRECT_RESERVATIONS;
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute(ERROR, exception.getMessage());
            return "redirect:/properties/" + id;
        }
    }

    @GetMapping("/reservations")
    public String myReservations(Principal principal, Model model) {
        model.addAttribute(RESERVATIONS_ATTRIBUTE, reservationService.findByTenant(principal.getName()));
        return RESERVATIONS_VIEW;
    }

    @PostMapping("/reservations/{id}/cancel")
    public String cancel(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        try {
            Reservation reservation = reservationService.cancel(id, principal.getName());
            String refund = reservation.getRefundAmount() == null ? "0.00" : reservation.getRefundAmount().toPlainString();
            redirect.addFlashAttribute(SUCCESS, "Reserva cancelada. Reembolso: " + refund + " €.");
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute(ERROR, exception.getMessage());
        }
        return REDIRECT_RESERVATIONS;
    }

    @GetMapping("/reservations/{id}/payment")
    public String paymentForm(@PathVariable Long id, Principal principal, Model model, RedirectAttributes redirect) {
        try {
            Reservation reservation = reservationService.getForTenant(id, principal.getName());
            if (reservation.getStatus() != ReservationStatus.CONFIRMED || reservation.isPaid()) {
                redirect.addFlashAttribute(ERROR, "Esta reserva no está pendiente de pago.");
                return REDIRECT_RESERVATIONS;
            }
            model.addAttribute("reservation", reservation);
            model.addAttribute("methods", PaymentMethod.values());
            return "payment";
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute(ERROR, exception.getMessage());
            return REDIRECT_RESERVATIONS;
        }
    }

    @PostMapping("/reservations/{id}/payment")
    public String pay(@PathVariable Long id, @RequestParam(required = false) PaymentMethod method,
            Principal principal, RedirectAttributes redirect) {
        try {
            reservationService.pay(id, principal.getName(), method);
            redirect.addFlashAttribute(SUCCESS, "Pago realizado correctamente.");
            return REDIRECT_RESERVATIONS;
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute(ERROR, exception.getMessage());
            return "redirect:/reservations/" + id + "/payment";
        }
    }

    @GetMapping("/owner/reservations")
    public String ownerReservations(Principal principal, Model model) {
        model.addAttribute(RESERVATIONS_ATTRIBUTE, reservationService.findByOwner(principal.getName()));
        return "owner-reservations";
    }

    @PostMapping("/owner/reservations/{id}/confirm")
    public String confirm(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        return decide(redirect, "Reserva confirmada.",
                () -> reservationService.confirm(id, principal.getName()));
    }

    @PostMapping("/owner/reservations/{id}/reject")
    public String reject(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        return decide(redirect, "Reserva rechazada.",
                () -> reservationService.reject(id, principal.getName()));
    }

    private String decide(RedirectAttributes redirect, String successMessage, Runnable action) {
        try {
            action.run();
            redirect.addFlashAttribute(SUCCESS, successMessage);
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute(ERROR, exception.getMessage());
        }
        return "redirect:/owner/reservations";
    }
}
