
// Name: Issah Hasana
// Student ID: 22490209
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS with more than 160 characters
        String longMessage = "The faculty wishes to inform all students "
                + "that the semester examination timetable is now "
                + "available. Please check the student portal for "
                + "important dates, examination venues and other "
                + "instructions.";

        service.add(new SmsNotification(
                "0241234567", longMessage));

        // Valid email notification
        service.add(new EmailNotification(
                "student@example.com",
                "Your assignment results are available."));

        // Valid push notification
        service.add(new PushNotification(
                "tok_1234567890",
                "You have a new faculty announcement."));

        // Invalid recipient
        service.add(new SmsNotification(
                "12345",
                "This message has an invalid phone number."));

        System.out.println("STUDENT NOTIFICATION SERVICE");
        System.out.println("============================");

        System.out.println("\nSENDING NOTIFICATIONS");
        System.out.println("---------------------");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                          totalCost);

        System.out.println("\nSCHEDULING NOTIFICATIONS");
        System.out.println("-----------------------");

        service.scheduleAll("2026-12-30 09:00");
    }
}
