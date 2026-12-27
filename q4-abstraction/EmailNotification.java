// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 4: Abstraction (Student Notification Service)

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
        String recipient = getRecipient();
        if (recipient == null) {
            return false;
        }
        int atIndex = recipient.indexOf('@');
        if (atIndex < 0) {
            return false;
        }
        int dotIndex = recipient.indexOf('.', atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < recipient.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[Email] Scheduled for %s -> %s", dateTime, getRecipient());
    }
}