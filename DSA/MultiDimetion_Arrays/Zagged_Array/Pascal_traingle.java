package DSA.MultiDimetion_Arrays.Zagged_Array;
/*
Zagged Array :-  which means where we dont have the fix or same count of coloumn in each rows.And in pascal's traingle each ith row has i+1 coloumns and ans[i][j] = the past two elements sum like ans[i-1][j-1] + ans[i-1][j] And first and last element will be 1.
*/

import java.util.Scanner;

public class Pascal_traingle {
    public static void main(String[] args) {
        System.out.println("Enter the value of n :- ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int ans [][] = pascal(n);
        printArray(ans);
    }
    public static int[][] pascal(int n ){
        int ans [][] = new int[n][];
        for(int i=0; i<n; i++){
            // each ith row has i+1 columns
            ans[i] = new int[i+1];
            // ans fisrt & last element will 1
            ans[i][0] = ans[i][i] = 1;
            for(int j=1; j< i; j++){
                ans[i][j] = ans[i-1][j-1] + ans[i-1][j];
            }
        }
        return ans;
    }

    public static void printArray(int arr[][]){
        for(int i =0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

}
