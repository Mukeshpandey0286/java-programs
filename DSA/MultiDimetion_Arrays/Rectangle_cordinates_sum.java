package DSA.MultiDimetion_Arrays;

import java.util.Scanner;

import DSA.String.stringLastSize;

/*
    In this question we have give an 2d array and there 4 cordinates and then we have to calculate the sum of that range of cordinates like:- l1=1,r1=1 and l2=4,r2=4 sor we to calculate the full sum starting from 1 row & column to 4 row & column.

 */
public class Rectangle_cordinates_sum {
    public static void main(String[] args) {
        int matrix[][] = new int[20][20];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your matrix row & column :-");
        int r = sc.nextInt();
        int c = sc.nextInt();

        System.out.println("Enter matrix elements :-");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the values of l1, r1, l2, r2 :- ");
        int l1 = sc.nextInt();
        int r1 = sc.nextInt();
        int l2 = sc.nextInt();
        int r2 = sc.nextInt();

        // calling method 1
        int ans = rectangleSum(matrix, l1, r1, l2, r2);
        System.out.println("Answer is :-" + ans);

        // calling method 2
        int sol = rectangleSum2(matrix, l1, r1, l2, r2);
        System.out.println("Answer is :- " + sol);
    }

    // this bruitforce approach to visit all spaces then add all:-
    public static int rectangleSum(int matrix[][], int l1, int r1, int l2, int r2) {
        int sum = 0;

        for (int i = l1; i <= l2; i++) {
            for (int j = r1; j <= r2; j++) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

    // this is best optimize approach :-
    public static int rectangleSum2(int matrix[][], int l1, int r1, int l2, int r2) {
        int ans = 0;
        prefixSum(matrix);
        int sum = 0, up = 0, left = 0, leftUp = 0;

        sum = matrix[l2][r2];
        if (r1 >= 1)
            left = matrix[l2][r1 - 1];
        if (l1 >= 1)
            up = matrix[l1 - 1][r2];
        if (l1 >= 1 && r1 >= 1)
            leftUp = matrix[l1 - 1][r1 - 1];

        ans = sum - left - up + leftUp;
        return ans;
    }

    // calculating sum by row-wise or column-wise
    public static void prefixSum(int matrix[][]) {
        int r = matrix.length;
        int c = matrix[0].length;
        // prefix sum horizontally row-wise
        for (int i = 0; i < r; i++) {
            for (int j = 1; j < c; j++) {
                matrix[i][j] += matrix[i][j - 1];
            }
        }
        // traverse vertically to calculate column wise sum
        for (int j = 0; j < c; j++) {
            for (int i = 1; i < r; i++) {
                matrix[i][j] += matrix[i - 1][j];
            }
        }
    }
}
