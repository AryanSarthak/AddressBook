package addressbook;

import java.util.ArrayList;
import java.util.List;

public class AddressBook {
    ArrayList<Contact> contacts=new ArrayList<>();

     public void addContact(Contact contact){
         contacts.add(contact);
     }

    public void displayAll() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }
        for (Contact c : contacts) {
            c.display();
        }
    }
}
