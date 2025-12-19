package SlidingWindow;

public class max_consecutive_ones {
    public static void main(String[] args) {
        int arr[] = {1,1,1,0,0,0,1,1,0,1,1,0};
        int k = 2;
        System.out.println(max_consecutive_ones(arr, k));
    }
    public static int max_consecutive_ones(int nums[], int k){
        int ans =0;
        int left = 0;
        int zero = 0;

        for(int right =0; right<nums.length; right++){
            if(nums[right] == 0){
                zero++;
            }

            while(zero > k){
                if(nums[left] == 0){
                    zero--;
                }
                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}
