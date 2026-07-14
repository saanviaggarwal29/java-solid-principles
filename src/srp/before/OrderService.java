package srp.before;

public class OrderService {

        public void placeOrder() {
            System.out.println("Order has been placed.");
        }

        public void checkStock(int quantity) {
            if (quantity > 5) {
                System.out.println("Item is out of stock.");
            } else {
                System.out.println("Item is available.");
            }
        }

        public void makePayment() {
            System.out.println("Payment successful.");
        }
    }

