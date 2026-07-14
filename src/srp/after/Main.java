package srp.after;

public class Main {

    public static void main(String[] args) {

        InventoryService inventoryService = new InventoryService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();

        boolean available = inventoryService.checkStock(3);

        if (available) {
            orderService.placeOrder();
            paymentService.makePayment();
        } else {
            System.out.println("Order cannot be placed.");
        }
    }
}