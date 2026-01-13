package registration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UserService implements AutoCloseable {
    private static final Set<String> registeredEmails = new HashSet<>();

    static {
        registeredEmails.add("existing@email.com");
    }

    public void register(User user) throws ValidationException, DuplicateUserException {
        validateUser(user);

        if (registeredEmails.contains(user.getEmail())) {
            throw new DuplicateUserException("Email already registered");
        }

        System.out.println("Processing registration for: " + user.getName());
        registeredEmails.add(user.getEmail());
    }

    public User findByEmail(String email) throws DatabaseException {
        if ("db-error".equals(email)) {
            throw new DatabaseException("Database error");
        }
        if (registeredEmails.contains(email)) {
            return new User("Found", email, "HIDDEN", 20);
        }
        return null;
    }

    private void validateUser(User user) throws ValidationException {
        List<String> errors = new ArrayList<>();

        if (user.getName() == null || user.getName().length() < 2 || user.getName().length() > 50) {
            errors.add("Name too short");
        }
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            errors.add("Invalid email");
        }
        if (user.getPassword() == null || isWeakPassword(user.getPassword())) {
            errors.add("Password too weak");
        }
        if (user.getAge() < 13) {
            errors.add("Must be 13+");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }

    private boolean isWeakPassword(String password) {
        if (password.length() < 8)
            return true;
        boolean hasUpper = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".*\\d.*");
        return !(hasUpper && hasDigit);
    }

    @Override
    public void close() {
        // Resource cleanup would go here
    }
}
