package Loops;
import java.util.Scanner;

public class sumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :-");
        int num = sc.nextInt();
        int sum =0;
        
        System.out.println("Sum of all digits is :-");
        while (num >0) {
            int rev = num % 10;
            sum += rev;
            num = num / 10;
        }
        System.out.println(sum);
    }
}
