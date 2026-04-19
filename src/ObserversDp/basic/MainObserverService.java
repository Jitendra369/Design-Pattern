package ObserversDp.basic;

public class MainObserverService {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();
        notificationService.subscribe(new EmailService());
        notificationService.subscribe(new SMSService());

        notificationService.notifyAllObserver("New Book is Added here ");
    }
}
