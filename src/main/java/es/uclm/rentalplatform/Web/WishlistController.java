package es.uclm.rentalplatform.Web;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import es.uclm.rentalplatform.service.WishlistService;

@Controller
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @GetMapping("/wishlist")
    public String wishlist(Principal principal, Model model) {
        model.addAttribute("favorites", wishlistService.findByUser(principal.getName()));
        return "wishlist";
    }

    @PostMapping("/wishlist/{propertyId}/toggle")
    public String toggle(@PathVariable Long propertyId, Principal principal, RedirectAttributes redirect) {
        try {
            boolean added = wishlistService.toggle(principal.getName(), propertyId);
            redirect.addFlashAttribute("success", added ? "Añadido a tus favoritos." : "Quitado de tus favoritos.");
        } catch (IllegalArgumentException exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/properties/" + propertyId;
    }

    @PostMapping("/wishlist/{propertyId}/remove")
    public String remove(@PathVariable Long propertyId, Principal principal) {
        wishlistService.remove(principal.getName(), propertyId);
        return "redirect:/wishlist";
    }
}
