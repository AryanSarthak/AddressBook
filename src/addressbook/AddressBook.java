package addressbook;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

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

    public boolean deleteContact(String name) {
        Contact contact = findByName(name);
        if (contact != null) {
            contacts.remove(contact);
            return true;
        }
        return false;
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

    public void updateContact(Contact originalContact, Contact updatedContact) {

        if (updatedContact.firstName != null && !updatedContact.firstName.trim().isEmpty()) {
            originalContact.firstName = updatedContact.firstName;
        }
        if (updatedContact.lastName != null && !updatedContact.lastName.trim().isEmpty()) {
            originalContact.lastName = updatedContact.lastName;
        }
        if (updatedContact.address != null && !updatedContact.address.trim().isEmpty()) {
            originalContact.address = updatedContact.address;
        }
        if (updatedContact.city != null && !updatedContact.city.trim().isEmpty()) {
            originalContact.city = updatedContact.city;
        }
        if (updatedContact.state != null && !updatedContact.state.trim().isEmpty()) {
            originalContact.state = updatedContact.state;
        }
        if (updatedContact.zip != null && !updatedContact.zip.trim().isEmpty()) {
            originalContact.zip = updatedContact.zip;
        }
        if (updatedContact.phone != null && !updatedContact.phone.trim().isEmpty()) {
            originalContact.phone = updatedContact.phone;
        }
        if (updatedContact.email != null && !updatedContact.email.trim().isEmpty()) {
            originalContact.email = updatedContact.email;
        }
    }

    public ArrayList<Contact> getPersonsByCity(String city) {
        return contacts.stream()
                .filter(c -> c.city.equalsIgnoreCase(city))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Contact> getPersonsByState(String state) {
        return contacts.stream()
                .filter(c -> c.state.equalsIgnoreCase(state))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public long countByCity(String city) {
        return contacts.stream()
                .filter(c -> c.city.equalsIgnoreCase(city))
                .count();
    }

    public long countByState(String state) {
        return contacts.stream()
                .filter(c -> c.state.equalsIgnoreCase(state))
                .count();
    }

    public ArrayList<Contact> getSortedByNameForCity(String city) {
        return contacts.stream()
                .filter(c -> c.city.equalsIgnoreCase(city))
                .sorted(Comparator.comparing(Contact::getFullName))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public void addContactToType(String fullName, String type) {
        Contact c = findByName(fullName);
        if (c != null) {
            c.addType(type);
        }
    }

    public long countByType(String type) {
        return contacts.stream()
                .filter(c -> c.getTypes().contains(type))
                .count();
    }
}
