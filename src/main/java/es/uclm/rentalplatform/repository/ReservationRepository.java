package es.uclm.rentalplatform.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import es.uclm.rentalplatform.domain.Reservation;
import es.uclm.rentalplatform.domain.ReservationStatus;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByTenantEmailOrderByCreatedAtDesc(String email);

    List<Reservation> findByPropertyOwnerEmailOrderByCreatedAtDesc(String email);

    /** ¿Hay alguna reserva de esos estados que se solape con [checkIn, checkOut)? */
    boolean existsByPropertyIdAndStatusInAndCheckInLessThanAndCheckOutGreaterThan(
            Long propertyId, Collection<ReservationStatus> statuses, LocalDate checkOut, LocalDate checkIn);
}
