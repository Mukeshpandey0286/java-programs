package Recursion;

public class reverse_array {
    public static void main(String[] args) {
        int arr[] = {2,4,3,5,19,8,0};
        int l = 0, n = arr.length;
         arr_rev(l, arr, n);
        for(int i=0; i<arr.length; i++)
        System.out.println(arr[i]);
    }

    public static void arr_rev(int l, int[] arr, int n){
        // Base case to stop recursion
        if (l >= n / 2) {
            return;
        }
        swap(arr, l, n - l - 1);
        arr_rev(l+1, arr, n);
    }

    public static void swap(int[] arr, int l, int r){
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }
}
