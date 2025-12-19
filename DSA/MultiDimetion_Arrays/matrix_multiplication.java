package DSA.MultiDimetion_Arrays;

import java.util.Scanner;

/*
 for the matrix multiplication their no restrication for the dimentions of both array matrix but therir one thing will must be fullfil for further operation is that :- 
 the c1 (matrix1 columns) must be equal to the r2(matrix2 rows) {c1 == r2} and the result matrix will be equal to the r1*c2 length. 
 */
public class matrix_multiplication {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows in matrix1 :- ");
        int r1 = sc.nextInt();
        System.out.println("Enter number of columns in matrix1 :-");
        int c1 = sc.nextInt();
        

       int [][] arr1 = new int[r1][c1]; 
       System.out.println("Enter first matrix" + r1*c1 + " elements :-");
       for(int i=0; i<r1; i++){
        for(int j=0; j<c1; j++){
            arr1[i][j] = sc.nextInt();
        }
       }

       System.out.println("Enter number of rows in matrix2 :- ");
        int r2 = sc.nextInt();
        System.out.println("Enter number of columns in matrix2 :-");
        int c2 = sc.nextInt();
       int [][] arr2 = new int[r2][c2]; 
       System.out.println("Enter second matrix" + r2*c2 + " elements :-");
       for(int i=0; i<r2; i++){
        for(int j=0; j<c2; j++){
            arr2[i][j] = sc.nextInt();
        }
       }
       mulOfMatrix(arr1, arr2, r1, c1, r2, c2);
    }

    public static void mulOfMatrix(int[][] arr1, int [][]arr2, int r1, int c1, int r2, int c2){
        if(c1 != r2){
            System.out.println("wrong dimention - invalid operation!");
            return;
        }
        int res[][] = new int[r1][c2];
        System.out.println("Matrix sum is :- ");
        for(int i=0; i<r1; i++){
         for(int j=0; j<c2; j++){
            for(int k=0; k<c1; k++){
            res[i][j] += arr1[i][k] * arr2[k][j];
         }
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

