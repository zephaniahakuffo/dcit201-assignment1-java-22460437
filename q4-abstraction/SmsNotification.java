// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {
    private static final int CHARS_PER_PART = 160;
    private static final double COST_PER_PART = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // Dividing by a double and rounding up charges a part-filled SMS as a full one.
        double parts = Math.ceil(getMessage().length() / (double) CHARS_PER_PART);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
