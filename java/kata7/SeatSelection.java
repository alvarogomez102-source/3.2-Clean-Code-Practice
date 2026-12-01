/** A validated number of seats: an invalid selection cannot exist. */
public record SeatSelection(int count) {
    public SeatSelection {
        if (count < 1) {
            throw new IllegalArgumentException("At least one seat is required");
        }
    }
}
