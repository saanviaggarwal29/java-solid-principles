package srp.after;

public class InventoryService {

    public boolean checkStock(int quantity) {

        if (quantity <= 5) {
            System.out.println("Item is available.");
            return true;
        }

        System.out.println("Item is out of stock.");
        return false;
    }
}