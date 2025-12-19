package addressbook;

public class Contact {
    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phone;
    String email;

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

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void update(String address, String city, String state,
                       String zip, String phone, String email) {

        if (address != null && !address.trim().isEmpty()) {
            this.address = address;
        }
        if (city != null && !city.trim().isEmpty()) {
            this.city = city;
        }
        if (state != null && !state.trim().isEmpty()) {
            this.state = state;
        }
        if (zip != null && !zip.trim().isEmpty()) {
            this.zip = zip;
        }
        if (phone != null && !phone.trim().isEmpty()) {
            this.phone = phone;
        }
        if (email != null && !email.trim().isEmpty()) {
            this.email = email;
        }
    }

    public void display() {
        System.out.println(getFullName() + " | " + phone + " | " + email);
    }
}
