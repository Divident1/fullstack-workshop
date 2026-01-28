package registration;

import java.util.ArrayList;
import java.util.List;

public class UserController {

    public Result register(String name, String email, String password, int age) {
        User user = new User(name, email, password, age);

        try (UserService service = new UserService()) {
            service.register(user);
            return new Result(true, "User registered successfully");
        } catch (ValidationException e) {
            if (e.getErrors() != null) {
                return new Result(e.getErrors());
            }
            List<String> list = new ArrayList<>();
            list.add(e.getMessage());
            return new Result(list);
        } catch (DuplicateUserException e) {
            List<String> errors = new ArrayList<>();
            errors.add(e.getMessage());
            return new Result(errors);
        } catch (Exception e) {
            List<String> errors = new ArrayList<>();
            errors.add("System error: " + e.getMessage());
            return new Result(errors);
        }
    }
}
