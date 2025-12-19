package Searching.BinarySearch;

public class searchinRotatedSortedArray {
    public static void main(String[] args) {
        int arr[] = {12,21,34,54,2,4,6,9};
        int target = 4;
        System.out.println(search(arr, target));
    }

    public static int search(int arr[], int target){
        int pivot = findPivot(arr);

        if (arr[pivot] == target) {
            return pivot;
        }
        if (pivot == -1) {
            // which means array is not rotated do simple BS
            return binarySearch(arr, target, 0, arr.length-1);
        }

        if (arr[0] <= target) {
            return binarySearch(arr, target, 0, pivot-1);
        }
        return binarySearch(arr, target, pivot+1, arr.length-1);
    }

    public static int binarySearch(int arr[], int target, int s, int e){
        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (target > arr[mid]) {
                s = mid +1;
            }else{
                e= mid - 1;
            }
        }
        return -1;
    }

    public static int findPivot(int arr[]){
        int s=0, e=arr.length-1;

        while (s < e) {
            int mid = s + (e - s) / 2;

            if (mid < e && arr[mid] > arr[mid+1]) {
                return mid;
            }
            if (mid > s && arr[mid] < arr[mid -1]) {
                return mid-1;
            }

            if (arr[s] > arr[mid]) {
                e = mid-1;
            }else{
                s = mid +1;
            }
        }
        return -1;
    }
}
