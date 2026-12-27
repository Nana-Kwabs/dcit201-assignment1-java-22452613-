// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 4: Abstraction in Java


public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String addr = getRecipient();
        if (addr == null) {
            return false;
        }
        int atIndex = addr.indexOf('@');
        int dotAfterAt = addr.indexOf('.', atIndex + 2);
        return atIndex > 0 && dotAfterAt > atIndex && dotAfterAt < addr.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[Email] Scheduled for %s -> To: %s", dateTime, getRecipient());
    }
}


