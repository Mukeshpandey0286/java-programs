package Searching.BinarySearch;
// ceiling means -- if num is present in the array so return it else the next greater than equal number

public class ceilingOfNum {
    public static void main(String[] args) {
        int arr[] = {12,32, 42, 44, 55, 67, 69, 876};
        int target = 12222;
        System.out.println(BS(arr, target));
    }

    public static int BS(int arr[], int target){
        int s=0, e = arr.length-1;

        // if target was the last number in the array so there is not other ans
        if (target >= arr[e]) {
            return -1;
        }

        while (s <= e) {
            int mid = s + (e - s) / 2;
            if(arr[mid] == target) return arr[mid];

            if (target > arr[mid]) {
                s = mid + 1;
            }else{
                e = mid - 1;
            }
        }
        System.out.println(s + " " + e);
        return arr[s];
    }
}
