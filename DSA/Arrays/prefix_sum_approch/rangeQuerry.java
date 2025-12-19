package DSA.Arrays.prefix_sum_approch;
// in this ques we have to given an 1-indexed based array and on that we have to give two querry l to r on between we have to calculate their sum

import java.util.Scanner;

public class rangeQuerry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[4];
        int pref[] = new int[arr.length];
        int l=1, r=3;

        System.out.println("Enter an array:- ");
        for(int i=1; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        for(int i=1; i<arr.length; i++){
            pref[i] = pref[i-1] + arr[i];
        }

        int sum= pref[r] - pref[l-1];
        System.out.println("sum in the between l and r is :- "+sum);
    }
}
