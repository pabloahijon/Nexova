package es.uclm.rentalplatform.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

class CancellationPolicyTest {

    @ParameterizedTest
    @CsvSource({
            "FLEXIBLE, 1, 100",
            "FLEXIBLE, 0, 0",
            "MODERATE, 5, 100",
            "MODERATE, 4, 50",
            "MODERATE, 2, 50",
            "MODERATE, 1, 0",
            "STRICT, 7, 50",
            "STRICT, 6, 0"
    })
    void calcularReembolsoSegunLosDiasDeAntelacion(CancellationPolicy policy, long days, int expected) {
        assertEquals(expected, policy.refundPercentage(days),
                "Reembolso incorrecto para " + policy + " con " + days + " días de antelación");
    }

    @ParameterizedTest
    @EnumSource(CancellationPolicy.class)
    void mostrarNombreYDescripcionDeCadaPolitica(CancellationPolicy policy) {
        assertFalse(policy.getLabel().isBlank(), "La política debe tener nombre");
        assertFalse(policy.getDescription().isBlank(), "La política debe tener descripción");
    }
}
