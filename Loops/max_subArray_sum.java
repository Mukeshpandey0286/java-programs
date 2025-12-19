package Loops;

import java.util.Scanner;

public class max_subArray_sum {
    public static void main(String[] args) {
        // System.out.println("Enter a array length :-");
        // Scanner sc = new Scanner(System.in);
        // int len = sc.nextInt();
        // int arr[] = new int[len];
        // for(int i=0; i<len; i++){
        //     arr[i] = sc.nextInt();
        // }

        int arr[] = {1,2,3,-4,5,-10};

        System.out.println(maxSum(arr, arr.length));
    }

    public static int maxSum(int arr[], int len){

        int maxSum = 0, currSum = 0;

        for(int i=1; i<=len; i++){
            maxSum = Math.max(maxSum, arr[i-1]+currSum);

            currSum = Math.max(maxSum, currSum);
        }


        return maxSum;
    }
}
