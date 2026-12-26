// Alexander Kwabena Owusu
// 22460433
// Q4 - Abstraction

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
        String recipient = getRecipient();

        int atPosition = recipient.indexOf('@');
        int dotPosition = recipient.indexOf('.', atPosition);

        return atPosition != -1 && dotPosition > atPosition;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email notification scheduled for " + dateTime;
    }
}