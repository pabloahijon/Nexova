package es.uclm.rentalplatform.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.uclm.rentalplatform.domain.CancellationPolicy;
import es.uclm.rentalplatform.domain.PaymentMethod;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.Reservation;
import es.uclm.rentalplatform.domain.ReservationStatus;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.AvailabilityPeriodRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;
import es.uclm.rentalplatform.repository.ReservationRepository;
import es.uclm.rentalplatform.repository.UserRepository;

@Service
public class ReservationService {

    private static final List<ReservationStatus> BLOCKING_STATUSES =
            List.of(ReservationStatus.PENDING, ReservationStatus.CONFIRMED);

    private final ReservationRepository reservationRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final AvailabilityPeriodRepository availabilityRepository;
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
    private static final int REFUND_SCALE = 2;

    public ReservationService(ReservationRepository reservationRepository, PropertyRepository propertyRepository,
            UserRepository userRepository, AvailabilityPeriodRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
        this.reservationRepository = reservationRepository;
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public List<Reservation> findByTenant(String email) {
        return reservationRepository.findByTenantEmailOrderByCreatedAtDesc(email);
    }

    public List<Reservation> findByOwner(String email) {
        return reservationRepository.findByPropertyOwnerEmailOrderByCreatedAtDesc(email);
    }

        @Transactional
    public Reservation create(Long propertyId, String tenantEmail, LocalDate checkIn, LocalDate checkOut,
            Integer guests) {
        User tenant = userRepository.findByEmail(tenantEmail)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new IllegalArgumentException("Alojamiento no encontrado."));

        validateStayDates(checkIn, checkOut);
        validateGuests(property, guests);
        validateBookable(property, tenant);
        validateAvailability(propertyId, checkIn, checkOut);

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        BigDecimal total = property.getPricePerNight().multiply(BigDecimal.valueOf(nights));
        ReservationStatus status = property.isInstantBooking()
                ? ReservationStatus.CONFIRMED : ReservationStatus.PENDING;

        return reservationRepository.save(new Reservation(property, tenant, checkIn, checkOut, guests, total, status));
    }

    private void validateStayDates(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException("Indica la fecha de entrada y la de salida.");
        }
        if (checkIn.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de entrada no puede estar en el pasado.");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada.");
        }
    }

    private void validateGuests(Property property, Integer guests) {
        if (guests == null || guests < 1) {
            throw new IllegalArgumentException("Indica el número de huéspedes.");
        }
        if (property.getMaxGuests() != null && guests > property.getMaxGuests()) {
            throw new IllegalArgumentException(
                    "El alojamiento admite como máximo " + property.getMaxGuests() + " huéspedes.");
        }
    }

    private void validateBookable(Property property, User tenant) {
        if (property.getPricePerNight() == null) {
            throw new IllegalArgumentException("Este alojamiento todavía no se puede reservar.");
        }
        if (property.getOwner() != null && property.getOwner().getId().equals(tenant.getId())) {
            throw new IllegalArgumentException("No puedes reservar tu propio alojamiento.");
        }
    }

    private void validateAvailability(Long propertyId, LocalDate checkIn, LocalDate checkOut) {
        if (availabilityRepository.existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(
                propertyId, checkOut, checkIn)) {
            throw new IllegalArgumentException("El propietario no ofrece el alojamiento en esas fechas.");
        }
        if (reservationRepository.existsByPropertyIdAndStatusInAndCheckInLessThanAndCheckOutGreaterThan(
                propertyId, BLOCKING_STATUSES, checkOut, checkIn)) {
            throw new IllegalArgumentException("El alojamiento no está disponible en esas fechas.");
        }
    }

    /** El propietario confirma una solicitud pendiente de uno de sus alojamientos. */
    @Transactional
    public Reservation confirm(Long reservationId, String ownerEmail) {
        return decide(reservationId, ownerEmail, ReservationStatus.CONFIRMED);
    }

    /** El propietario rechaza una solicitud pendiente de uno de sus alojamientos. */
    @Transactional
    public Reservation reject(Long reservationId, String ownerEmail) {
        return decide(reservationId, ownerEmail, ReservationStatus.REJECTED);
    }

    private Reservation decide(Long reservationId, String ownerEmail, ReservationStatus newStatus) {
        Reservation reservation = load(reservationId);
        User owner = reservation.getProperty().getOwner();
        if (owner == null || !owner.getEmail().equals(ownerEmail)) {
            throw new IllegalArgumentException("No tienes permiso para gestionar esta reserva.");
        }
        if (reservation.getStatus() != ReservationStatus.PENDING) {
            throw new IllegalArgumentException("Solo se pueden gestionar solicitudes pendientes.");
        }
        reservation.setStatus(newStatus);
        return reservationRepository.save(reservation);
    }

    /** El inquilino cancela; el reembolso (si ya había pagado) depende de la política del alojamiento. */
    @Transactional
    public Reservation cancel(Long reservationId, String tenantEmail) {
        Reservation reservation = getForTenant(reservationId, tenantEmail);
        if (reservation.getStatus() != ReservationStatus.PENDING
                && reservation.getStatus() != ReservationStatus.CONFIRMED) {
            throw new IllegalArgumentException("Esta reserva no se puede cancelar.");
        }
        LocalDate today = LocalDate.now();
        if (reservation.getCheckIn().isBefore(today)) {
            throw new IllegalArgumentException("No se puede cancelar una reserva que ya ha comenzado.");
        }

        BigDecimal refund = BigDecimal.ZERO;
        if (reservation.isPaid()) {
            CancellationPolicy policy = reservation.getProperty().getCancellationPolicy() != null
                    ? reservation.getProperty().getCancellationPolicy() : CancellationPolicy.FLEXIBLE;
            long daysBefore = ChronoUnit.DAYS.between(today, reservation.getCheckIn());
            refund = reservation.getTotalPrice()
                    .multiply(BigDecimal.valueOf(policy.refundPercentage(daysBefore)))
                    .divide(ONE_HUNDRED, REFUND_SCALE, RoundingMode.HALF_UP);
        }
        reservation.setRefundAmount(refund);
        reservation.setStatus(ReservationStatus.CANCELLED);
        return reservationRepository.save(reservation);
    }

    /** Pago simulado: solo se registra el método elegido, no se guardan datos de tarjeta. */
    @Transactional
    public Reservation pay(Long reservationId, String tenantEmail, PaymentMethod method) {
        Reservation reservation = getForTenant(reservationId, tenantEmail);
        if (reservation.getStatus() != ReservationStatus.CONFIRMED) {
            throw new IllegalArgumentException("Solo se pueden pagar reservas confirmadas.");
        }
        if (reservation.isPaid()) {
            throw new IllegalArgumentException("Esta reserva ya está pagada.");
        }
        if (method == null) {
            throw new IllegalArgumentException("Selecciona un método de pago.");
        }
        reservation.setPaid(true);
        reservation.setPaymentMethod(method);
        return reservationRepository.save(reservation);
    }

    public Reservation getForTenant(Long reservationId, String tenantEmail) {
        Reservation reservation = load(reservationId);
        if (!reservation.getTenant().getEmail().equals(tenantEmail)) {
            throw new IllegalArgumentException("No tienes permiso para ver esta reserva.");
        }
        return reservation;
    }

    private Reservation load(Long reservationId) {
        return reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada."));
    }
}
