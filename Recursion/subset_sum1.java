package Recursion;

import java.util.ArrayList;
import java.util.List;

public class subset_sum1 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,5};
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> t = new ArrayList<>();
        int sum = 0;
         allSubset(arr, sum, 0, list, t);
         System.out.println(list);


         subsetSum(sum, arr, sum, t);
         System.out.println(t);
    }

    // this is for all subsets print 

    public static void allSubset(int arr[], int sum, int s, List<List<Integer>>list, List<Integer>t){
        if(s == arr.length){
            list.add(new ArrayList<>(t));
            return;
        } 
        t.add(arr[s]);
        allSubset(arr, sum+arr[s], s+1, list, t);
        t.remove(t.size() - 1);
         allSubset(arr, sum, s+1, list, t);
    }

    // this is for all subsets sum
    public static void subsetSum(int s, int arr[], int sum, List<Integer>t){
        if(s == arr.length){
            t.add(sum);
            return;
        }

        subsetSum(s+1, arr, sum+arr[s], t);
        subsetSum(s+1, arr, sum, t);
    }
}
