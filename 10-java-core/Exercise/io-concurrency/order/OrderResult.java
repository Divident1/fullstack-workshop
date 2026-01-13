package order;

public class OrderResult {
    private Long orderId;
    private boolean success;
    private String error;
    private String message;

    public OrderResult(Long orderId, String message) {
        this.orderId = orderId;
        this.success = true;
        this.message = message;
    }

    public OrderResult(String error) {
        this.success = false;
        this.error = error;
    }

    public boolean isSuccess() {
        return success;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }
}
