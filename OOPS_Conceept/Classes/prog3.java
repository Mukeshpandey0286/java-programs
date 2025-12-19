package OOPS_Conceept.Classes;

public class prog3 {
    public static void main(String[] args) {
        Car car = new Car(2004, "Honda", 233);
        System.out.println(car.getSpeed());
        System.out.println(car.getYear());
        System.out.println(car.getMake());
    }
}
class Car{
    private int year; 
    private String make;
    private double maximum_speed;
    public Car(int year, String make, double maximum_speed){
        this.year = year;
        this.make = make;
        this.maximum_speed = maximum_speed;
    }
    public void setCar(int year, String make, double maximum_speed){
        this.year = year;
        this.make = make;
        this.maximum_speed = maximum_speed;
    }
    public int getYear(){
        return year;
    }
    public String getMake(){
        return make;
    }
    public double getSpeed(){
        return maximum_speed;
    }
}
