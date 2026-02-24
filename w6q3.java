import java.util.Scanner;
public class w6q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the string 1: ");
        String s1=sc.nextLine();
        System.out.println("enter the string 2: ");
        String s2=sc.nextLine();
         System.out.println("enter the string 3: ");
        String s3=sc.nextLine();
        String temp;
        if(s1.compareTo(s2)>0){
            temp=s1;
            s1=s2;
            s2=temp;
        }
        if(s1.compareTo(s3)>0){
            temp=s1;
            s1=s3;
            s3=temp;
        }
        if(s2.compareTo(s3)>0){
            temp=s2;
            s2=s3;
            s3=temp;
        }
        System.out.println("sorted strings: "+s1+" "+s2+" "+s3);
    }
}
