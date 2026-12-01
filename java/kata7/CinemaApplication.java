/** Composition root: builds the booking, issues the ticket and chooses how to show it. */
public class CinemaApplication {
    public void run() {
        Booking booking = new Booking(
            new Film("The Imitation Game"),
            ShowDay.WEEKEND,
            TicketCategory.STUDENT,
            new SeatSelection(3)
        );
        Ticket ticket = new TicketIssuer(new PromotionText()).issue(booking);
        new TicketPrinter().print(ticket);
    }
}
