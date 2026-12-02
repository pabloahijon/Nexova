package es.uclm.rentalplatform.domain;

/** Comodidades que puede ofrecer un alojamiento. */
public enum Amenity {
    WIFI("Wifi"),
    KITCHEN("Cocina"),
    AIR_CONDITIONING("Aire acondicionado"),
    HEATING("Calefacción"),
    WASHER("Lavadora"),
    TV("Televisión"),
    PARKING("Aparcamiento"),
    POOL("Piscina"),
    PETS_ALLOWED("Admite mascotas");

    private final String label;

    Amenity(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
