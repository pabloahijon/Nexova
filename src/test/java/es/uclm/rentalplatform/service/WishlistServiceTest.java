package es.uclm.rentalplatform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import es.uclm.rentalplatform.domain.Favorite;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.Role;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.FavoriteRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;
import es.uclm.rentalplatform.repository.UserRepository;

class WishlistServiceTest {

    private static final String EMAIL = "ana@test.es";
    private static final Long PROPERTY_ID = 1L;

    private final FavoriteRepository favorites = mock(FavoriteRepository.class);
    private final PropertyRepository properties = mock(PropertyRepository.class);
    private final UserRepository users = mock(UserRepository.class);
    private final WishlistService service = new WishlistService(favorites, properties, users);

    private final User ana = new User("Ana", EMAIL, "password123", Role.TENANT);
    private final Property piso = new Property("Piso", "Madrid", "PISO", null);

    @Test
    void anadirFavoritoQueNoExistia() {
        when(favorites.findByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(Optional.empty());
        when(users.findByEmail(EMAIL)).thenReturn(Optional.of(ana));
        when(properties.findById(PROPERTY_ID)).thenReturn(Optional.of(piso));

        assertTrue(service.toggle(EMAIL, PROPERTY_ID), "El alojamiento debe quedar como favorito");

        ArgumentCaptor<Favorite> guardado = ArgumentCaptor.forClass(Favorite.class);
        verify(favorites).save(guardado.capture());
        assertSame(ana, guardado.getValue().getUser(), "El favorito debe pertenecer al usuario");
        assertSame(piso, guardado.getValue().getProperty(), "El favorito debe ser el alojamiento indicado");
    }

    @Test
    void quitarFavoritoQueYaExistia() {
        Favorite existente = new Favorite(ana, piso);
        when(favorites.findByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(Optional.of(existente));

        assertFalse(service.toggle(EMAIL, PROPERTY_ID), "El alojamiento debe dejar de ser favorito");

        verify(favorites).delete(existente);
        verify(favorites, never()).save(any(Favorite.class));
    }

    @Test
    void rechazarFavoritoDeUsuarioInexistente() {
        when(favorites.findByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(Optional.empty());
        when(users.findByEmail(EMAIL)).thenReturn(Optional.empty());

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> service.toggle(EMAIL, PROPERTY_ID));

        assertEquals("Usuario no encontrado.", error.getMessage());
        verify(favorites, never()).save(any(Favorite.class));
    }

    @Test
    void rechazarFavoritoDeAlojamientoInexistente() {
        when(favorites.findByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(Optional.empty());
        when(users.findByEmail(EMAIL)).thenReturn(Optional.of(ana));
        when(properties.findById(PROPERTY_ID)).thenReturn(Optional.empty());

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> service.toggle(EMAIL, PROPERTY_ID));

        assertEquals("Alojamiento no encontrado.", error.getMessage());
        verify(favorites, never()).save(any(Favorite.class));
    }

    @Test
    void eliminarFavoritoExistente() {
        Favorite existente = new Favorite(ana, piso);
        when(favorites.findByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(Optional.of(existente));

        service.remove(EMAIL, PROPERTY_ID);

        verify(favorites).delete(existente);
    }

    @Test
    void eliminarFavoritoInexistenteNoBorraNada() {
        when(favorites.findByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(Optional.empty());

        service.remove(EMAIL, PROPERTY_ID);

        verify(favorites, never()).delete(any(Favorite.class));
    }

    @Test
    void consultarSiUnAlojamientoEsFavorito() {
        when(favorites.existsByUserEmailAndPropertyId(EMAIL, PROPERTY_ID)).thenReturn(true);

        assertTrue(service.isFavorite(EMAIL, PROPERTY_ID), "Debe indicar que el alojamiento es favorito");
    }
}
