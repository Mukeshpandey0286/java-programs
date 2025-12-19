package NumberSysmtem.BinaryToDeci;

import java.util.Arrays;

public class binaryAdd {
    public static void main(String[] args) {
        String ans = addBinary("001", "111");
        System.out.println(ans);
    }
    public static String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();

        int num1 = Integer.parseInt(a);
        int num2 = Integer.parseInt(b);
        int carry = 0;
         int lenA = a.length()-1;
        int lenB = b.length()-1;
        int maxLength = Math.max(lenA, lenB);
        
        int[] arr = new int[maxLength + 1];

       for(int i=0; i<maxLength; i++){
        
        int dig1 = num1 % 10;
        int dig2 = num2 % 10;
        int sum = dig1 + dig2 + carry;
       
        result.insert(0, sum % 2);
        carry = sum / 2;
        num1 /=10;
        num2 /=10;
       }
       if(carry>0){
        result.insert(0, 11);
       }
        return result.toString();
}
}
