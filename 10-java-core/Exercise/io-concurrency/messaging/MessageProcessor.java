package messaging;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MessageProcessor {
    public void runProcessing(int consumerCount, int messageCount, boolean useVirtual) {
        MessageQueue queue = new MessageQueue();

        ExecutorService executor;
        if (useVirtual) {
            // Java 21+ Virtual Threads via Reflection
            try {
                java.lang.reflect.Method method = Executors.class.getMethod("newVirtualThreadPerTaskExecutor");
                executor = (ExecutorService) method.invoke(null);
            } catch (Exception e) {
                System.out.println("Virtual threads not supported (Java < 21 detected), falling back to fixed pool.");
                executor = Executors.newFixedThreadPool(consumerCount);
            }
        } else {
            executor = Executors.newFixedThreadPool(consumerCount);
        }

        long start = System.currentTimeMillis();

        // Start consumers
        for (int i = 0; i < consumerCount; i++) {
            executor.submit(new MessageConsumer(queue));
        }

        // Run producer
        MessageProducer producer = new MessageProducer(queue, messageCount);
        producer.run(); // Run in main thread or separate?
        // If we run produce in main thread, it blocks until done producing.

        // Signal queue to stop accepting *new* messages (conceptually),
        // but here we just wait until all are processed.

        // We need to wait until processed count == messageCount
        while (queue.getProcessedCount() < messageCount) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        queue.stop();

        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
        }

        long end = System.currentTimeMillis();
        long duration = end - start;

        System.out.println("Processed " + queue.getProcessedCount() + " messages in " + duration / 1000.0 + " seconds");
        System.out.println("Average processing time: " + String.format("%.2f", (double) duration / messageCount)
                + "ms per message");
    }
}
