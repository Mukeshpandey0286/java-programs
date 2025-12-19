import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PancakeSort {

    // Method to reverse the array up to index 'k'
    public static void flip(int[] arr, int k) {
        int left = 0;
        while (left < k) {
            int temp = arr[left];
            arr[left] = arr[k];
            arr[k] = temp;
            left++;
            k--;
        }
    }

    // Pancake Sorting function
    public static List<Integer> pancakeSort(int[] arr) {
        List<Integer> result = new ArrayList<>();
        
        // Sorting loop: work on unsorted part of the array
        for (int size = arr.length; size > 1; size--) {
            // Find the index of the largest element in the unsorted part
            int maxIndex = findMax(arr, size);

            // If the largest element is not already in its correct position
            if (maxIndex != size - 1) {
                // Bring the largest element to the top (if not already at the top)
                if (maxIndex != 0) {
                    flip(arr, maxIndex);
                    result.add(maxIndex + 1); // Store the flip step
                }

                // Move the largest element to its correct position
                flip(arr, size - 1);
                result.add(size); // Store the flip step
            }
        }
        return result;
    }

    // Helper method to find the index of the largest element in the range [0, n)
    public static int findMax(int[] arr, int n) {
        int maxIndex = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    // Main method to test the algorithm
    public static void main(String[] args) {
        int[] pancakes = {4, 6, 1, 7, 3, 5, 2};
        List<Integer> flips = pancakeSort(pancakes);
        
        System.out.println("Sorted pancakes: " + Arrays.toString(pancakes));
        System.out.println("Flip sequence: " + flips);
    }
}
