package Functions;

import java.util.Scanner;

public class sumFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of a :-");
        int a = sc.nextInt();
        System.out.println("Enter value of b :-");
        int b = sc.nextInt();
        int ans = getSum(a,b);
        System.out.println("Sum is :- " + ans);
    }
    public static int getSum(int a, int b){
        int ans = a + b;
        return ans;
    }
}
