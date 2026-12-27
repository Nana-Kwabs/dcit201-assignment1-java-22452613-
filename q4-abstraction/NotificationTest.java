// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 4: Abstraction in Java


public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // 1. Valid short SMS (1 segment = GHS 0.05)
        service.add(new SmsNotification("0241234567", "DCIT 201 lecture moved to JQB 14."));

        // 2. Valid long SMS (> 160 chars = 2 segments = GHS 0.10)
        String longMsg = "Reminder: Your DCIT 201 Object-Oriented Programming assignment is due this Friday at 11:59 PM. "
                + "Please ensure all four folders compile without errors and push your repository to GitHub before the deadline.";
        service.add(new SmsNotification("0559876543", longMsg));

        // 3. Valid Email (GHS 0.00)
        service.add(new EmailNotification("student@st.ug.edu.gh", "Interim assessment grades have been published on Sakai."));

        // 4. Valid Push notification (GHS 0.00, not Schedulable)
        service.add(new PushNotification("tok_ug_987654321", "New announcement posted in DCIT 201."));

        // 5. Invalid recipient (should fail sendAll and be skipped in cost & scheduleAll)
        service.add(new EmailNotification("invalid-email-address", "This message should not be delivered."));

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-28 08:00");
    }
}


