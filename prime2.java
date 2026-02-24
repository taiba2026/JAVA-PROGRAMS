import java.util.Scanner;
public class prime2 {
    public static void main(String[] args) {
        int num1;
        int num2;
    
        Scanner sc=new Scanner(System.in);
        System.out.println("enter num1: ");
        num1=sc.nextInt();
        System.out.println("enter num2: ");
        num2=sc.nextInt();
        int largestprime=0;
        for(int i=num1+1;i<num2;i++){
            int count=0;
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==0){
                largestprime=i;
            
            }
        }
        System.out.println("largest prime in between "+num1+" and "+num2+" is "+largestprime);

    }
}
