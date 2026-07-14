package ocp.after;

public class Main {

    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();

        Payment creditCard = new CreditCardPayment();
        Payment upi = new UpiPayment();

        paymentService.processPayment(creditCard);
        paymentService.processPayment(upi);
    }
}
