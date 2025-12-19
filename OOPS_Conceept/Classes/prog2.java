package OOPS_Conceept.Classes;

public class prog2 {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        System.out.println("Circle radius is :- " + c1.getRadius() + " Circle area is :- " + c1.getArea());

        Circle c2 = new Circle(5.6);
        System.out.println("Circle radius is :- " + c2.getRadius() + " Circle area is :- " + c2.getArea());
    }
    
}


class Circle {
    private double radius ;

    public Circle(){
        radius = 1.0;
    }

    public Circle(double radius){
        this.radius = radius;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }

    public double getArea(){
        double ans = 3.14 * (radius * radius);
        return ans;
    }
}
