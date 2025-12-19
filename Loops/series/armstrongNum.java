package Loops.series;

import java.util.Scanner;

public class armstrongNum {
    public static void main(String[] args) {
        System.out.println("Enter a number :-");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int ans = 0, i=0, temp=num;
        int digits = countDigits(num);
        while (temp != 0) {
            int rev = temp % 10;
            ans += power(rev, digits);
            temp /= 10;
        }

        if (ans == num) {
            System.out.println("The number is an Armstrong number: " + ans);
        } else {
            System.out.println("Number is not an Armstrong number.");
        }
    }
    public static int power(int rev, int digits) {
        int ans = 1;
        for (int j = 0; j < digits; j++) {
            ans *= rev;
        }
        return ans;
    }
    
    public static int countDigits(int num) {
        int count = 0;
        while (num != 0) {
            num /= 10;
            count++;
        }
        return count;
    }

}
