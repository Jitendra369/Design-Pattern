package chainOfResponsibility.payment;

public abstract class PaymentHandler {
    protected PaymentHandler nextPaymentHandler;

    public void setNextHandler(PaymentHandler paymentHandler){
        this.nextPaymentHandler =  paymentHandler;
    }

    public abstract void handler(String type);
}
