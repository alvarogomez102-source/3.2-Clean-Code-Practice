import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The stable workflow: format the message, deliver it through the sender for
 * its channel, record it. Channels are injected, so supporting a new one needs
 * no change here.
 */
public class NotificationService {
    private final Map<String, NotificationSender> sendersByChannel = new HashMap<>();
    private final MessageFormatter formatter;
    private final AuditLog audit;

    public NotificationService(
        Collection<NotificationSender> senders,
        MessageFormatter formatter,
        AuditLog audit
    ) {
        for (NotificationSender sender : senders) {
            if (sendersByChannel.put(sender.channel(), sender) != null) {
                throw new IllegalArgumentException("Duplicate channel: " + sender.channel());
            }
        }
        this.formatter = Objects.requireNonNull(formatter, "formatter");
        this.audit = Objects.requireNonNull(audit, "audit");
    }

    public void send(Notification notification) {
        NotificationSender sender = sendersByChannel.get(notification.channel());
        if (sender == null) {
            throw new IllegalArgumentException("Unknown channel: " + notification.channel());
        }
        String text = formatter.format(notification);
        sender.send(notification.destination(), text);
        audit.add(notification.channel() + " -> " + notification.destination() + ": " + text);
    }
}
