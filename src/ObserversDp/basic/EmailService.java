package ObserversDp.basic;

public class EmailService implements Observer{

    @Override
    public void update(String message) {
        System.out.println("Email service receive message : "+ message);
    }
}
