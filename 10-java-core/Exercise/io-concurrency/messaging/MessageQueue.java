package messaging;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class MessageQueue {
    private final BlockingQueue<Message> queue = new LinkedBlockingQueue<>();
    private final AtomicInteger processedCount = new AtomicInteger(0);
    private volatile boolean active = true;

    public void publish(Message msg) {
        if (active) {
            try {
                queue.put(msg);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public Message consume() {
        if (!active && queue.isEmpty())
            return null;
        try {
            // Using poll with timeout to allow graceful shutdown
            // or just take() if we rely on poison pill or shutdown logic
            // But for simple "consume" method returning Message:
            return queue.poll(100, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public int getProcessedCount() {
        return processedCount.get();
    }

    public void incrementProcessed() {
        processedCount.incrementAndGet();
    }

    public void stop() {
        active = false;
    }

    public boolean isActive() {
        return active || !queue.isEmpty();
    }
}
