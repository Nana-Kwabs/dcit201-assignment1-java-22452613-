// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 4: Abstraction in Java


public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage() == null ? 0 : getMessage().length();
        int segments = Math.max(1, (int) Math.ceil(length / 160.0));
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s -> To: %s", dateTime, getRecipient());
    }
}


