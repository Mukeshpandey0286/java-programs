package Loops;
import java.util.Scanner;

public class seriesQues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :-");
        int n = sc.nextInt();
        int even =0, odd =0;
        for(int i =0; i <= n; i++ ){
            if (i % 2== 0) {
                even += i;
                System.out.println("even sum :- "+even + " even no:- " + i);
            }else{
                odd += i;
                System.out.println("odd sum :- "+odd + " odd no:- " + i);
            }
        }

        System.out.println(odd-even);

    }
}
