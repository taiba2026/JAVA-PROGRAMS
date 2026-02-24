import java.util.Scanner;

public class w4q4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sales amount: ");
        double sales = sc.nextDouble();

        double commission;

        if (sales < 0) {
            System.out.println("Invalid Input");
        }
        else if (sales < 500) {
            commission = sales * 0.02;
            System.out.println("Commission: " + commission);
        }
        else if (sales < 5000) {
            commission = sales * 0.05;
            System.out.println("Commission: " + commission);
        }
        else {
            commission = sales * 0.08;
            System.out.println("Commission: " + commission);
        }

        sc.close();
    }
}
