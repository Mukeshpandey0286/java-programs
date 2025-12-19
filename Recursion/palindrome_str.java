package Recursion;

public class palindrome_str {
    public static void main(String[] args) {
        String s = "abc";
        System.out.println("is this is a palindrome :- " + isPalindrome(s, 0, s.length()));
    }

    public static boolean isPalindrome(String s, int i, int n){
        if (i >= n/2) {
            return true;
        }

        if(s.charAt(i) != s.charAt(n-i-1)) return false;

        isPalindrome(s, i+1, n);
        return true;
    }
}
