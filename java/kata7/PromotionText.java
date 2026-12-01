public class PromotionText {
    private static final String STANDARD_TEXT = "Standard price applied";

    public String forBooking(ShowDay day, TicketCategory category) {
        if (category == TicketCategory.STANDARD) {
            return STANDARD_TEXT;
        }
        return category.displayName() + " " + day.displayName() + " price applied";
    }
}
