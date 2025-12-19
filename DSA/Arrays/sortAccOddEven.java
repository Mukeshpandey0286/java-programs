package DSA.Arrays;
// even no at starting and odd no in the last of an array

public class sortAccOddEven {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,8,7,5,44};
        int res[] = new int[arr.length];
        res = sortEvenOrOdd(arr);
        for(int i=0; i<res.length; i++){
            System.out.print(" " + res[i]);
        }
    }
    public static int[] sortEvenOrOdd(int[] arr){
        int l=0, r=arr.length-1;
       
        while (l<r) {
           if(arr[l]%2 == 1 && arr[r]%2 == 0){
            swap(arr, l, r);
            l++;
            r--;
           }
           if(arr[l]%2 == 0){
            l++;
           }
           if(arr[r] % 2 ==1){
            r--;
           }
        }
        return arr;
    }
    public static void swap(int arr[], int l, int r){
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }
   
}
