class FictionBook extends book {

    @Override
    public void display() {
        super.display();
        System.out.println("Type: Fiction");
    }
}

// NonFictionBook Child Class
class NonFictionBook extends book {

    @Override
    public void display() {
        super.display();
        System.out.println("Type: Non-Fiction");
    }
}

// Main Class
public class w5q5 {

    public static void main(String[] args) {

        // Object of FictionBook
        FictionBook fb1 = new FictionBook();
        fb1.setid(3);
        fb1.settitle("Fiction Novel");
        fb1.setauthor("Fiction Author");
        fb1.setgenre("Fiction");
        fb1.setavailable(true);

        fb1.display();

        System.out.println();

        // Object of NonFictionBook
        NonFictionBook fb2 = new NonFictionBook();
        fb2.setid(4);
        fb2.settitle("Non-Fiction Guide");
        fb2.setauthor("Non-Fiction Author");
        fb2.setgenre("Non-Fiction");
        fb2.setavailable(true);

        fb2.display();
    }
}