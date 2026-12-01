import java.util.Objects;

/** Turns a booking into a ticket. Pure: it returns the ticket and prints nothing. */
public class TicketIssuer {
    private final PromotionText promotions;

    public TicketIssuer(PromotionText promotions) {
        this.promotions = Objects.requireNonNull(promotions, "promotions");
    }

    public Ticket issue(Booking booking) {
        return new Ticket(
            booking.film(),
            booking.seats(),
            promotions.forBooking(booking.day(), booking.category()),
            booking.total()
        );
    }
}
