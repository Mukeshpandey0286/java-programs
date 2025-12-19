package Recursion;

import java.util.ArrayList;
import java.util.List;

public class subSequence_array {
    public static void main(String[] args) {
        int arr[] = {3,1,2};
        List<Integer> ans = new ArrayList<>();
        subSequences(0,ans, arr, arr.length);
    }

    public static void subSequences(int indx, List<Integer> ans, int[]arr, int n){
        if (indx == n) {
            System.out.println(ans);        
            return;
        }

        // Take or pick the current element
        ans.add(arr[indx]);
        subSequences(indx + 1, ans, arr, n);
        ans.remove(ans.size() - 1); // Remove the last element after the recursive call

        // Don't take or skip the current element
        subSequences(indx + 1, ans, arr, n);
    }
}
