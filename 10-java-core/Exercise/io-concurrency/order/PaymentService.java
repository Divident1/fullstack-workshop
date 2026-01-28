package order;

public class PaymentService {
    public boolean processPayment(Order order) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }
        System.out.println("Payment processed");
        return true;
    }
}
