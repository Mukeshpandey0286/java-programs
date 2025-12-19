package Searching.BinarySearch;

public class searchInInfiniteArray {
    public static void main(String[] args) {
        int arr[] = {3,5,7,9,10,90,100,130,140,160,170};

        int ans =findPoints(arr, 10);
        System.out.println(ans);
    }
    public static int findPoints(int arr[], int target){
        int s=0, e = 1;

        while (target > arr[e]) {
            int tempStart = e + 1;

            e = e + (e - s + 1) * 2;
            s = tempStart;
        }

        return binarySearch(arr, target, s, e);
    }

    public static int binarySearch(int arr[], int target, int start, int end){
        while (start <= end){
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) return mid;

            if (target > arr[mid]) {
                start = mid +1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
