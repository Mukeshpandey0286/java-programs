package DSA.Arrays;
// we have to fing=d second largest elemnts
import java.util.Arrays;

 class SecondLargest {
    public static void main(String[] args) {
        int arr[] = {1, 12, 3, 24, 5, 36, 33, 4,55, 55, 55};
        int max = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max2 = max;
                max = arr[i];
            } else if (arr[i] > max2 && arr[i] < max) {
                max2 = arr[i];
            }
        }

        System.out.println("Second Largest Element: " + max2);
    }
}
