package messaging;

public class MessageProducer implements Runnable {
    private final MessageQueue queue;
    private final int count;

    public MessageProducer(MessageQueue queue, int count) {
        this.queue = queue;
        this.count = count;
    }

    public MessageProducer(MessageQueue queue) {
        this(queue, 10000);
    }

    @Override
    public void run() {
        produceMessages(count);
    }

    public void produceMessages(int n) {
        for (int i = 0; i < n; i++) {
            queue.publish(new Message(i, "Message " + i, 1));
        }
        System.out.println("Produced " + n + " messages");
    }
}
