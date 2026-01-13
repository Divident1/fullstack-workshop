package optional;

import java.util.Optional;

public class Address {
    private String street;
    private String city;
    private String apartment; // Nullable

    public Address(String street, String city, String apartment) {
        this.street = street;
        this.city = city;
        this.apartment = apartment;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public Optional<String> getApartment() {
        return Optional.ofNullable(apartment);
    }
}
