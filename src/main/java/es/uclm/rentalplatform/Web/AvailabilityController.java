package es.uclm.rentalplatform.Web;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import es.uclm.rentalplatform.service.AvailabilityService;

@Controller
@RequestMapping("/owner/properties/{propertyId}/availability")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @GetMapping
    public String view(@PathVariable Long propertyId, Principal principal, Model model, RedirectAttributes redirect) {
        try {
            model.addAttribute("property", availabilityService.getOwnedProperty(propertyId, principal.getName()));
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/owner/properties";
        }
        model.addAttribute("periods", availabilityService.findByProperty(propertyId));
        model.addAttribute("today", LocalDate.now());
        return "owner-availability";
    }

    @PostMapping
    public String block(@PathVariable Long propertyId, Principal principal,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String reason, RedirectAttributes redirect) {
        try {
            availabilityService.block(propertyId, principal.getName(), startDate, endDate, reason);
            redirect.addFlashAttribute("success", "Periodo bloqueado correctamente.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/owner/properties/" + propertyId + "/availability";
    }

    @PostMapping("/{periodId}/delete")
    public String unblock(@PathVariable Long propertyId, @PathVariable Long periodId, Principal principal,
            RedirectAttributes redirect) {
        try {
            availabilityService.unblock(propertyId, periodId, principal.getName());
            redirect.addFlashAttribute("success", "Periodo desbloqueado: esas fechas vuelven a estar disponibles.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/owner/properties/" + propertyId + "/availability";
    }
}
