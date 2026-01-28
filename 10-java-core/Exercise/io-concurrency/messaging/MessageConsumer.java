package messaging;

public class MessageConsumer implements Runnable {
    private final MessageQueue queue;

    public MessageConsumer(MessageQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (queue.isActive()) {
            Message msg = queue.consume();
            if (msg != null) {
                // Simulate work
                // Use Thread.sleep(1) to simulate tiny amount of work without blocking too long
                // In virtual threads, sleep is cheap/non-blocking for carrier
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
                queue.incrementProcessed();
            }
        }
    }
}
