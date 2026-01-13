package optional;

import java.util.Optional;

public class OptionalTest {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository();

        // Setup data
        Address addrWithApt = new Address("123 Main St", "City", "Apt 4B");
        Address addrNoApt = new Address("456 Elm St", "Town", null);

        repository.save(new User(1L, "Alice", "Marie", addrWithApt));
        repository.save(new User(2L, "Bob", null, addrNoApt));
        repository.save(new User(3L, "Charlie", null, null));

        // Test 1: User with Apartment
        System.out.println("--- User 1 (Alice) ---");
        String apartment1 = repository.findById(1L)
                .flatMap(User::getAddress)
                .flatMap(Address::getApartment)
                .orElse("N/A");
        System.out.println("Apartment: " + apartment1); // Expected: Apt 4B

        // Test 2: User with Address but no Apartment
        System.out.println("\n--- User 2 (Bob) ---");
        String apartment2 = repository.findById(2L)
                .flatMap(User::getAddress)
                .flatMap(Address::getApartment)
                .orElse("N/A");
        System.out.println("Apartment: " + apartment2); // Expected: N/A

        // Test 3: User with no Address
        System.out.println("\n--- User 3 (Charlie) ---");
        String apartment3 = repository.findById(3L)
                .flatMap(User::getAddress) // Returns empty Optional
                .flatMap(Address::getApartment)
                .orElse("N/A");
        System.out.println("Apartment: " + apartment3); // Expected: N/A

        // Test 4: User not found
        System.out.println("\n--- User 99 (Non-existent) ---");
        String apartment4 = repository.findById(99L)
                .flatMap(User::getAddress)
                .flatMap(Address::getApartment)
                .orElse("N/A");
        System.out.println("Apartment: " + apartment4); // Expected: N/A
    }
}
