package ocp.after;

public class CreditCardPayment implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment made using Credit Card");
    }
}
