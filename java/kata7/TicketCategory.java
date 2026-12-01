/**
 * Kind of customer. A new ticket category is a new constant here,
 * with no change to Booking or the printing code.
 */
public enum TicketCategory {
    STANDARD("Standard", 1.0),
    STUDENT("Student", 0.80);

    private final String displayName;
    private final double priceMultiplier;

    TicketCategory(String displayName, double priceMultiplier) {
        this.displayName = displayName;
        this.priceMultiplier = priceMultiplier;
    }

    public String displayName() {
        return displayName;
    }

    public double priceMultiplier() {
        return priceMultiplier;
    }
}
