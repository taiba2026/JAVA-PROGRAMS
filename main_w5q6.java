
public class main_w5q6{

    public static void main(String[] args) {

        // Create Catalog
        Catalog catalog = new Catalog();

        // ---------------- Test Case 1 ----------------

        // Add Book 1
        book b1 = new book();
        b1.setid(1);
        b1.settitle("Java Basics");
        b1.setauthor("John Doe");
        b1.setgenre("Programming");
        b1.setavailable(true);

        catalog.addBook(b1);

        // Create User 1
        User u1 = new User(101, "Alice");

        // Borrow Book 1
        if (b1.getavailable() == true) {
            b1.setavailable(false);   // update availability
            u1.borrowBook(1);         // add to user's borrowed list
        }

        // Display after borrowing
        catalog.displayCatalog();
        u1.displayUser();

        System.out.println();

        // ---------------- Test Case 2 ----------------

        // Add Book 2
        book b2 = new book();
        b2.setid(2);
        b2.settitle("Advanced Java");
        b2.setauthor("Jane Smith");
        b2.setgenre("Programming");
        b2.setavailable(true);

        catalog.addBook(b2);

        // Create User 2
        User u2 = new User(102, "Bob");

        // Borrow Book 2
        if (b2.getavailable() == true) {
            b2.setavailable(false);
            u2.borrowBook(2);
        }

        // Return Book 2
        b2.setavailable(true);
        u2.returnBook(2);

        // Display after return
        catalog.displayCatalog();
        u2.displayUser();
    }
}
