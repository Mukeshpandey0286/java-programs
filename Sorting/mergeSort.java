package Sorting;

import java.util.ArrayList;
import java.util.List;

public class mergeSort {
    public static void main(String[] args) {
        int arr[] = {21,1,72,42,9};
        int low = 0, high = arr.length-1;
        divideArr(arr, low, high);

        for(int i=0; i<=high; i++){
        System.out.print(" " + arr[i]);
        }
    }

    public static void divideArr(int[] arr, int low, int high){
        // base case
        if (low >= high) {
            return;
        }
        
        int mid = (low+high)/2;
        // for left halve
        divideArr(arr, low, mid);
        // for right halve
        divideArr(arr, mid+1, high);

        // for merge all halves in sort order
        merge(arr, low, high, mid);

    }

    public static void merge(int[] arr, int low, int high, int mid){
        List<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid+1;

        while (left <= mid && right <= high) {
            if (arr[left] < arr[right]) {
                temp.add(arr[left]);
                left++;
            }else{
                temp.add(arr[right]);
                right++;
            }
        }

        // if in the left elements are left
        while (left <= mid) {
            temp.add(arr[left]);
            left++;
        }

        // if in the right elements are left
        while (right <= high) {
            temp.add(arr[right]);
            right++;
        }

        // copy the element from temp list to ariginal array
        for(int i=low; i<=high; i++){
            arr[i] = temp.get(i-low);
        }
    }
}
