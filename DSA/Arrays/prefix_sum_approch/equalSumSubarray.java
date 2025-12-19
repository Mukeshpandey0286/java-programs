package DSA.Arrays.prefix_sum_approch;
// we have given an array in which we have to cheack where the sum of two partition or subarray are equal then we have to return true else false;
public class equalSumSubarray {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
       boolean res = equalSum(arr);
       System.out.println("Does equal sum patition is possible ?\n" + res);
        
        }
        public static boolean equalSum(int arr[]){
            int totalSum=0, prefSum=0,suffSum=0;

            for(int i=0; i<arr.length; i++){
                totalSum += arr[i];
            }
            for(int i=0; i<arr.length; i++){
                prefSum += arr[i];
                suffSum = totalSum - prefSum;
                if (prefSum == suffSum) {
                    return true;
                }
            }
            return false;
        }
        
        // for(int i =0; i<arr.length; i++){
        //     if (partition[i] == partition2[i]) {
        //         System.out.println("true");
        //     }else{
        //         System.out.println("false");
        //     }
        // partition2[j] = partition2[j + 1] + arr[j];

        // if (partition[i] == partition2[j]) {
        //     System.out.println("true");
        //     return; 
        // }

        // j--;
        // }
    }

