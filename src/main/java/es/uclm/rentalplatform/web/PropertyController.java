package es.uclm.rentalplatform.web;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import es.uclm.rentalplatform.domain.Amenity;
import es.uclm.rentalplatform.domain.CancellationPolicy;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.service.PropertySearch;
import es.uclm.rentalplatform.service.PropertyService;
import es.uclm.rentalplatform.service.UserService;
import es.uclm.rentalplatform.service.WishlistService;

@Controller
public class PropertyController {

    private static final String PROPERTIES_ATTRIBUTE = "properties";
    private static final String PROPERTIES_VIEW = "properties";

    private final PropertyService propertyService;
    private final UserService userService;
    private final WishlistService wishlistService;

    public PropertyController(PropertyService propertyService, UserService userService,
            WishlistService wishlistService) {
        this.propertyService = propertyService;
        this.userService = userService;
        this.wishlistService = wishlistService;
    }

    /** El propietario y el id nunca se aceptan desde el formulario. */
    @InitBinder("property")
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("id", "owner", "owner.*");
    }

    @GetMapping("/properties")
    public String listProperties(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
            @RequestParam(required = false) Integer guests,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Boolean instantBooking,
            @RequestParam(required = false) List<Amenity> amenities,
            Model model) {

        Set<Amenity> selected = (amenities == null || amenities.isEmpty())
                ? EnumSet.noneOf(Amenity.class) : EnumSet.copyOf(amenities);
        boolean instantOnly = Boolean.TRUE.equals(instantBooking);

        Map<String, Object> filters = new LinkedHashMap<>();
        filters.put("city", city);
        filters.put("type", type);
        filters.put("checkIn", checkIn);
        filters.put("checkOut", checkOut);
        filters.put("guests", guests);
        filters.put("minPrice", minPrice);
        filters.put("maxPrice", maxPrice);
        filters.put("instant", instantOnly);

        populateFormOptions(model, filters, selected);
        model.addAttribute("property", new Property());
        try {
            model.addAttribute(PROPERTIES_ATTRIBUTE, propertyService.search(
                    new PropertySearch(city, type, checkIn, checkOut, guests, minPrice, maxPrice, instantOnly, selected)));
        } catch (IllegalArgumentException exception) {
            model.addAttribute("searchError", exception.getMessage());
            model.addAttribute(PROPERTIES_ATTRIBUTE, propertyService.findAll());
        }
        return PROPERTIES_VIEW;
    }

    @GetMapping("/properties/{id}")
    public String viewPropertyDetail(@PathVariable Long id, Principal principal, Model model) {
        Property property = propertyService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Inmueble no encontrado"));
        model.addAttribute("property", property);
        model.addAttribute("favorite",
                principal != null && wishlistService.isFavorite(principal.getName(), id));
        return "property-detail";
    }

    @PostMapping("/properties")
    public String createProperty(@ModelAttribute("property") Property property, Principal principal, Model model) {
        try {
            if (principal != null) {
                User owner = userService.findByEmail(principal.getName()).orElse(null);
                propertyService.publish(property, owner);
            } else {
                propertyService.save(property);
            }
        } catch (IllegalArgumentException exception) {
            model.addAttribute("publicationError", exception.getMessage());
            populateFormOptions(model, emptyFilters(), EnumSet.noneOf(Amenity.class));
            model.addAttribute(PROPERTIES_ATTRIBUTE, propertyService.findAll());
            return PROPERTIES_VIEW;
        }
        return "redirect:/properties";
    }

    @GetMapping("/owner/properties")
    public String ownerProperties(Principal principal, Model model) {
        model.addAttribute(PROPERTIES_ATTRIBUTE, propertyService.findByOwnerEmail(principal.getName()));
        return "owner-properties";
    }

    private Map<String, Object> emptyFilters() {
        Map<String, Object> filters = new LinkedHashMap<>();
        for (String key : List.of("city", "type", "checkIn", "checkOut", "guests", "minPrice", "maxPrice")) {
            filters.put(key, null);
        }
        filters.put("instant", false);
        return filters;
    }

    private void populateFormOptions(Model model, Map<String, Object> filters, Set<Amenity> selected) {
        model.addAttribute("filters", filters);
        model.addAttribute("selectedAmenities", selected);
        model.addAttribute("amenityOptions", Amenity.values());
        model.addAttribute("policyOptions", CancellationPolicy.values());
    }
}
