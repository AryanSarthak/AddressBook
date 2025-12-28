package addressbook;

import java.util.HashMap;
import java.util.Map;

public class AddressBookSystem {

    private final Map<String, AddressBook> addressBookMap = new HashMap<>();
    private final Map<String, String> addressBookType = new HashMap<>();


    public void addAddressBook(String name, String type) {
        if (addressBookMap.containsKey(name)) return;
        addressBookMap.put(name, new AddressBook());
        addressBookType.put(name, type);
    }

    public AddressBook getAddressBook(String name) {
        return addressBookMap.get(name);
    }

}
