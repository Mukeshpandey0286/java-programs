package NumberSysmtem.BinaryToDeci;

import java.util.Scanner;

public class prog1 {
    static int power(int i){
        int ans =1;
        for(int j=1;j<=i;j++){
            ans = ans * 2;
        }
        // System.out.println("asm : "+ ans + "\ni : "+ i);
        return ans;
    }
    public static int input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Binary Number:- ");
        int a = sc.nextInt();
        return a;
    }
   static boolean isBinary(int num){
    while(num != 0){
        int digit = num % 10;
        if(digit != 0 && digit != 1){
                return false;
        }
        num /= 10;
    }
    return true;
   }
    public static void main(String[] args) {
        
        // int a = 1000101;
        int a = input();
        if(isBinary(a)){
        System.out.println("In Decimal Number Sysmtem :-");
        int temp = a;
        int sum =0;
        int i=0;
        while (temp!=0) {
            int digit = temp%10;
            sum +=(digit * (power(i) ));
            i++;
            temp /= 10;
        }
        
        System.out.println(sum);
    }else{
        System.out.println("Please enter a valid binary num...!!");
        // input();
    }
}
}

