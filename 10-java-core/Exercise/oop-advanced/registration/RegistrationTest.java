package registration;

public class RegistrationTest {
    public static void main(String[] args) {
        UserController controller = new UserController();

        // 1. Validation error
        System.out.println("Test 1: Validation Errors");
        Result result1 = controller.register("J", "invalid-email", "weak", 10);
        System.out.println(result1);

        // 2. Duplicate
        System.out.println("\nTest 2: Duplicate User");
        Result result2 = controller.register("John", "existing@email.com", "Strong1Pass", 25);
        System.out.println(result2);

        // 3. Success
        System.out.println("\nTest 3: Success");
        Result result3 = controller.register("Alice", "alice@email.com", "Secure123", 30);
        System.out.println(result3);
    }
}
