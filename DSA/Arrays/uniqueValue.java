package DSA.Arrays;
// we have to given an array and their only one value is non repeated and others comes at least two times and we have to find the unique value which comes only one times
public class uniqueValue {

  public static void main(String[] args) {
    int arr[] = {2,2,4,3,4,5,3,5,7};
    int uniqueElem = 0;
    for(int i=0; i<arr.length; i++){
        for(int j=1; j<arr.length; j++){
            if (arr[i] != arr[j]) {
                uniqueElem = arr[i];
            }
        }
    }
    System.out.println(uniqueElem);
  }  
}