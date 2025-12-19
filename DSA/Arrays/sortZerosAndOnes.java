package DSA.Arrays;
// we have to sort an array according theri parity means even bo at the starting and odd no at the last of the array
import java.util.Scanner;

public class sortZerosAndOnes {

    public static void sortZerosOrOnes(int arr[]){
        int l=0, r= arr.length-1;
        while (l<r) {
            if (arr[l] == 1 && arr[r] == 0) {
                swap(arr, l, r);
                l++;
                r--;
            }
        
        if (arr[l] == 0) {
            l++;
        }
        if (arr[r] == 1) {
            r--;
        }
    }  
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter array length :- ");
        // int n = sc.nextInt();
        // int arr[] = new int[n];
        // System.out.println("Enter array :-");
        // for(int i =0; i< n; i++){
        //     arr[i] = sc.nextInt();
        // }

        int[] arr = {1,0,0,1,1,0,0};
        System.out.println("original array is :-");
        printArray(arr);
       
        sortZerosOrOnes(arr);
        System.out.println("\nsorted array is :- ");
        printArray(arr);
       
    }

    public static void swap(int arr[], int l, int r){
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }

    public static void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(" " + arr[i]);
        }
    }
}
