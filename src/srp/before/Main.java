package srp.before;

public class Main {

        public static void main(String[] args) {

            OrderService order = new OrderService();

            order.checkStock(3);
            order.placeOrder();
            order.makePayment();
        }
    }

