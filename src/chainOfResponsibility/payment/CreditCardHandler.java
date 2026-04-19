package chainOfResponsibility.payment;

public class CreditCardHandler extends PaymentHandler {


    @Override
    public void handler(String type) {
        if (type.equalsIgnoreCase("credit")){
            System.out.println("'");
        }else if (nextPaymentHandler != null){
            nextPaymentHandler.handler(type);
        }
    }
}
