
// Name: Issah Hasana
// Student ID: 22490209
// Question: 4 - Abstraction

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();
        int blocks = (characters + 159) / 160;

        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: invalid recipient.";
        }

        return "SMS to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}
