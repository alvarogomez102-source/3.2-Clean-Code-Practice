import java.util.Objects;

public record Notification(
    String channel,
    String destination,
    String message,
    boolean urgent
) {
    public Notification {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(destination, "destination");
        Objects.requireNonNull(message, "message");
    }
}
