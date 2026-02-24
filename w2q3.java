import java .util.Scanner;
public class w2q3 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ente the value: ");
        int n = sc.nextInt();  

        double sum = 0.0;

        for (int i = 1; i <= n; i++) {
            sum = sum + (1.0 / i);
        }

        System.out.println("Sum of reciprocals: " + sum);
    }
}
