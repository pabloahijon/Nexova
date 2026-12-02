package es.uclm.rentalplatform.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.uclm.rentalplatform.domain.AvailabilityPeriod;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.repository.AvailabilityPeriodRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;

/** HU-06: el propietario gestiona los periodos en los que su alojamiento no está disponible. */
@Service
public class AvailabilityService {

    private final AvailabilityPeriodRepository periodRepository;
    private final PropertyRepository propertyRepository;

    public AvailabilityService(AvailabilityPeriodRepository periodRepository, PropertyRepository propertyRepository) {
        this.periodRepository = periodRepository;
        this.propertyRepository = propertyRepository;
    }

    /** Devuelve el alojamiento solo si pertenece al propietario indicado. */
    public Property getOwnedProperty(Long propertyId, String ownerEmail) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new IllegalArgumentException("Alojamiento no encontrado."));
        if (property.getOwner() == null || !property.getOwner().getEmail().equalsIgnoreCase(ownerEmail)) {
            throw new IllegalArgumentException("Solo el propietario puede gestionar la disponibilidad.");
        }
        return property;
    }

    public List<AvailabilityPeriod> findByProperty(Long propertyId) {
        return periodRepository.findByPropertyIdOrderByStartDateAsc(propertyId);
    }

    @Transactional
    public AvailabilityPeriod block(Long propertyId, String ownerEmail, LocalDate start, LocalDate end,
            String reason) {
        Property property = getOwnedProperty(propertyId, ownerEmail);
        if (start == null || end == null) {
            throw new IllegalArgumentException("Indica la fecha de inicio y la de fin.");
        }
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio.");
        }
        if (start.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se pueden bloquear fechas pasadas.");
        }
        if (periodRepository.existsByPropertyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                propertyId, end, start)) {
            throw new IllegalArgumentException("Esas fechas se solapan con otro periodo ya bloqueado.");
        }
        String cleanReason = reason == null || reason.isBlank() ? null : reason.trim();
        return periodRepository.save(new AvailabilityPeriod(property, start, end, cleanReason));
    }

    @Transactional
    public void unblock(Long propertyId, Long periodId, String ownerEmail) {
        getOwnedProperty(propertyId, ownerEmail);
        AvailabilityPeriod period = periodRepository.findById(periodId)
                .orElseThrow(() -> new IllegalArgumentException("Periodo no encontrado."));
        if (!period.getProperty().getId().equals(propertyId)) {
            throw new IllegalArgumentException("Periodo no encontrado.");
        }
        periodRepository.delete(period);
    }
}
