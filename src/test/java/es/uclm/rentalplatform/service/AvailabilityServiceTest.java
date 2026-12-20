package es.uclm.rentalplatform.service;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import es.uclm.rentalplatform.domain.AvailabilityPeriod;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.AvailabilityPeriodRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;

class AvailabilityServiceTest {

    private final AvailabilityPeriodRepository periods = mock(AvailabilityPeriodRepository.class);
    private final PropertyRepository properties = mock(PropertyRepository.class);
    private final AvailabilityService service = new AvailabilityService(periods, properties);

    private void propietaria() {
        User ana = mock(User.class);
        when(ana.getEmail()).thenReturn("ana@test.es");
        Property piso = new Property("Piso", "Madrid", "PISO", null);
        piso.setOwner(ana);
        when(properties.findById(1L)).thenReturn(Optional.of(piso));
    }

    @ParameterizedTest
    @CsvSource({",3", "1,", "3,1", "-2,1"})
    void rechazarFechasInvalidasAlBloquear(Integer inicio, Integer fin) {
        propietaria();
        LocalDate hoy = LocalDate.now();
        LocalDate ini = inicio == null ? null : hoy.plusDays(inicio);
        LocalDate end = fin == null ? null : hoy.plusDays(fin);

        assertThrows(IllegalArgumentException.class,
                () -> service.block(1L, "ana@test.es", ini, end, null));
        verify(periods, never()).save(any(AvailabilityPeriod.class));
    }

    @Test
    void rechazarSiNoEsElPropietario() {
        propietaria();
        LocalDate hoy = LocalDate.now();

        assertThrows(IllegalArgumentException.class,
                () -> service.block(1L, "otra@test.es", hoy.plusDays(1), hoy.plusDays(2), null));
    }

    @Test
    void rechazarPeriodoSolapado() {
        propietaria();
        LocalDate hoy = LocalDate.now();
        when(periods.existsByPropertyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                anyLong(), any(LocalDate.class), any(LocalDate.class))).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> service.block(1L, "ana@test.es", hoy.plusDays(1), hoy.plusDays(2), null));
    }

    @Test
    void bloquearPeriodoValidoLoGuarda() {
        propietaria();
        LocalDate hoy = LocalDate.now();
        when(periods.save(any(AvailabilityPeriod.class))).thenAnswer(i -> i.getArgument(0));

        assertNotNull(service.block(1L, "ana@test.es", hoy.plusDays(1), hoy.plusDays(2), "  vacaciones "));
        verify(periods).save(any(AvailabilityPeriod.class));
    }
}
