package messaging;

public class MessagingTest {
    public static void main(String[] args) {
        MessageProcessor processor = new MessageProcessor();

        System.out.println("--- Platform Threads (100 consumers) ---");
        processor.runProcessing(100, 10000, false);

        System.out.println("\n--- Virtual Threads (1000 consumers) ---");
        processor.runProcessing(1000, 10000, true);
    }
}
