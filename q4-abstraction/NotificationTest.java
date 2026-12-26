 // Alexander Kwabena Owusu
// 22460433
// Q4 - Abstraction


public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();


        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Your payment was successful."
        );


        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "Your admission has been approved."
        );

	
        PushNotification push = new PushNotification(
                "tok_123456789",
                "You have a new notification."
        );


        SmsNotification invalidSms = new SmsNotification(
                "1234567890",
                "This notification has an invalid phone number."
        );

        SmsNotification longSms = new SmsNotification(
                "0551234567",
                "This is a long SMS message used to test the notification "
                + "cost calculation. It contains more than 160 characters "
                + "so the system should charge GHS 0.10 instead of GHS 0.05. "
                + "This additional sentence makes the message longer."
        );

        service.add(sms);
        service.add(email);
        service.add(invalidSms);
        service.add(longSms);
        service.add(push);



        System.out.println("----- SENDING NOTIFICATIONS -----");

        double totalCost = service.sendAll();

System.out.printf("Total Cost: GHS %.2f%n", totalCost);


        System.out.println("\n----- SCHEDULING NOTIFICATIONS -----");

        service.scheduleAll("2026-12-26 10:00 AM");
    }
}