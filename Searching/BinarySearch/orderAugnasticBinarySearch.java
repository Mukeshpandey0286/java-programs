package Searching.BinarySearch;

public class orderAugnasticBinarySearch {
    public static void main(String[] args) {
        int arr1[]= {22,33,44,55,66,77,88,99};
        int arr2[] = {99,88,77,66,55,44,33,22};
        int target = 77;

        System.out.println(augnasticBS(arr1, target));
        System.out.println(augnasticBS(arr2, target));
    }

    // when we didnt know array is sorted in which manner means ascending / descending order----
    
    public static int augnasticBS(int arr[], int target){
        int s=0, e = arr.length-1;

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
