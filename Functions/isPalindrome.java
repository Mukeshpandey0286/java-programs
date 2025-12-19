package Functions;

import java.util.Scanner;

public class isPalindrome {
    public static void main(String[] args) {
        System.out.println("Enter a Number :-");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (noIsPalindrome(a)) {
            System.out.println("Number is palindrome");
        }else{
            System.out.println("Number is not a palindrome! ");
        }
    }

    public static boolean noIsPalindrome(int num){
        int ans =0;
        int temp = num;
        while (temp != 0) {
            int rev =  temp % 10;
            ans = ans * 10 + rev;
            temp = temp / 10;
        }
        return ans == num;
    }
}
