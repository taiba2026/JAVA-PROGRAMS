class book{
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean available;
    void setid(int id){
        this.id=id; 
    }
    int getid(){
        return id;
    }
    void settitle(String title){
        this.title=title;
    }
    String gettitle(){
        return title;
    }
    void setauthor(String author){
        this.author=author;
    }
    String getauthor(){
        return author;
    }
   void setgenre(String genre){
        this.genre=genre;
    }
    String getgenre(){
        return genre;
    }
    void setavailable(boolean available){
        this.available=available;
    }
    boolean getavailable(){
        return available;
    }
    void display(){
        System.out.println("Book ID: "+getid());
        System.out.println("Tile: "+gettitle());
        System.out.println("Author: "+getauthor());
        System.out.println("Genre: "+getgenre());
        System.out.println("Available: "+getavailable());
    }

}
public class w5q1 {
    public static void main(String[] args) {
        book b1=new book();
        b1.setid(1);
        b1.settitle("Java Basics");
        b1.setauthor("John Doe");
        b1.setgenre("Programming");
        b1.setavailable(true);
        b1.display();

        
    }
}
