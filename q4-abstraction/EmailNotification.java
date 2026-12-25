// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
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
        int at = getRecipient().indexOf('@');
        return at != -1 && getRecipient().indexOf('.', at) != -1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
