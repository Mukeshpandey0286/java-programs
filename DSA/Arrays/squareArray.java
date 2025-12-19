package DSA.Arrays;
// in this we have given an array in non-decreasing and we have give their square in increasing order
public class squareArray {
    public static void main(String[] args) {
        int arr[] = {-10,-3,-2,1,4,5};
        int s=0;
        for(int i=0; i<arr.length; i++){
            arr[s] = arr[i] * arr[i];
            s++;
        }
        bubbleSort(arr);
        for(int j=0; j<arr.length; j++){
            System.out.print(" " + arr[j]);
        }
    }
    public static void bubbleSort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
