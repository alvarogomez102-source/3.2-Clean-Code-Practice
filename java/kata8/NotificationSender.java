/**
 * A delivery channel. Adding a channel (push, chat, ...) means adding one
 * implementation of this interface; NotificationService does not change.
 */
public interface NotificationSender {
    /** Name used in Notification.channel() to select this sender. */
    String channel();

    void send(String destination, String message);
}
