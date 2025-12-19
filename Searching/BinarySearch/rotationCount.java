package Searching.BinarySearch;

// we have to count of the rotation ; how many time the rotation is done
public class rotationCount {
    public static void main(String[] args) {
        int arr[] = {15,18,20,3,6,12,13};

        int pivot = findPivot(arr);

        if (pivot == -1) {
            System.out.println(0);
        }

        System.out.println(pivot+1);

    }
    public static int findPivot(int arr[]){
        int s=0 , e = arr.length-1;

        while (s<e) {
            int mid = s + (e - s) / 2;

            if (mid < e && arr[mid] > arr[mid+1]) {
                return mid;
            }
            if (mid > s && arr[mid] < arr[mid-1]) {
                return mid-1;
            }

            if (arr[s] > arr[mid]) {
                e = mid - 1;
            }else{
                s = mid + 1;
            }
        }
        return -1;
    }
}
