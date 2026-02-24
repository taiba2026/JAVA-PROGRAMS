
class circle{
    double radius;
    double centerx;
    double centery;
    circle(double radius,double centerx, double centery){
        this.radius=radius;
        this.centerx=centerx;
        this.centery=centery;
    }
    double cal_area(){
        double area=Math.PI*(Math.pow(radius, 2));
        return area;
    }
    double cal_par(){
        double par=Math.PI*2*radius;
        return par;
    }
    
    void checkpoint(double x,double y){
        double dist=Math.sqrt(Math.pow(x-centerx, 2)+Math.pow(y-centery, 2));
        if(dist<radius){
            System.out.println("point is inside the circle");
        }
        else if(dist>radius){
            System.out.println("point is outside the circle");
        }
        else {System.out.println("point is on the circle");}
    }
}
public class circle_test {
   public static void main(String[] args) {
     circle c1=new circle(10, 5, 5);
    System.out.println("Area: "+c1.cal_area());
    System.out.println("Parameter: "+c1.cal_par());
    c1.checkpoint(5,5 );

    
   }
}
