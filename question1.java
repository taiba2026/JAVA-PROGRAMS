
class car{
    String company;
    int model;
    int year;
    String color;
    public void setcompany(String company){
        this.company=company;
    }
    public void setmodel(int model){
        this.model=model;
    }
    public void setyear(int year){
        this.year=year;
    }
    public void setcolor(String color){
        this.color=color;
    }
public String getcompany(){
    return company;
}
public int getmodel(){
    return model;
}
public int getyear(){
    return year;
}
public String getcolor(){
    return color;
}

}
class sportscar extends car{
    int topspeed;
    public void setspeed(int topspeed){
        this.topspeed=topspeed;
    }
    public int getspeed(){
        return topspeed;
    }
    
}
public class question1 {
    public static void main(String[] args) {
        sportscar s1=new sportscar();
        sportscar s2=new sportscar();
        sportscar s3=new sportscar();
    s1.setcompany("alto");
    s1.setmodel(1);
    s1.setyear(2003);
    s1.setcolor("red");
    s1.setspeed(45);
        s2.setcompany("nano");
    s2.setmodel(2);
    s2.setyear(2000);
    s2.setcolor("purple");
    s2.setspeed(50);
    s3.setcompany("wagonR");
    s3.setmodel(3);
    s3.setyear(2009);
    s3.setcolor("black");
    s3.setspeed(100);
if(s1.getspeed()>s2.getspeed()&&s1.getspeed()>s3.getspeed()){
    System.out.println("make: "+s1.getyear());
    System.out.println("model "+s1.getmodel());
}
else if(s2.getspeed()>s1.getspeed()&&s2.getspeed()>s3.getspeed()){
    System.out.println("make: "+s2.getyear());
    System.out.println("model "+s2.getmodel());
}
else if(s3.getspeed()>s1.getspeed()&&s3.getspeed()>s2.getspeed()){
    System.out.println("make: "+s3.getyear());
    System.out.println("model "+s3.getmodel());
}
else System.out.println("same speeds");


    }
}
