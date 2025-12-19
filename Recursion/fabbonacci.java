package Recursion;

public class fabbonacci {
    static int printFabonacci(int n){

        // base case
        if(n==0) return 0;
        if(n==1) return 1;

        // recursive work
        int ans1 = printFabonacci(n-1);
        int ans2 = printFabonacci(n-2);

        // self work 
        return ans1 + ans2;
    }

    public static void main(String[] args) {
        System.out.println(printFabonacci(5));
    }
}
