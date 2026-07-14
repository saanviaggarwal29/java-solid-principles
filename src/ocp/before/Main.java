package ocp.before;

public class Main {

    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();

        paymentService.makePayment("Credit Card");
        paymentService.makePayment("UPI");
    }
}