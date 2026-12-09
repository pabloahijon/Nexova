package es.uclm.rentalplatform.Web;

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
                redirect.addFlashAttribute("success", "Reserva confirmada. Ya puedes pagarla.");
            } else {
                redirect.addFlashAttribute("success",
                        "Solicitud enviada. El propietario debe confirmarla antes de que puedas pagar.");
            }
            return "redirect:/reservations";
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
            return "redirect:/properties/" + id;
        }
    }

    @GetMapping("/reservations")
    public String myReservations(Principal principal, Model model) {
        model.addAttribute("reservations", reservationService.findByTenant(principal.getName()));
        return "reservations";
    }

    @PostMapping("/reservations/{id}/cancel")
    public String cancel(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        try {
            Reservation reservation = reservationService.cancel(id, principal.getName());
            String refund = reservation.getRefundAmount() == null ? "0.00" : reservation.getRefundAmount().toPlainString();
            redirect.addFlashAttribute("success", "Reserva cancelada. Reembolso: " + refund + " €.");
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/reservations";
    }

    @GetMapping("/reservations/{id}/payment")
    public String paymentForm(@PathVariable Long id, Principal principal, Model model, RedirectAttributes redirect) {
        try {
            Reservation reservation = reservationService.getForTenant(id, principal.getName());
            if (reservation.getStatus() != ReservationStatus.CONFIRMED || reservation.isPaid()) {
                redirect.addFlashAttribute("error", "Esta reserva no está pendiente de pago.");
                return "redirect:/reservations";
            }
            model.addAttribute("reservation", reservation);
            model.addAttribute("methods", PaymentMethod.values());
            return "payment";
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
            return "redirect:/reservations";
        }
    }

    @PostMapping("/reservations/{id}/payment")
    public String pay(@PathVariable Long id, @RequestParam(required = false) PaymentMethod method,
            Principal principal, RedirectAttributes redirect) {
        try {
            reservationService.pay(id, principal.getName(), method);
            redirect.addFlashAttribute("success", "Pago realizado correctamente.");
            return "redirect:/reservations";
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
            return "redirect:/reservations/" + id + "/payment";
        }
    }

    @GetMapping("/owner/reservations")
    public String ownerReservations(Principal principal, Model model) {
        model.addAttribute("reservations", reservationService.findByOwner(principal.getName()));
        return "owner-reservations";
    }

    @PostMapping("/owner/reservations/{id}/confirm")
    public String confirm(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        return decide(id, principal, redirect, true);
    }

    @PostMapping("/owner/reservations/{id}/reject")
    public String reject(@PathVariable Long id, Principal principal, RedirectAttributes redirect) {
        return decide(id, principal, redirect, false);
    }

    private String decide(Long id, Principal principal, RedirectAttributes redirect, boolean confirm) {
        try {
            reservationService.decide(id, principal.getName(), confirm);
            redirect.addFlashAttribute("success", confirm ? "Reserva confirmada." : "Reserva rechazada.");
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/owner/reservations";
    }
}
