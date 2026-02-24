 class primenumber {
    int num;
    int nearestprime;
    primenumber(int n){
        num=n;
    }
 int  getnearestprime(){
   while(true){
     int count=0;
    for(int i=2;i<=Math.sqrt(num);i++){
        if(num%i==0){
            count++;
            break;
            
        }
        if(count==0){
            nearestprime=num;
            return nearestprime;
        }
    }
    num++;
   }
   }
}
public class prime{
    public static void main(String[] args) {
        primenumber p=new primenumber(28);
        System.out.println(p.getnearestprime());
    }
}
