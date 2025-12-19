package Recursion;

import java.util.*;

public class subSequence_k_sum {
    public static void main(String[] args) {
        List<Integer> ans = new ArrayList<>();
        int arr[] = {1,2,1};
       k_sum(0, arr, 0, ans, arr.length, 4); 
    }
    public static void k_sum(int i, int arr[], int sum, List<Integer>ans, int n, int k){
        
        if (i == n) {
            if (sum == k) {
                System.out.println(ans);   
            }
            return;
        }
        ans.add(arr[i]);
        sum += arr[i];
        k_sum(i+1, arr, sum, ans, n, k);

        ans.remove(ans.size() - 1);
        sum -= arr[i];
        k_sum(i+1, arr, sum, ans, n, k);
    }
}
