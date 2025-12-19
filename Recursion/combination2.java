package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class combination2 {
    public static void main(String[] args) {
        int arr[] = {1,2, 2,1,4,4};
        int target = 4;
        List<List<Integer>> ans = combinationSum2(arr, target);
        System.out.println(ans);
    }

    public static List<List<Integer>> combinationSum2(int[] arr, int target) {
     List<List<Integer>> result = new ArrayList<>();
     Arrays.sort(arr);
        backtrack(result, new ArrayList<>(), arr, target, 0);
        return result;
    }

    private static void backtrack(List<List<Integer>>res, List<Integer>ds, int arr[], int target, int s){

     
        if(target == 0){
           res.add(new ArrayList<>(ds));
           return;
        }
        
        for(int i= s; i<arr.length; i++){
            if(i > s && arr[i] == arr[i-1]) continue;

            if(arr[i] > target) break; 

        ds.add(arr[i]);
        backtrack(res, ds, arr, target-arr[i], i+1);
        ds.remove(ds.size() - 1);
      }
    }
    }
