package inventory;

import java.util.*;

public class Inventory {
    private List<Product> productList;
    private Set<String> categories;
    private Map<String, Product> productMap;
    private Queue<Product> lowStockQueue;

    public Inventory() {
        this.productList = new ArrayList<>();
        this.categories = new HashSet<>();
        this.productMap = new HashMap<>();
        this.lowStockQueue = new LinkedList<>();
    }

    public void addProduct(Product product) {
        // Add to all collections
        productList.add(product);
        categories.add(product.getCategory());
        productMap.put(product.getId(), product);
        checkLowStock(product);
    }

    public Product findById(String id) {
        return productMap.get(id);
    }

    public List<Product> getByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : productList) {
            if (p.getCategory().equals(category)) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> getAllSortedByPrice() {
        List<Product> sortedList = new ArrayList<>(productList);
        sortedList.sort(new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.getPrice(), p2.getPrice());
            }
        });
        return sortedList;
    }

    public void deleteProduct(String id) {
        Product p = productMap.remove(id);
        if (p != null) {
            productList.remove(p);
            // We might want to remove category if no other product has it, but that's
            // expensive to check every time.
            // keeping it simple as per requirements.
            lowStockQueue.remove(p);
        }
    }

    public void updateProduct(String id, Product newProduct) {
        deleteProduct(id);
        addProduct(newProduct);
    }

    public Queue<Product> getLowStockAlerts() {
        // Since low stock status might change, ideally we re-evaluate or just return
        // the current queue?
        // The queue might need clearing or we keep adding?
        // Requirement: "Queue<Product> for low-stock alerts".
        // Usage: "Poll" from it.
        // I will return the internal queue reference for polling.
        return lowStockQueue;
    }

    private void checkLowStock(Product p) {
        if (p.getQuantity() < 10) {
            if (!lowStockQueue.contains(p)) {
                lowStockQueue.offer(p);
            }
        }
    }
}
