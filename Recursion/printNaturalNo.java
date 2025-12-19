package Recursion;

public class printNaturalNo {
    public static void main(String[] args) {
        int n=100;
        // naturalNumIncreasingOrder(n);
        naturalNumDecreasingOrder(n);
    }
    // printing natural number in increasing order
    public static void naturalNumIncreasingOrder(int n){
        if(n == 1){
            System.out.println(1);
            return;
        }
        naturalNumIncreasingOrder(n-1);
        System.out.println(n);
    }

    // printing natural number in decreasing order

    static void naturalNumDecreasingOrder(int n){

        // base case
        if(n == 1){
            System.out.println(1);
            return;
        }

        // self work
        System.out.println(n);

        // recursive work
        naturalNumDecreasingOrder(n-1);
    }
}
