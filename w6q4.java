interface shape{
    double getarea();
    void draw();
}
class Circle implements shape{
    double radius;
    Circle(double r){
        radius=r;
    }
    public double getarea(){
        return Math.PI*Math.pow(radius, 2);
    }
    public void draw(){
        System.out.println("drawing circle!");
    }
}
class rectangle implements shape{
    double length;
    double height;
    rectangle(double l, double h){
        length=l;
        height=h;
    }
    public double getarea(){
        return length*height;
    }
    public void draw(){
        System.out.println("drawing rectangle!");
    }
}
class triangle implements shape{
    double base;
    double height;
    triangle(double b, double h){
        base=b;
        height=h;
    }
    public double getarea(){
        return .5*base*height;
    }
    public void draw(){
        System.out.println("drawing triangle!");
    }
}
public class w6q4 {
    public static void main(String[] args) {
        Circle c=new Circle(5);
        rectangle r=new rectangle(4,5);
        triangle t=new triangle(3,4);
         c.draw();
        System.out.println("Area: " + c.getarea());

        r.draw();
        System.out.println("Area: " + r.getarea());

        t.draw();
        System.out.println("Area: " + t.getarea());
    }
}
