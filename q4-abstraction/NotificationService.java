
import java.util.ArrayList;
import java.util.List;

// Name: Issah Hasana
// Student ID: 22490209
// Question: 4 - Abstraction

public class NotificationService {

    private final List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0.0;

        for (Notification notification : notifications) {
            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
