package es.uclm.rentalplatform.service;

import java.util.Optional;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.AvailabilityPeriodRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;
import java.util.List;
import es.uclm.rentalplatform.domain.ReservationStatus;
import es.uclm.rentalplatform.repository.ReservationRepository;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final ReservationRepository reservationRepository;
    private final AvailabilityPeriodRepository availabilityRepository;

    /** Constructor mínimo (lo usan las pruebas unitarias existentes). */
    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
        this.reservationRepository = null;
        this.availabilityRepository = null;
    }

    @Autowired
    public PropertyService(PropertyRepository propertyRepository, ReservationRepository reservationRepository,
            AvailabilityPeriodRepository availabilityRepository) {
        this.propertyRepository = propertyRepository;
        this.reservationRepository = reservationRepository;
        this.availabilityRepository = availabilityRepository;
    }

    public List<Property> findAll() {
        return propertyRepository.findAll();
    }

    public Optional<Property> findById(Long id) {
        return propertyRepository.findById(id);
    }

    public List<Property> findByOwnerEmail(String email) {
        return propertyRepository.findByOwnerEmail(email);
    }

    public Property save(Property property) {
        if (property.getTitle() == null || property.getTitle().isBlank()
                || property.getCity() == null || property.getCity().isBlank()) {
            throw new IllegalArgumentException("El título y la ciudad son obligatorios.");
        }
        if (property.getPricePerNight() != null && property.getPricePerNight().signum() <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor que 0.");
        }
        if (property.getMaxGuests() != null && property.getMaxGuests() < 1) {
            throw new IllegalArgumentException("El número máximo de huéspedes debe ser al menos 1.");
        }
        String image = property.getImageUrl();
        if (image != null && image.isBlank()) {
            property.setImageUrl(null);
        } else if (image != null && !image.startsWith("http://") && !image.startsWith("https://")) {
            throw new IllegalArgumentException("La imagen debe ser una dirección http(s).");
        }
        return propertyRepository.save(property);
    }

    /** Publica un alojamiento a nombre de un propietario (precio y huéspedes obligatorios). */
    public Property publish(Property property, User owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Debes iniciar sesión para publicar un alojamiento.");
        }
        if (property.getPricePerNight() == null || property.getMaxGuests() == null) {
            throw new IllegalArgumentException("El precio por noche y el número de huéspedes son obligatorios.");
        }
        property.setOwner(owner);
        return save(property);
    }

    public List<Property> search(PropertySearch c) {
        validateSearchDates(c);
        return propertyRepository.findAll().stream()
                .filter(p -> isBlank(c.city())
                        || (p.getCity() != null && p.getCity().toLowerCase().contains(c.city().trim().toLowerCase())))
                .filter(p -> isBlank(c.type()) || c.type().equals(p.getType()))
                .filter(p -> c.guests() == null || (p.getMaxGuests() != null && p.getMaxGuests() >= c.guests()))
                .filter(p -> c.minPrice() == null
                        || (p.getPricePerNight() != null && p.getPricePerNight().compareTo(c.minPrice()) >= 0))
                .filter(p -> c.maxPrice() == null
                        || (p.getPricePerNight() != null && p.getPricePerNight().compareTo(c.maxPrice()) <= 0))
                .filter(p -> !c.instantOnly() || p.isInstantBooking())
                .filter(p -> c.amenities() == null || p.getAmenities().containsAll(c.amenities()))
                .filter(p -> isAvailable(p, c.checkIn(), c.checkOut()))
                .toList();
    }

    private void validateSearchDates(PropertySearch c) {
        if ((c.checkIn() == null) != (c.checkOut() == null)) {
            throw new IllegalArgumentException("Indica tanto la fecha de entrada como la de salida.");
        }
        if (c.checkIn() != null && c.checkIn().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de entrada no puede estar en el pasado.");
        }
        if (c.checkIn() != null && !c.checkOut().isAfter(c.checkIn())) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
        }
    }

    /** Libre si no hay bloqueo del propietario ni reserva pendiente/confirmada que se solape con la estancia. */
    private boolean isAvailable(Property property, LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) {
            return true;
        }
        if (availabilityRepository != null
                && availabilityRepository.existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(
                        property.getId(), checkOut, checkIn)) {
            return false;
        }
        if (reservationRepository == null) {
            return true;
        }
        return !reservationRepository.existsByPropertyIdAndStatusInAndCheckInLessThanAndCheckOutGreaterThan(
                property.getId(),
                List.of(ReservationStatus.PENDING, ReservationStatus.CONFIRMED),
                checkOut,
                checkIn);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
