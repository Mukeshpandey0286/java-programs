package Loops;

import java.util.Scanner;

public class hcf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a divisor :-");
        int div = sc.nextInt();
        
        System.out.println("Enter a Dividend :-");
        int dividend = sc.nextInt();

        int answer = ishcf(div, dividend);
        System.out.println("hcf is:- "+ answer);

        int lcm = islcm(div, dividend);
        System.out.println("lcm is:-"+ lcm);
      
    }
    
    public static int ishcf(int divisor, int dividend){
        int remainder, ans =0;
        int div = divisor;
        int dividen = dividend;
        do {
            remainder = dividen % div;
            if(remainder ==0){
                ans = div;   
            }
            else{
                 dividen = div;
                div = remainder; 
            }
        }while(remainder !=0);
        return ans;
    }

    public static int islcm(int div, int dividend){
      
        int num1 = div, num2 = dividend;
        int larger = (num1 > num2) ? num1 : num2;
        int smaller = (num1 > num2) ? num2 : num1;

        int lcm = larger;

        while (true) {
            if (lcm % smaller == 0) {
                return lcm;
            }
            lcm += larger;
        }
        
    }
}
