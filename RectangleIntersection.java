import java.util.Scanner;
public class RectangleIntersection {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter x1 y1 width1 height1:");
int x1 = sc.nextInt();
int y1 = sc.nextInt();
int w1 = sc.nextInt();
int h1 = sc.nextInt();
System.out.println("Enter x2 y2 width2 height2:");
int x2 = sc.nextInt();
int y2 = sc.nextInt();
int w2 = sc.nextInt();
int h2 = sc.nextInt();
int x = Math.max(x1, x2);
int y = Math.max(y1, y2);
int w = Math.min(x1+w1, x2+w2) - x;
int h = Math.min(y1+h1, y2+h2) - y;
if(w > 0 && h > 0) {
System.out.println("Intersection: (" + x + ", " + y + ", " + w + ", " + h + ")");
} else {
System.out.println("No intersection");
}
}
}
