package es.uclm.rentalplatform.domain;

/**
 * Política de cancelación de un alojamiento.
 * Los porcentajes de reembolso son una propuesta del equipo y deben confirmarse con el cliente.
 */
public enum CancellationPolicy {
    FLEXIBLE("Flexible", "Reembolso total si se cancela con al menos 1 día de antelación a la entrada."),
    MODERATE("Moderada", "Reembolso total con al menos 5 días de antelación y 50 % con al menos 2 días."),
    STRICT("Estricta", "Reembolso del 50 % con al menos 7 días de antelación; después, sin reembolso.");
    private static final int FULL_REFUND = 100;
    private static final int HALF_REFUND = 50;
    private static final int MODERATE_FULL_REFUND_DAYS = 5;
    private static final int MODERATE_HALF_REFUND_DAYS = 2;
    private static final int STRICT_HALF_REFUND_DAYS = 7;

    private final String label;
    private final String description;

    CancellationPolicy(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    /** Porcentaje (0-100) a reembolsar según los días que faltan para la entrada. */
    public int refundPercentage(long daysBeforeCheckIn) {
        switch (this) {
            case FLEXIBLE:
                return daysBeforeCheckIn >= 1 ? FULL_REFUND : 0;
            case MODERATE:
                if (daysBeforeCheckIn >= MODERATE_FULL_REFUND_DAYS) {
                    return FULL_REFUND;
                }
                return daysBeforeCheckIn >= MODERATE_HALF_REFUND_DAYS ? HALF_REFUND : 0;
            case STRICT:
                return daysBeforeCheckIn >= STRICT_HALF_REFUND_DAYS ? HALF_REFUND : 0;
            default:
                return 0;
        }
    }
}
