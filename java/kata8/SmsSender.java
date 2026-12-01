public class SmsSender implements NotificationSender {
    @Override
    public String channel() {
        return "sms";
    }

    @Override
    public void send(String number, String message) {
        System.out.println("SMS to " + number + ": " + message);
    }
}
