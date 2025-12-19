package Loops.series;

import java.util.Scanner;

public class cosx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value of x :-");
        double x = sc.nextInt();
        System.out.println("Enter a value of n :-");
        int n = sc.nextInt();
        double ans = 0;
        int i = 0;
        x = Math.toRadians(x);
        while (i <= n) {
            if (i % 2 == 0) {
                ans += Math.pow(x, 2 * i) / factorial(2 * i);
            } else {
                ans -= Math.pow(x, 2 * i) / factorial(2 * i);
            }
            i += 1;
        }
        System.out.println("cosx :- " + ans);
    }

    public static double power(double x, int n) {
        return Math.pow(x, n);
    }

    public static int factorial(int n) {
        int ans = 1;
        while (n != 0) {
            ans *= n;
            n--;
        }
        return ans;
    }
}
