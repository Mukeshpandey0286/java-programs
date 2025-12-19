package DSA.Arrays;
// this code for : an give kth value we have to push all elements after kth index in the starting of the array and left to push back in that array
class RotateArray {
    public static void main(String[] args) {
        
        int[] nums = {22, 33, 44, 55, 66, 77};
        rotate(nums, 4);
    }

    public static void rotate(int[] nums, int k) {
        int l = nums.length;
        k = k % l;
        reverse(nums, 0, l - k - 1);
        reverse(nums, l - k, l - 1);
        reverse(nums, 0, l - 1);

        // Print the rotated array
        for (int i = 0; i < l; i++) {
            System.out.print(" "+nums[i]);
        }
    }

    static void reverse(int[] nums, int s, int e) {
        while (s < e) {
            int temp = nums[s];
            nums[s] = nums[e];
            nums[e] = temp;
            s++;
            e--;
        }
    }
}
