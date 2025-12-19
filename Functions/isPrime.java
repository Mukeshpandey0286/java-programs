package Functions;

import java.util.Scanner;

public class isPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :-");
        int num = sc.nextInt();
        if (noIsPrime(num)) {
            System.out.println("Number is Prime...!!");
        }else{
            System.out.println("Number is not a Prime...!!");
        }

    }

    public static boolean noIsPrime(int num){
        for(int i = 2; i<num; i++){
        if (num % i == 0) {
            return false;
        }
    }
    return true;
}
}
