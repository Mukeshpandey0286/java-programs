package OOPS_Conceept.Classes;

import java.util.Scanner;

public class prog1 {
    public static void main(String[] args) {
        person p = new person();
        int age = p.age;
        System.out.println("Your age is :- " + age);

        if (p.canDrive(age)) {
            System.out.println("Congrats! You can drive..");
        }else{
            System.out.println("Sorry! You can't be drive...");
        }
    }
}

class person {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter your age :-");
    int age = 22;
    public boolean canDrive(int age){
        if (age >= 18 && age <= 60) {
            return true;
        }else{
        return false;
        }
    }
}
