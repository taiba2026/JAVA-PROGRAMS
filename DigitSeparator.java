import java.util.Scanner;
public class DigitSeparator {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a 4-digit number: ");
int num = sc.nextInt();
while(num > 0) {
int digit = num / 1000;
System.out.println(digit);
num = (num % 1000) * 10;
}
}
}
