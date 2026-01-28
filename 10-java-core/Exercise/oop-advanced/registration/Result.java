package registration;

import java.util.List;
import java.util.Collections;

public class Result {
    private boolean success;
    private String message;
    private List<String> errors;

    public Result(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.errors = Collections.emptyList();
    }

    public Result(List<String> errors) {
        this.success = false;
        this.errors = errors;
        this.message = "Registration failed";
    }

    @Override
    public String toString() {
        if (success) {
            return "Result{success=" + success + ", message=" + message + "}";
        } else {
            return "Result{success=" + success + ", errors=" + errors + "}";
        }
    }
}
