import java.util.Scanner;
public class SumProduct {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int sum = 0, product = 1;
System.out.println("Enter 4 numbers:");
for(int i = 0; i < 4; i++) {
int num = sc.nextInt();
sum += num;
product *= num;
}
System.out.println("Sum: " + sum);
System.out.println("Product: " + product);
}
}
