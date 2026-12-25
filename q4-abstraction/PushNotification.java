// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 4: Abstraction (Student Notification Service)

// Not Schedulable: push notifications can only be sent immediately.
public class PushNotification extends Notification {
    private static final int MIN_TOKEN_LENGTH = 12;

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= MIN_TOKEN_LENGTH;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
