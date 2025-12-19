package Recursion;

/*
 in this ques:- we given an num and a value k and we have to find the k multiples of the num. constraints--> k must be greater then 0;
 */

public class k_multiples {
    public static void main(String[] args) {
        printmultiples(12, 5);
    }

    public static void printmultiples(int num, int k){

        if( k == 1){
            System.out.println(num);
            return;
        }
        printmultiples(num, k-1);
        System.out.println(num*k); 
        
    }
}
