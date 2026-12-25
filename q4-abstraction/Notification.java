// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 4: Abstraction (Student Notification Service)

public abstract class Notification {
    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // The steps are the same for every channel, so this is final. The channel's
    // own rules come in through the abstract methods.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > PREVIEW_LENGTH) {
            preview = message.substring(0, PREVIEW_LENGTH) + "...";
        }
        return String.format("%s to %s: %s (GHS %.2f)", getChannel(), recipient, preview, getCost());
    }
}
