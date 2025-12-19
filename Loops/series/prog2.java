package Loops.series;

import java.util.Scanner;

public class prog2 {
    public static void main(String[] args) {
        System.out.println("Enter a value (SinX) for x :-");
        Scanner sc = new Scanner(System.in);
        double x = sc.nextInt();
        System.out.println("Enter a value for power n :-");
        int n = sc.nextInt();
        double ans = 0;
        int i=1,j=1;
        x= Math.toRadians(x);
        while (i <= n) {
            // System.out.println(i);
            if (j % 2 == 0) {
                ans -= power(x, i)/factorial(i);
            }else{
                ans += power(x, i)/factorial(i);
            }
            j++;
            i+=2;
           
        }
        System.out.println("Answer is :-" + ans);
    }

    public static double power(double x, int n){
        double ans =1;
        for(int i=1; i <=n; i++){
            ans *= x;
        }
        // System.out.println("pow"+ans);
        return ans;
    }

    public static int factorial(int num){
        int ans =1;
        while (num != 0) {
            ans *= num;
            num--;
        }
        System.out.println("fact"+ans);
        return ans;
    }
}
