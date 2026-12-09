package es.uclm.rentalplatform.domain;

public enum ReservationStatus {
    PENDING("Pendiente de confirmación"),
    CONFIRMED("Confirmada"),
    REJECTED("Rechazada"),
    CANCELLED("Cancelada");

    private final String label;

    ReservationStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
