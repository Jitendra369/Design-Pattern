package chainOfResponsibility.payment;

public class UPIHandler extends PaymentHandler{
    @Override
    public void handler(String type) {
        if (type.equalsIgnoreCase("UPI")){
            System.out.println("making payment using UPI");
        }else if (nextPaymentHandler != null){
            nextPaymentHandler.handler(type);
        }
    }
}
