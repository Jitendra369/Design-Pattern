package ObserversDp.basic;

public class SMSService implements Observer{

    @Override
    public void update(String message) {
        System.out.println("SMS service recieve "+ message);
    }
}
