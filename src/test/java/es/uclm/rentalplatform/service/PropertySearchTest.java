package es.uclm.rentalplatform.service;

import es.uclm.rentalplatform.domain.Amenity;
import es.uclm.rentalplatform.domain.Property;
import es.uclm.rentalplatform.repository.AvailabilityPeriodRepository;
import es.uclm.rentalplatform.repository.PropertyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PropertySearchTest {

    private final PropertyRepository properties = mock(PropertyRepository.class);
    private final AvailabilityPeriodRepository availability = mock(AvailabilityPeriodRepository.class);
    private final PropertyService service = new PropertyService(properties, null, availability);

    @ParameterizedTest
    @CsvSource({
            "1, , Indica tanto la fecha de entrada como la de salida.",
            ", 2, Indica tanto la fecha de entrada como la de salida.",
            "-1, 1, La fecha de entrada no puede estar en el pasado.",
            "-1, -1, La fecha de entrada no puede estar en el pasado.",
            "2, 2, La fecha de salida debe ser posterior a la de entrada.",
            "2, 1, La fecha de salida debe ser posterior a la de entrada."
    })
    void rechazarFechasInvalidasAntesDeConsultar(Integer diasEntrada, Integer diasSalida, String mensaje) {
        LocalDate hoy = LocalDate.now();
        LocalDate entrada = diasEntrada == null ? null : hoy.plusDays(diasEntrada);
        LocalDate salida = diasSalida == null ? null : hoy.plusDays(diasSalida);
        PropertySearch criterios = soloFechas(entrada, salida);

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> service.search(criterios));

        assertEquals(mensaje, error.getMessage());
        verifyNoInteractions(properties, availability);
    }

    @Test
    void aplicarTodosLosFiltrosSinConsultarDisponibilidadCuandoNoHayFechas() {
        Property precioMinimo = alojamientoCompatible();
        Property precioMaximo = alojamientoCompatible();
        precioMaximo.setPricePerNight(new BigDecimal("100"));
        Property otraCiudad = alojamientoCompatible();
        otraCiudad.setCity("Toledo");
        Property otroTipo = alojamientoCompatible();
        otroTipo.setType("CASA");
        Property capacidadInsuficiente = alojamientoCompatible();
        capacidadInsuficiente.setMaxGuests(1);
        Property porDebajoDelMinimo = alojamientoCompatible();
        porDebajoDelMinimo.setPricePerNight(new BigDecimal("49.99"));
        Property porEncimaDelMaximo = alojamientoCompatible();
        porEncimaDelMaximo.setPricePerNight(new BigDecimal("100.01"));
        Property sinReservaInstantanea = alojamientoCompatible();
        sinReservaInstantanea.setInstantBooking(false);
        Property sinTodosLosEquipamientos = alojamientoCompatible();
        sinTodosLosEquipamientos.setAmenities(Set.of(Amenity.WIFI));
        when(properties.findAll()).thenReturn(List.of(precioMinimo, otraCiudad, otroTipo, capacidadInsuficiente,
                porDebajoDelMinimo, porEncimaDelMaximo, sinReservaInstantanea, sinTodosLosEquipamientos, precioMaximo));
        PropertySearch criterios = new PropertySearch("  mAd  ", "PISO", null, null, 2,
                new BigDecimal("50"), new BigDecimal("100"), true, Set.of(Amenity.WIFI, Amenity.KITCHEN));

        assertEquals(List.of(precioMinimo, precioMaximo), service.search(criterios));
        verifyNoInteractions(availability);
    }

    @Test
    void aceptarEntradaHoyYExcluirAlojamientoBloqueado() {
        LocalDate entrada = LocalDate.now();
        LocalDate salida = entrada.plusDays(2);
        Property disponible = mock(Property.class);
        Property bloqueado = mock(Property.class);
        when(disponible.getId()).thenReturn(1L);
        when(bloqueado.getId()).thenReturn(2L);
        when(properties.findAll()).thenReturn(List.of(disponible, bloqueado));
        when(availability.existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(2L, salida, entrada))
                .thenReturn(true);

        assertEquals(List.of(disponible), service.search(soloFechas(entrada, salida)));
        verify(availability).existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(1L, salida, entrada);
        verify(availability).existsByPropertyIdAndStartDateLessThanAndEndDateGreaterThanEqual(2L, salida, entrada);
    }

    private static PropertySearch soloFechas(LocalDate entrada, LocalDate salida) {
        return new PropertySearch(null, null, entrada, salida, null, null, null, false, null);
    }

    private static Property alojamientoCompatible() {
        Property inmueble = new Property("Piso luminoso", "Madrid", "PISO", null);
        inmueble.setMaxGuests(2);
        inmueble.setPricePerNight(new BigDecimal("50"));
        inmueble.setInstantBooking(true);
        inmueble.setAmenities(Set.of(Amenity.WIFI, Amenity.KITCHEN));
        return inmueble;
    }
}
