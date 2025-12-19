package addressbook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        AddressBook addressBook = new AddressBook();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Add  2.Edit  3.Delete  4.Display  5.Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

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

                String result = addressBook.addContact(
                        new Contact(firstName, lastName, address, city,
                                state, zip, phone, email)
                );
                System.out.println(result);

            } else if (choice == 2) {

                System.out.print("Enter Full Name to Edit: ");
                String name = sc.nextLine().trim();

                Contact contact = addressBook.findByName(name);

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

                addressBook.updateContact(
                        contact,
                        new Contact(firstName, lastName, address, city,
                                state, zip, phone, email)
                );

                System.out.println("Contact updated successfully");

            } else if (choice == 3) {

                System.out.print("Enter Full Name to Delete: ");
                String name = sc.nextLine().trim();

                if (addressBook.deleteContact(name)) {
                    System.out.println("Contact deleted successfully");
                } else {
                    System.out.println("Contact not found");
                }

            } else if (choice == 4) {

                addressBook.displayAll();

            } else if (choice == 5) {
                break;
            }
        }
        sc.close();
    }
}
