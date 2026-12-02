package es.uclm.rentalplatform.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.uclm.rentalplatform.domain.AvailabilityPeriod;

public interface AvailabilityPeriodRepository extends JpaRepository<AvailabilityPeriod, Long> {

    List<AvailabilityPeriod> findByPropertyIdOrderByStartDateAsc(Long propertyId);

    /** Solapamiento de dos periodos bloqueados (extremos incluidos): start <= otroFin y end >= otroInicio. */
    boolean existsByPropertyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long propertyId, LocalDate end, LocalDate start);

    /**
     * Una estancia [entrada, salida) choca con un bloqueo si bloqueo.start < salida y bloqueo.end >= entrada.
     */
    boolean existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(
            Long propertyId, LocalDate checkOut, LocalDate checkIn);
}
