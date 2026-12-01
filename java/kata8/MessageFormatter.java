public class MessageFormatter {
    private static final String URGENT_PREFIX = "URGENT: ";
    private static final int MAX_LENGTH = 120;

    public String format(Notification notification) {
        String text = notification.urgent()
            ? URGENT_PREFIX + notification.message()
            : notification.message();
        return text.length() > MAX_LENGTH ? text.substring(0, MAX_LENGTH) : text;
    }
}
