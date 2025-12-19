package Loops;
// import java.util.Scanner;

// public class countDigit {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter any number :- ");
//         int num = sc.nextInt();
//         int numOfDigits = 0;

//         // if (num < 10) {
//         //     numOfDigits = 1;
//         // } else {
//         //     for (; num > 0; num /= 10) {
//         //         numOfDigits++;
//         //     }
//         // }

//         while (num >0) {
//             num /= 10;
//             numOfDigits++;
//         }

//         System.out.println("Number of digits: " + numOfDigits);
//     }
// }



class count{
    public static void main(String[] args) {
        int num = 297332;

        int res = digits(num);
        System.out.println(res);
    }

    public static int digits(int num){
        int digit = 0;
        while (num >= 0) {
            num = num/10;
            digit++;
            if(num == 0)
            break;
        }
        return digit;
    }
}