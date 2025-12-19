package DSA.MultiDimetion_Arrays.Sprial_order;

import java.util.Scanner;
/*
    first print top row and then the right column and then the bottom row after then the left column .....and do the same.
 */
public class PrintSpiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows :-");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns :-");
        int c = sc.nextInt();
        int matrix[][] = new int[r][c];

        System.out.println("enter total matrix :- ");
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Input matrix is:- ");
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                System.out.print( matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Spiral Order :-");
        printSpiralOrder(matrix, r, c);
    }

    public static void printSpiralOrder(int[][] matrix, int r, int c){
        int topRow = 0, rightCol = c-1, bottomRow = r-1, leftCol = 0;
        int totalElements = 0;

        while (totalElements < r*c) {
            // topRow -> leftCol to rightCol
            for(int j=leftCol; j<=rightCol && totalElements < r*c; j++){
                System.out.print(matrix[leftCol][j] + " ");
                totalElements++;
            }
            topRow++;
            // rightCol -> topRow to bottomRow
            for(int i=topRow; i<=bottomRow && totalElements < r*c; i++){
                System.out.print(matrix[i][rightCol] + " ");
                totalElements++;
            }
            rightCol--;
            // bottomRow -> rightCol to leftCol
            for(int j=rightCol; j>=leftCol && totalElements < r*c; j--){
                System.out.print(matrix[bottomRow][j] + " ");
                totalElements++;
            }
            bottomRow--;
            // leftCol -> bottomRow to topRow
            for(int i=bottomRow; i>=topRow && totalElements < r*c; i--){
                System.out.print(matrix[i][leftCol] + " ");
                totalElements++;
            }
            leftCol ++;
        }
    }
}
