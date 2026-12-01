import java.util.Objects;

/** A parcel that is valid by construction, so no later step has to re-check it. */
public record Parcel(
    String reference,
    String customerEmail,
    String destinationCountry,
    double weightKg,
    boolean express,
    boolean insured
) {
    public Parcel {
        if (reference == null || reference.isBlank()) {
            throw new IllegalArgumentException("Reference is required");
        }
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        if (customerEmail == null || !customerEmail.contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }
        Objects.requireNonNull(destinationCountry, "destinationCountry");
    }

    public Region region() {
        return Region.forCountry(destinationCountry);
    }
}
