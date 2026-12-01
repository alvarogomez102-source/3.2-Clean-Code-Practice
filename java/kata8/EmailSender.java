public class EmailSender implements NotificationSender {
    @Override
    public String channel() {
        return "email";
    }

    @Override
    public void send(String address, String message) {
        System.out.println("EMAIL to " + address + ": " + message);
    }
}
