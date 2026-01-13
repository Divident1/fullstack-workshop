package payment;

public interface Payable {
    double getPaymentAmount();

    default void printPaymentInfo() {
        System.out.println("Payment Details - Amount: $" + getPaymentAmount());
    }
}
