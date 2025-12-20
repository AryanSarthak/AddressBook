package addressbook;

import java.util.HashMap;
import java.util.Map;

public class AddressBookSystem {

    private Map<String, AddressBook> addressBookMap = new HashMap<>();

    public boolean addAddressBook(String name) {

        if (addressBookMap.containsKey(name)) {
            return false;
        }
        addressBookMap.put(name, new AddressBook());
        return true;
    }

    public AddressBook getAddressBook(String name) {
        return addressBookMap.get(name);
    }

    public void displayAddressBooks() {
        if (addressBookMap.isEmpty()) {
            System.out.println("No Address Books available");
            return;
        }

        for (String name : addressBookMap.keySet()) {
            System.out.println(name);
        }
    }
}

