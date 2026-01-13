package order;

public class InventoryService {
    public boolean checkStock(Long productId) {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
        }
        System.out.println("Stock checked");
        return true; // Simulate in stock
    }
}
