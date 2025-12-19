package SlidingWindow;

/**
 * Max_Sum_Subarray
 */
public class Max_Sum_Subarray {

    public static void main(String[] args) {
        int arr[] = {100,12,5,-6,50,3};
        int k = 4;

        System.out.println(max_subArray_sum(arr, k));
    }

    public static int max_subArray_sum(int nums[], int k){

        int ans = 0;
        int left = 0;
        int sum = 0;

        for(int i = 0; i < k; i++){
            sum += nums[i];
        }

        for(int r = k; r<nums.length; r++){
            ans = Math.max(ans, sum);
            sum -= nums[left];
            left++;
            
            sum += nums[r];
            
        }
        
        return ans;
    }
}