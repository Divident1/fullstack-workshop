package order;

public class UserService {
    public User getUser(Long id) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        System.out.println("User fetched");
        return new User(id, "Alice", "alice@example.com");
    }
}
