
 // Alexander Kwabena Owusu
// 22460433
// Q4 - Abstraction

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();

        return recipient != null
                && recipient.startsWith("tok_")
                && recipient.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
