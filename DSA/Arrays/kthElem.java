package DSA.Arrays;
// we have to find kth largest or smallest no
import java.util.Arrays;

public class kthElem {
    public static void main(String[] args) {
        int[] arr = {10,10,5,8,3};
        Arrays.sort(arr);
        int k = 3;
        int min=Integer.MAX_VALUE, max =Integer.MIN_VALUE,count=0;

        for(int i =0; i<arr.length; i++){
            if (arr[i] < min && i <= k) {
                min = arr[i];
            }else if (arr[i] > max && i <= k) {
                max = arr[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}
