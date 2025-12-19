package DSA.Arrays;
// this is for reversing any array
public class reverseArray {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5,6,7};
        int l=0, r=arr.length-1,temp=0;
        while (l<r) {
            temp = arr[r];
           arr[r] = arr[l];
           arr[l] = temp;
        //    temp++;  
            l++;
            r--;
        }
        for(int j=0; j<arr.length; j++){
            System.out.print(" "+arr[j]);
        }
    }
}
