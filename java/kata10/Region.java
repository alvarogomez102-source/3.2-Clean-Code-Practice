/**
 * Shipping zone of a destination. The single place that knows which country
 * belongs to which zone and what the zone costs; rates, labels and the summary
 * all ask this enum instead of comparing country codes themselves.
 * A new destination is a new constant (or a new country code on an existing one).
 */
public enum Region {
    DOMESTIC("ES", 5),
    NEIGHBOUR("PT", 9),
    INTERNATIONAL(null, 18);

    private final String countryCode;
    private final double basePrice;

    Region(String countryCode, double basePrice) {
        this.countryCode = countryCode;
        this.basePrice = basePrice;
    }

    public double basePrice() {
        return basePrice;
    }

    /** Any country not claimed by a more specific region is international. */
    public static Region forCountry(String country) {
        for (Region region : values()) {
            if (region.countryCode != null && region.countryCode.equals(country)) {
                return region;
            }
        }
        return INTERNATIONAL;
    }
}
