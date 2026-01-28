package order;

public class ProductService {
    public Product getProduct(Long id) {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
        }
        System.out.println("Product fetched");
        return new Product(id, "Laptop", 1200.00);
    }
}
