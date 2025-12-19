package Loops.series;

import java.util.Scanner;

public class prog1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a NUmber :-");
        int num = sc.nextInt();
        double sum = 1;
       for(double i=2; i<=num; i++){
            sum = sum + 1/i;
       }
       System.out.println("Answer is :-" + sum);
    }
}