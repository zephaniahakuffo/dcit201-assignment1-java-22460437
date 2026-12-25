// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 4: Abstraction (test program)

public class NotificationTest {
    public static void main(String[] args) {
        String longMessage = "Dear student, the DCIT 201 mid-semester examination has been moved to "
                + "Friday at 9:00 am in the main hall. Please bring your student ID card, arrive "
                + "thirty minutes early and check the noticeboard for your seat number.";

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab 3 is due today."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@example.com", "Your course registration has been approved."));
        service.add(new PushNotification("tok_abc12345", "New grades are available."));

        // Invalid recipients, one for each channel
        service.add(new SmsNotification("12345", "This should not be sent."));
        service.add(new EmailNotification("ama.example.com", "This should not be sent."));
        service.add(new PushNotification("tok_123", "This should not be sent."));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-15 08:00");
    }
}
