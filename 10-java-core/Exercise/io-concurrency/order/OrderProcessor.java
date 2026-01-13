package order;

import java.util.concurrent.CompletableFuture;

public class OrderProcessor {
    private UserService userService = new UserService();
    private ProductService productService = new ProductService();
    private InventoryService inventoryService = new InventoryService();
    private PaymentService paymentService = new PaymentService();
    private NotificationService notificationService = new NotificationService();

    public CompletableFuture<OrderResult> processOrder(Long userId, Long productId, int quantity) {

        CompletableFuture<User> userFuture = CompletableFuture.supplyAsync(() -> userService.getUser(userId));
        CompletableFuture<Product> productFuture = CompletableFuture
                .supplyAsync(() -> productService.getProduct(productId));

        return userFuture.thenCombine(productFuture, (user, product) -> {
            return new Order(System.currentTimeMillis(), user, product, quantity);
        }).thenCompose(order -> {

            return CompletableFuture.supplyAsync(() -> inventoryService.checkStock(order.product().id()))
                    .thenCompose(inStock -> {
                        if (!inStock) {
                            return CompletableFuture.completedFuture(new OrderResult("Out of stock"));
                        }

                        return CompletableFuture.supplyAsync(() -> paymentService.processPayment(order))
                                .thenCompose(paid -> {
                                    if (!paid) {
                                        return CompletableFuture.completedFuture(new OrderResult("Payment failed"));
                                    }

                                    return CompletableFuture.runAsync(() -> notificationService.sendConfirmation(order))
                                            .thenApply(v -> new OrderResult(order.orderId(),
                                                    "Order processed successfully"));
                                });
                    });
        }).exceptionally(ex -> new OrderResult("Error: " + ex.getMessage()));
    }
}
