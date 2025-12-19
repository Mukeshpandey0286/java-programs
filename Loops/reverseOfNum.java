package Loops;
import java.util.Scanner;

public class reverseOfNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :-");
        int num = sc.nextInt();
        int ans =0;
        System.out.println("Resverse of this number is:-");
        while (true) {
            
                int rev = num % 10;
                ans =ans * 10 + rev;
                System.out.println(ans);
                num /= 10;
                if (num <= 0) {
                    break; 
                 }
        }
        System.out.println(ans);

    }
}
