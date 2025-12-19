package addressbook;


import java.util.Scanner;

public class AddressBookMain {
    public static void main(String[] args) {
        System.out.println("Welcome to Address Book Program");
        AddressBook addressBook=new AddressBook();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter contact details");
        System.out.print("First Name: ");
        String firstName = sc.nextLine();
        System.out.print("Last Name: ");
        String lastName= sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("State: ");
        String state = sc.nextLine();
        System.out.print("Zip: ");
        String zip = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        addressBook.addContact(new Contact(firstName, lastName, address, city, state, zip, phone, email));
        System.out.println("Contact added");

        System.out.println("Displaying all contacts");
        addressBook.displayAll();

    }
}