package DSA.MultiDimetion_Arrays;

import java.util.Scanner;

/*
 for matrix multiplication the dimention of both arr/matrix must be equal for both if it is not equal so the addtion can't be performed.
 */


public class matrxi_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter nuber of rows in matrix :- ");
        int r = sc.nextInt();
        System.out.println("Enter nuber of columns in matrix :-");
        int c = sc.nextInt();
       int [][] arr1 = new int[r][c]; 
       int [][] arr2 = new int[r][c]; 
       System.out.println("Enter first matrix" + r*c + " elements :-");
       for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr1[i][j] = sc.nextInt();
        }
       }
       System.out.println("Enter second matrix" + r*c + " elements :-");
       for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            arr2[i][j] = sc.nextInt();
        }
       }
       sumOfMatrix(arr1, arr2, r, c);
    }
    public static void sumOfMatrix(int[][] arr1, int [][]arr2, int r, int c){
        int res[][] = new int[r][c];
        System.out.println("Matrix sum is :- ");
        for(int i=0; i<r; i++){
         for(int j=0; j<c; j++){
            res[i][j] = arr1[i][j] + arr2[i][j];
         }
        }
        printArray(res);

    }
    public static void printArray(int res[][]){
        for(int i=0; i<res.length; i++){
            for(int j=0; j<res[i].length; j++){
                System.out.print( res[i][j] + " " );
            }
            System.out.println();
        }
    }
}
