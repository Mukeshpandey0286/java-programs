package Searching.BinarySearch;

// two halves one is sorted in ascending order and another is in dscending order find that point from which this happens--

public class findPeekIndex {
    public static void main(String[] args) {
        int arr[] = {1,3,4,6,8,9,7,5,4,2,0};
        int s=0, e= arr.length-1;

        while (s <= e) {
            int mid = s + (e - s) /2;

            if(s == e) break;
            if (arr[mid] > arr[mid+1]) {
                e = mid;
            }else if(arr[mid] < arr[mid+1]){
                s = mid +1;
            }
        }
        System.out.println(s);
        
    }
}
