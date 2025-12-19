package DSA.MultiDimetion_Arrays.Better_Search;

import java.util.Arrays;

public class searchMatrics {
    public static void main(String[] args) {
        int arr[][] = {
            {10,20,30,40},
            {21,24,32,45},
            {24,26, 37, 49},
            {28, 30, 39, 51}
        };

        System.out.println(Arrays.toString(search(arr, 37)));

    }
    static int[] search(int arr[][], int target){
        int s = 0;
        int e =  arr.length -1;

        while (s < arr.length && e >= 0) {
            if (arr[s][e] == target) {
                return new int[] {s, e};
            }
            if (arr[s][e] > target) {
                e--;
            }else{
                s++;
            }
        }
        return new int[]{-1, -1};
    }
}
