package optional;

import java.util.Optional;

public class User {
    private Long id;
    private String name;
    private String middleName; // Nullable
    private Address address; // Nullable

    public User(Long id, String name, String middleName, Address address) {
        this.id = id;
        this.name = name;
        this.middleName = middleName;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Optional<String> getMiddleName() {
        return Optional.ofNullable(middleName);
    }

    public Optional<Address> getAddress() {
        return Optional.ofNullable(address);
    }
}
