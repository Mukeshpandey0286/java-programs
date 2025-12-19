package Recursion;

import java.util.ArrayList;
import java.util.List;

public class combinationSum1 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,1,2,3,4,4};
        int target = 4;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        backtrack(arr, 0, target, ans, temp);
        System.out.println(ans);

    }
    public static void backtrack(int arr[], int i, int target, List<List<Integer>>ans, List<Integer> temp){
        if(i >= arr.length){
            if (target == 0) {
                
                ans.add(new ArrayList<>(temp));
            }
            return;
        }

        temp.add(arr[i]);
        backtrack(arr, i+1, target-arr[i], ans, temp);
        temp.remove(temp.size() - 1);
        backtrack(arr, i+1, target, ans, temp);
    }
}
