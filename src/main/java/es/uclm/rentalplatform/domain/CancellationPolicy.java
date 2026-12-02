package es.uclm.rentalplatform.domain;

/**
 * Política de cancelación de un alojamiento.
 * Los porcentajes de reembolso son una propuesta del equipo y deben confirmarse con el cliente.
 */
public enum CancellationPolicy {
    FLEXIBLE("Flexible", "Reembolso total si se cancela con al menos 1 día de antelación a la entrada."),
    MODERATE("Moderada", "Reembolso total con al menos 5 días de antelación y 50 % con al menos 2 días."),
    STRICT("Estricta", "Reembolso del 50 % con al menos 7 días de antelación; después, sin reembolso.");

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
                return daysBeforeCheckIn >= 1 ? 100 : 0;
            case MODERATE:
                if (daysBeforeCheckIn >= 5) {
                    return 100;
                }
                return daysBeforeCheckIn >= 2 ? 50 : 0;
            case STRICT:
                return daysBeforeCheckIn >= 7 ? 50 : 0;
            default:
                return 0;
        }
    }
}
