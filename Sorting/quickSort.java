package Sorting;

public class quickSort {
    public static void main(String[] args) {
        int arr[] = {4,6,2,5,7,9,1,3};
        int low=0, high=arr.length-1;

        quicksort(arr, low, high);

        for(int i=0; i<arr.length; i++){
            System.out.print(" " + arr[i]);
        }

    }

    public static void quicksort(int arr[], int low, int high){
        if (low < high) {
            
            // partition is partitioning index, arr[p]
            // is now at right place
            int partition = getPartition(arr, low, high);
            
            // Separately sort elements before
            // partition and after partition
            quicksort(arr, low, partition-1);
            quicksort(arr, partition+1, high);
        }
    }

     // This function takes first element as pivot,
    // places the pivot element at its correct position
    // in sorted array, and places all smaller to left
    // of pivot and all greater elements to right of pivot
    public static int getPartition(int arr[], int low, int high){
        int pivot = arr[low];
        int i= low, j= high;

        while (i<j) {
            
            while (arr[i] <= pivot && i<= high-1) {
                i++;
            }

            while (arr[j] > pivot && j>= low+1) {
                j--;
            }

            if (i<j) {
                swap(arr, i, j);
            }

        }
        swap(arr, low, j);

        return j;
    }

    public static void swap(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
