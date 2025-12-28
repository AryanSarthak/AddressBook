package addressbook;


public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        AddressBookSystem system = new AddressBookSystem();
        system.addAddressBook("Personal", "Family");

        AddressBook book = system.getAddressBook("Personal");

        Contact c1 = new Contact("Aryan", "Sarthak", "Gandhi Road", "Lal Kila", "Delhi", "1101", "9999999999", "a@mail.com");
        Contact c2 = new Contact("Ravi", "Kumar", "HW Road", "NCR", "UP", "1102", "8888888888", "r@mail.com");
        Contact c3= new Contact("Abhay","Das","CS Street","Vali","UP","1111","7777777777","a2@gmail.com");

        book.addContact(c1);
        book.addContact(c2);
        book.addContact(c3);

        book.addContactToType("Aryan Sarthak", "Friend");
        book.addContactToType("Aryan Sarthak", "Family");

        book.displayAll();

        System.out.println(book.getPersonsByCity("NCR"));
        System.out.println(book.countByCity("Lal Kila"));
        System.out.println(book.countByState("UP"));
        System.out.println(book.getSortedByNameForCity("Lal Kila"));
        System.out.println(book.countByType("Family"));

    }
}
