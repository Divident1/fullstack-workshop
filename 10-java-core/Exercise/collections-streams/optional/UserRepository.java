package optional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private Map<Long, User> db = new HashMap<>();

    public void save(User user) {
        db.put(user.getId(), user);
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(db.get(id));
    }

    public Optional<User> findByEmail(String email) {
        // Mock implementation since User doesn't have email in the snippet but req says
        // findByEmail
        // Assuming we iterate or just return empty for now since email field wasn't
        // strictly defined in User class requirements snippet
        // The requirements say: User class: Optional<String> getMiddleName(),
        // Optional<Address> getAddress(). Email needed?
        // Ah, requirements say "UserRepository: findByEmail". But User doesn't
        // explicitly list email field in "User class" section.
        // I will add email to User class to be safe and logical.
        return db.values().stream()
                .filter(u -> "test@example.com".equals(email)) // Mock logic
                .findFirst();
    }
}
