/** When the film is shown. Each day type carries its own base ticket price. */
public enum ShowDay {
    WEEKDAY("weekday", 9),
    WEEKEND("weekend", 12);

    private final String displayName;
    private final double basePrice;

    ShowDay(String displayName, double basePrice) {
        this.displayName = displayName;
        this.basePrice = basePrice;
    }

    public String displayName() {
        return displayName;
    }

    public double basePrice() {
        return basePrice;
    }
}
