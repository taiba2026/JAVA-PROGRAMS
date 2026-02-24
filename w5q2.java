import java.util.ArrayList;

class User {
   private  int userId;
    private String name;
    ArrayList<Integer> borrowedBooks;

    
    User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    
    void borrowBook(int bookId) {
        borrowedBooks.add(bookId);
    }

    
    void returnBook(int bookId) {
        borrowedBooks.remove(Integer.valueOf(bookId));
    }

    
    void displayUser() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Borrowed Books: " + borrowedBooks);
    }
}

public class w5q2 {
    public static void main(String[] args) {

        
        User user1 = new User(101, "Alice");
        user1.borrowBook(1);
        user1.displayUser();

        System.out.println();

        
        User user2 = new User(102, "Bob");
        user2.borrowBook(2);
        user2.returnBook(2);
        user2.displayUser();
    }
}
