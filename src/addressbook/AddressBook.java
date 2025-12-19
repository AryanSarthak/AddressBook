package addressbook;

import java.util.ArrayList;

public class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();

    public String addContact(Contact contact) {

        if (contact.firstName == null || contact.firstName.trim().isEmpty()) {
            return "First name is missing";
        }
        if (contact.lastName == null || contact.lastName.trim().isEmpty()) {
            return "Last name is missing";
        }
        if (contact.address == null || contact.address.trim().isEmpty()) {
            return "Address is missing";
        }
        if (contact.city == null || contact.city.trim().isEmpty()) {
            return "City is missing";
        }
        if (contact.state == null || contact.state.trim().isEmpty()) {
            return "State is missing";
        }
        if (contact.zip == null || contact.zip.trim().isEmpty()) {
            return "Zip is missing";
        }
        if (contact.phone == null || contact.phone.trim().isEmpty()) {
            return "Phone number is missing";
        }
        if (contact.email == null || contact.email.trim().isEmpty()) {
            return "Email is missing";
        }

        contacts.add(contact);
        return "Contact added successfully";
    }

    public Contact findByName(String name) {
        for (Contact c : contacts) {
            if (c.getFullName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public void displayAll() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }
        for (Contact contact : contacts) {
            contact.display();
        }
    }
}

