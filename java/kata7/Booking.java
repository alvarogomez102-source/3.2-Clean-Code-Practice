import java.util.Objects;

/**
 * An immutable, fully specified booking. It knows its price but nothing about
 * tickets, promotion wording or output, and it has no call-order requirements.
 */
public record Booking(Film film, ShowDay day, TicketCategory category, SeatSelection seats) {
    private static final double BOOKING_FEE = 2;

    public Booking {
        Objects.requireNonNull(film, "film");
        Objects.requireNonNull(day, "day");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(seats, "seats");
    }

    public double total() {
        double seatPrice = day.basePrice() * category.priceMultiplier();
        return Math.round((seatPrice * seats.count() + BOOKING_FEE) * 100.0) / 100.0;
    }
}
