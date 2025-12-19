package DSA.Arrays;
// in this code we have to cheack in gib=ven array their exist any duplicate or not
public class findDuplicates {

    public static void main(String[] args) {
        int[] arr = {1,5,-2,-4,0};
        boolean res = containsDuplicate(arr);
        System.out.println(res);
    }

    public static boolean containsDuplicate(int[] arr) {
      boolean res = false;
      int s =0, l= arr.length-1;
      if(arr.length <=1){
          return res;
      }
      while(s<l){
          if(arr[s] == arr[l]){
              res = true;
              return res;
          }
          s++;
          l--;
      }
      return res;
    }
}