package order;

import java.util.concurrent.CompletableFuture;

public class OrderTest {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();
        long start = System.currentTimeMillis();

        System.out.println("Starting order processing...");
        CompletableFuture<OrderResult> future = processor.processOrder(1L, 100L, 2);

        future.thenAccept(result -> {
            long end = System.currentTimeMillis();
            if (result.isSuccess()) {
                System.out.println("Order completed: " + result.getOrderId());
                System.out.println("Message: " + result.getMessage());
            } else {
                System.out.println("Order failed: " + result.getError());
            }
            System.out.println("Total time: " + (end - start) + "ms");
        }).join(); // Wait for completion
    }
}
