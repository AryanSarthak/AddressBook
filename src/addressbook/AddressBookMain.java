package addressbook;


import java.util.Scanner;

public class AddressBookMain {
    public static void main(String[] args) {
        System.out.print("Welcome to Address Book Program");
        AddressBook addressBook=new AddressBook();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.Edit  3.Display  4.Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("First Name: ");
                String firstName = sc.nextLine();
                System.out.print("Last Name: ");
                String lastName = sc.nextLine();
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

                String result=addressBook.addContact(new Contact(firstName, lastName, address,
                                                    city, state, zip, phone, email));
                System.out.println(result);

            } else if (choice == 2) {
                System.out.print("Enter Full Name to Edit: ");
                String name = sc.nextLine();
                Contact contact = addressBook.findByName(name);

                if (contact != null) {
                    System.out.print("New Address: ");
                    String address = sc.nextLine();
                    System.out.print("New City: ");
                    String city = sc.nextLine();
                    System.out.print("New State: ");
                    String state = sc.nextLine();
                    System.out.print("New Zip: ");
                    String zip = sc.nextLine();
                    System.out.print("New Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("New Email: ");
                    String email = sc.nextLine();

                    contact.update(address, city, state, zip, phone, email);
                    System.out.println("Contact updated");
                } else {
                    System.out.println("Contact not found");
                }
            } else if (choice == 3) {
                addressBook.displayAll();
            } else if (choice == 4) {
                break;
            }
        }
        sc.close();
    }
}