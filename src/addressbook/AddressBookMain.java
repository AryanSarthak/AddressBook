package addressbook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        AddressBook addressBook = new AddressBook();

        addressBook.addContact(new Contact(
                "Aryan", "Sarthak", "Street 1",
                "Delhi", "Delhi", "110001",
                "9876543210", "aryan@gmail.com"
        ));

        addressBook.addContact(new Contact(
                "Rahul", "Verma", "Street 2",
                "Mumbai", "MH", "400001",
                "9123456789", "rahul@gmail.com"
        ));

        String filePath = "addressbook.txt";

        addressBook.writeToFile(filePath);

        addressBook.readFromFile(filePath);
        addressBook.displayAll();

    }
}
