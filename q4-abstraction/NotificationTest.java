// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 4: Abstraction (Student Notification Service)

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("=== Question 4: Student Notification Service ===");

        NotificationService service = new NotificationService();

        String longSms = "Reminder: Your DCIT 201 Programming I Assignment 1 is due on December 28 at 11:59 PM. "
                + "Please ensure your GitHub repository is public, contains all four question folders, "
                + "and that you upload the downloaded ZIP file to Sakai before the deadline.";

        service.add(new SmsNotification("0241112233", "Quiz tomorrow at 8:00 AM."));
        service.add(new SmsNotification("0509998877", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your graded lab sheet is now available on Sakai."));
        service.add(new PushNotification("tok_9f8a7b6c5d4e", "New announcement posted in DCIT 201."));
        service.add(new SmsNotification("12345", "This SMS has an invalid phone number."));
        service.add(new EmailNotification("invalid-email-address", "This email has an invalid address."));
        service.add(new PushNotification("bad_tok", "This push has an invalid device token."));

        System.out.println("\n--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-27 09:00");
    }
}

