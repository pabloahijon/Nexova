package es.uclm.rentalplatform.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.security.Principal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import es.uclm.rentalplatform.domain.Favorite;
import es.uclm.rentalplatform.service.WishlistService;

class WishlistControllerTest {

    private static final String EMAIL = "ana@test.es";
    private static final Long PROPERTY_ID = 1L;
    private static final String REDIRECT_PROPERTY = "redirect:/properties/1";

    private final WishlistService service = mock(WishlistService.class);
    private final WishlistController controller = new WishlistController(service);
    private final Principal principal = mock(Principal.class);
    private final RedirectAttributesModelMap redirect = new RedirectAttributesModelMap();

    WishlistControllerTest() {
        when(principal.getName()).thenReturn(EMAIL);
    }

    @Test
    void mostrarFavoritosDelUsuario() {
        List<Favorite> favoritos = List.of(mock(Favorite.class));
        when(service.findByUser(EMAIL)).thenReturn(favoritos);
        ExtendedModelMap model = new ExtendedModelMap();

        assertEquals("wishlist", controller.wishlist(principal, model), "Vista de favoritos");
        assertSame(favoritos, model.getAttribute("favorites"), "Deben mostrarse los favoritos del usuario");
    }

    @Test
    void anadirFavoritoMuestraConfirmacion() {
        when(service.toggle(EMAIL, PROPERTY_ID)).thenReturn(true);

        assertEquals(REDIRECT_PROPERTY, controller.toggle(PROPERTY_ID, principal, redirect), "Vuelve al inmueble");
        assertEquals("Añadido a tus favoritos.", redirect.getFlashAttributes().get("success"),
                "Mensaje al añadir");
    }

    @Test
    void quitarFavoritoMuestraConfirmacion() {
        when(service.toggle(EMAIL, PROPERTY_ID)).thenReturn(false);

        assertEquals(REDIRECT_PROPERTY, controller.toggle(PROPERTY_ID, principal, redirect), "Vuelve al inmueble");
        assertEquals("Quitado de tus favoritos.", redirect.getFlashAttributes().get("success"),
                "Mensaje al quitar");
    }

    @Test
    void marcarFavoritoInexistenteMuestraError() {
        when(service.toggle(EMAIL, PROPERTY_ID)).thenThrow(new IllegalArgumentException("Alojamiento no encontrado."));

        assertEquals(REDIRECT_PROPERTY, controller.toggle(PROPERTY_ID, principal, redirect), "Vuelve al inmueble");
        assertEquals("Alojamiento no encontrado.", redirect.getFlashAttributes().get("error"),
                "Debe mostrarse el error del servicio");
    }

    @Test
    void eliminarFavoritoDesdeLaLista() {
        assertEquals("redirect:/wishlist", controller.remove(PROPERTY_ID, principal), "Vuelve a la lista");
        verify(service).remove(EMAIL, PROPERTY_ID);
    }
}
