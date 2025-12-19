package Functions;

import java.util.Scanner;

public class isEvenFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Integer Number :-");
        int a = sc.nextInt();
        isEvenFunc n = new isEvenFunc();
        boolean m = n.isEven(a);

        if (m == true) {
            System.out.println("Number is Even!");
        }else{
            System.out.println("Number is Odd!");
        }
    }
    public boolean isEven(int num){
        if (num % 2 == 0) {
            return true;
        }
         return false;
    }
}
