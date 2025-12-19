package Searching.BinarySearch;

// in this question we are given not sorted array and we have to calculate the maximum sub of all subarray with k time and from the all of maximum sum you have to find minimum from the all maximum


public class splitArrayLargestSum {
    public static void main(String[] args) {
        int nums[] = {7,2,5,10,8};
        int k = 2;
        System.out.println(splitArray(nums, k));
    }

    public static int splitArray(int[] nums, int k) {
        int s = 0, e=0;

        for(int i=0; i<nums.length; i++){
            s = Math.max(s, nums[i]);
            e += nums[i];
        }

        while (s < e) {
            int mid = s + (e - s) / 2;

            int sum = 0;
            int pieces = 1;

            for(int num : nums){
                if (num + sum > mid) {
                    sum = num;
                    pieces++;
                }else{
                    sum += num;
                }
            }
            if (pieces > k) {
                s = mid + 1;
            }else{
                e = mid;
            }
        }
        return e;
    }
}
