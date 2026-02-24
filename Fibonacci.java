import java.util.Scanner;
public class Fibonacci {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter value of m: ");
int m = sc.nextInt();
int a = 0, b = 1, count = 0;
System.out.print("Fibonacci sequence: ");
if(m >= 1) {
do {
System.out.print(a);
if(count < m-1) System.out.print(", ");
int next = a + b;
a = b;
b = next;
count++;
} while(count < m);
}
}
}
