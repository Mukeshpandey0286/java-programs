package Searching.BinarySearch;

public class searchInMountainArray {
    public static void main(String[] args) {
        int arr[] = {1,3,4,5,6,7,6,5,4,3,2,1};

        int ans = search(arr, 2);
        System.out.println(ans);
    }

    public static int search(int arr[],  int target){
        int peek = findPeekIndex(arr);
        int firstTry = augnasticBS(arr, target, 0, peek);
        if (firstTry != -1) {
            return firstTry;
        }else{
            return augnasticBS(arr, target, peek+1, arr.length-1);
        }
    }
    public static int findPeekIndex(int arr[]){
        int s=0, e= arr.length-1;

        while (s <= e) {
            int mid = s + (e - s) /2;

            if(s == e) break;
            if (arr[mid] > arr[mid+1]) {
                e = mid;
            }else if(arr[mid] < arr[mid+1]){
                s = mid +1;
            }
        }
        return s;
    }

    public static int augnasticBS(int arr[], int target, int s, int e){

        boolean isAsc = arr[s] < arr[e];

        while (s <= e) {
            int mid = s + (e - s) / 2;
            
            if (arr[mid] ==  target) return mid;

            // this is for ascending order sorted array 
            if (isAsc) {
                if(target > arr[mid])
                    s = mid + 1;
                else
                    e = mid - 1;
            }
            // this is for descending order sorted array 
            else{
                if(target < arr[mid])
                    s = mid + 1;
                else
                    e = mid - 1;
            }
        }
        return -1;
    }
}
