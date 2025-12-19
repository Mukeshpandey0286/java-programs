package DSA.Arrays;
// we have given an target and we have to find in which two indices the sum is equal to the target 
public class targetSum {
   public static void main(String[] args) {
    int[] res = {4,6,3,5,8,2};
    int target = 7;
    int count =0;
    for(int i=0; i<res.length; i++){
        for(int j= i+1; j< res.length; j++){
            if((res[i] + res[j]) == target){
                count++;
            }
        }
        
    }
    System.out.println(count);
   } 
}
