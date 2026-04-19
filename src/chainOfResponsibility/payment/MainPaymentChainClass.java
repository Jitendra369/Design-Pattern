package chainOfResponsibility.payment;

public class MainPaymentChainClass {
    public static void main(String[] args) {
        PaymentHandler creditHandler = new CreditCardHandler();
        PaymentHandler upiHandler = new UPIHandler();

        creditHandler.setNextHandler(upiHandler);

        creditHandler.handler("upi");
    }
}
