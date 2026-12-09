package es.uclm.rentalplatform.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.uclm.rentalplatform.domain.Favorite;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.FavoriteRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;
import es.uclm.rentalplatform.repository.UserRepository;

@Service
public class WishlistService {

    private final FavoriteRepository favoriteRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public WishlistService(FavoriteRepository favoriteRepository, PropertyRepository propertyRepository,
            UserRepository userRepository) {
        this.favoriteRepository = favoriteRepository;
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public List<Favorite> findByUser(String email) {
        return favoriteRepository.findByUserEmail(email);
    }

    public boolean isFavorite(String email, Long propertyId) {
        return favoriteRepository.existsByUserEmailAndPropertyId(email, propertyId);
    }

    /** Añade el alojamiento a favoritos o lo quita si ya estaba. Devuelve true si queda como favorito. */
    @Transactional
    public boolean toggle(String email, Long propertyId) {
        Optional<Favorite> existing = favoriteRepository.findByUserEmailAndPropertyId(email, propertyId);
        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            return false;
        }
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new IllegalArgumentException("Alojamiento no encontrado."));
        favoriteRepository.save(new Favorite(user, property));
        return true;
    }

    @Transactional
    public void remove(String email, Long propertyId) {
        favoriteRepository.findByUserEmailAndPropertyId(email, propertyId).ifPresent(favoriteRepository::delete);
    }
}
