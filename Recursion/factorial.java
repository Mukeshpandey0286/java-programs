package Recursion;

public class factorial {
    static int printFactorial(int n){
        // base case
        if( n == 0 ) return 1;
        

        // recursive work
       int ans = printFactorial(n-1);

    //    self work


        return n*ans;
    }

    public static void main(String[] args) {
        int n = 4;
        int ans = printFactorial(n);
        System.out.println(ans);
    }
}
