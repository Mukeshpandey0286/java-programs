package Searching.BinarySearch;

public class binarySearch {
    public static void main(String[] args) {
        int arr[] = {12,32, 42, 44, 55, 67, 876};
        int target = 67;
        System.out.println(BS(arr, target));
    }

    public static int BS(int arr[], int target){
        int s=0, e = arr.length;

        while (s <= e) {
            int mid = s + (e - s) / 2;
            if(arr[mid] == target) return mid;

            if (target > arr[mid]) {
                s = mid + 1;
            }else{
                e = mid - 1;
            }
        }

        return -1;
    }
}
