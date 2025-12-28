package addressbook;

import java.util.HashSet;
import java.util.Set;

public class Contact {
    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phone;
    String email;

    Set<String> types = new HashSet<>();

    public Contact(String firstName, String lastName, String address, String city,
                   String state, String zip, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", types=" + types +
                '}';
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void display() {
        System.out.println(getFullName() + " | " + phone + " | " + email);
    }

    public void addType(String type) {
        types.add(type);
    }

    public Set<String> getTypes() {
        return types;
    }
}
