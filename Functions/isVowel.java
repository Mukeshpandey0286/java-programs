package Functions;

import java.util.Scanner;

public class isVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a char :-");
        String a = sc.next();

        int count = 0;
        
        for(int i = 0; i < a.length(); i++)
        {
            if(charIsVowel(a.charAt(i)))
            {
                count++;
            }
        }
        
        System.out.println("Number of vowels: " + count);
    }

    public static boolean charIsVowel(char b){
    
        switch(b)
        {
            case 'a':
            case 'A':
            case 'e':
            case 'E':
            case 'i':
            case 'I':
            case 'o':
            case 'O':
            case 'u':
            case 'U':
                return true;
            default:
                return false;
        }
    
    }
}
