package es.uclm.rentalplatform.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import es.uclm.rentalplatform.domain.Amenity;

/** Criterios de búsqueda de alojamientos. Todos son opcionales (null = sin filtrar). */
public record PropertySearch(
        String city,
        String type,
        LocalDate checkIn,
        LocalDate checkOut,
        Integer guests,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        boolean instantOnly,
        Set<Amenity> amenities) {
}
