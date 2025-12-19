package DSA.MultiDimetion_Arrays.Sprial_order;

import java.util.Scanner;

public class GenerateSpiralMatrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n :-");
        int n = sc.nextInt();
        

       int ans[][] =  printSpiralOrder(n);
       printArray(ans);
    }

    public static int[][] printSpiralOrder(int n){
        int topRow = 0, rightCol = n-1, bottomRow = n-1, leftCol = 0;
        int curr = 1;
        int matrix[][] = new int[n][n];
        while (curr <= n*n) {
            // topRow -> leftCol to rightCol
            for(int j=leftCol; j<=rightCol && curr <= n*n; j++){
                matrix[topRow][j] = curr++;
            }
            topRow++;
            // rightCol -> topRow to bottomRow
            for(int i=topRow; i<=bottomRow && curr <= n*n; i++){
                matrix[i][rightCol] = curr++;
            }
            rightCol--;
            // bottomRow -> rightCol to leftCol
            for(int j=rightCol; j>=leftCol && curr <= n*n; j--){
                matrix[bottomRow][j] = curr++;
                
            }
            bottomRow--;
            // leftCol -> bottomRow to topRow
            for(int i=bottomRow; i>=topRow && curr <= n*n; i--){
               matrix[i][leftCol] = curr++;
            }
            leftCol ++;
        }
        return matrix;
    }

    public static void printArray(int arr[][]){
        System.out.println("Matrix in spiral order is :-");
        for(int i =0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

