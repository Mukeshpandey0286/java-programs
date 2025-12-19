package DSA.Arrays;
// we have to find largest and smallest element in the given array
public class smallestAndLargestElem {
    public static void main(String[] args) {
        int arr[] = {1,3,5,12,8,9};
        int min = 1;
        int max = 0;
        int res[] = new int[2];
        for(int i=0; i<arr.length; i++){
            if(arr[i] <= min){
                min = arr[i];
            }else if(arr[i] > max){
                max = arr[i];
            }
        }
        res[0] = min;
        res[1] = max;

        System.out.println("Min and Max elements are :- ");
        for(int i=0; i<res.length; i++){
            System.out.println(res[i]);
        }
    }
}
