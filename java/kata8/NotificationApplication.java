import java.util.List;

/** Composition root: chooses the channels and decides how the audit trail is shown. */
public class NotificationApplication {
    public void run() {
        AuditLog audit = new AuditLog();
        NotificationService service = new NotificationService(
            List.of(new EmailSender(), new SmsSender()),
            new MessageFormatter(),
            audit
        );

        service.send(new Notification("email", "ada@example.org", "Your account is ready", false));
        service.send(new Notification("sms", "+34000000000", "Your parcel will arrive today", true));

        printAudit(audit);
    }

    private void printAudit(AuditLog audit) {
        for (String entry : audit.entries()) {
            System.out.println("AUDIT " + entry);
        }
    }
}
