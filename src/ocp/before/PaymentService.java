package ocp.before;

public class PaymentService {

    public void makePayment(String paymentType) {

        if (paymentType.equalsIgnoreCase("Credit Card")) {
            System.out.println("Payment made using Credit Card");
        }

        else if (paymentType.equalsIgnoreCase("UPI")) {
            System.out.println("Payment made using UPI");
        }

        else {
            System.out.println("Invalid Payment Method");
        }
    }
}
