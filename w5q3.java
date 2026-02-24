import java.util.ArrayList;

// Catalog Class
class Catalog {

    ArrayList<book> books = new ArrayList<book>();

    // Method to add book
    void addBook(book b) {
        books.add(b);
    }

    // Method to display all books
    void displayCatalog() {
        System.out.print("Catalog: [");

        for (int i = 0; i < books.size(); i++) {
            book b = books.get(i);

            System.out.print("Book ID: " + b.getid());
            System.out.print(", Title: " + b.gettitle());
            System.out.print(", Author: " + b.getauthor());
            System.out.print(", Genre: " + b.getgenre());
            System.out.print(", Available: " + b.getavailable());

            if (i < books.size() - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }

    // Method to display available books only
    void displayAvailableBooks() {
        System.out.print("Available Books: [");

        boolean first = true;

        for (int i = 0; i < books.size(); i++) {
            book b = books.get(i);

            if (b.getavailable() == true) {

                if (first == false) {
                    System.out.print(", ");
                }

                System.out.print("Book ID: " + b.getid());
                System.out.print(", Title: " + b.gettitle());
                System.out.print(", Author: " + b.getauthor());
                System.out.print(", Genre: " + b.getgenre());
                System.out.print(", Available: " + b.getavailable());

                first = false;
            }
        }

        System.out.println("]");
    }

    // Method to update book status
    void updateBookStatus(int id, boolean status) {
        for (int i = 0; i < books.size(); i++) {
            book b = books.get(i);

            if (b.getid() == id) {
                b.setavailable(status);
            }
        }
    }
}

// Main Class
public class w5q3 {
    public static void main(String[] args) {

        Catalog catalog = new Catalog();

        // Test Case 1
        book b1 = new book();
        b1.setid(1);
        b1.settitle("Java Basics");
        b1.setauthor("John Doe");
        b1.setgenre("Programming");
        b1.setavailable(true);

        catalog.addBook(b1);
        catalog.displayCatalog();

        // Test Case 2
        book b2 = new book();
        b2.setid(2);
        b2.settitle("Advanced Java");
        b2.setauthor("Jane Smith");
        b2.setgenre("Programming");
        b2.setavailable(false);

        catalog.addBook(b2);
        catalog.displayCatalog();

        // Test Case 3
        catalog.displayAvailableBooks();
    }
}

