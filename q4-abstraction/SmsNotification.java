// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {
    private static final double COST_PER_SEGMENT = 0.05;
    private static final int SEGMENT_LENGTH = 160;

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
        if (getMessage() == null || getMessage().isEmpty()) {
            return 0.0;
        }
        int segments = (int) Math.ceil((double) getMessage().length() / SEGMENT_LENGTH);
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s -> %s", dateTime, getRecipient());
    }
}