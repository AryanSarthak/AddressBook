package addressbook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        AddressBookSystem system = new AddressBookSystem();
        Scanner sc = new Scanner(System.in);

        AddressBook currentBook = null;

        while (true) {

            System.out.println(
                    "\n1.Add AddressBook" +
                            "\n2.Select AddressBook" +
                            "\n3.Add Contact" +
                            "\n4.Edit Contact" +
                            "\n5.Delete Contact" +
                            "\n6.Display Contacts" +
                            "\n7.Exit"
            );

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Address Book Name: ");
                String name = sc.nextLine().trim();

                if (system.addAddressBook(name)) {
                    System.out.println("Address Book created");
                } else {
                    System.out.println("Address Book already exists");
                }

            } else if (choice == 2) {

                system.displayAddressBooks();
                System.out.print("Select Address Book: ");
                String name = sc.nextLine().trim();

                currentBook = system.getAddressBook(name);

                if (currentBook == null) {
                    System.out.println("Address Book not found");
                } else {
                    System.out.println("Address Book selected");
                }

            } else if (choice == 3) {

                if (currentBook == null) {
                    System.out.println("Select an Address Book first");
                    continue;
                }

                System.out.print("First Name: ");
                String firstName = sc.nextLine().trim();

                System.out.print("Last Name: ");
                String lastName = sc.nextLine().trim();

                System.out.print("Address: ");
                String address = sc.nextLine().trim();

                System.out.print("City: ");
                String city = sc.nextLine().trim();

                System.out.print("State: ");
                String state = sc.nextLine().trim();

                System.out.print("Zip: ");
                String zip = sc.nextLine().trim();

                System.out.print("Phone: ");
                String phone = sc.nextLine().trim();

                System.out.print("Email: ");
                String email = sc.nextLine().trim();

                String result = currentBook.addContact(
                        new Contact(firstName, lastName, address,
                                city, state, zip, phone, email)
                );
                System.out.println(result);

            } else if (choice == 4) {

                if (currentBook == null) {
                    System.out.println("Select an Address Book first");
                    continue;
                }

                System.out.print("Enter Full Name to Edit: ");
                String name = sc.nextLine().trim();

                Contact contact = currentBook.findByName(name);

                if (contact == null) {
                    System.out.println("Contact not found");
                    continue;
                }

                System.out.println("Press Enter to keep existing value");

                System.out.print("New First Name: ");
                String firstName = sc.nextLine().trim();

                System.out.print("New Last Name: ");
                String lastName = sc.nextLine().trim();

                System.out.print("New Address: ");
                String address = sc.nextLine().trim();

                System.out.print("New City: ");
                String city = sc.nextLine().trim();

                System.out.print("New State: ");
                String state = sc.nextLine().trim();

                System.out.print("New Zip: ");
                String zip = sc.nextLine().trim();

                System.out.print("New Phone: ");
                String phone = sc.nextLine().trim();

                System.out.print("New Email: ");
                String email = sc.nextLine().trim();

                currentBook.updateContact(
                        contact,
                        new Contact(firstName, lastName, address,
                                city, state, zip, phone, email)
                );

                System.out.println("Contact updated");

            } else if (choice == 5) {

                if (currentBook == null) {
                    System.out.println("Select an Address Book first");
                    continue;
                }

                System.out.print("Enter Full Name to Delete: ");
                String name = sc.nextLine().trim();

                if (currentBook.deleteContact(name)) {
                    System.out.println("Contact deleted");
                } else {
                    System.out.println("Contact not found");
                }

            } else if (choice == 6) {

                if (currentBook == null) {
                    System.out.println("Select an Address Book first");
                    continue;
                }

                currentBook.displayAll();

            } else if (choice == 7) {
                break;
            }
        }
        sc.close();
    }
}
