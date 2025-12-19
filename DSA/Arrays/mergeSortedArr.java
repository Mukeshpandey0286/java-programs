package DSA.Arrays;
class HelloWorld {
    public static void main(String[] args) {
        System.out.println("merge sorted array :-");
        Solution s = new Solution();
        int arr[] = {1, 3, 5, 7, 9, 11, 0, 4, 6, 8};

        s.merge(arr, 5);

        for (int x = 0; x < arr.length; x++) {
            System.out.println(arr[x]);
        }
    }
}

class Solution {
    void merge(int[] arr, int endIndex) {
        int res[] = new int[arr.length];
        int i = 0, j = 0;
        int arr1[] = new int[endIndex];
        int arr2[] = new int[arr.length - endIndex];
        while (i < endIndex && i < arr.length) {
            arr1[i] = arr[i];
            i++;
        }
        while (i < arr.length) {
            arr2[j] = arr[i];
            j++;
            i++;
        }
        int m = 0, n = 0, k = 0;
        while (m < arr1.length && n < arr2.length) {
            if (arr1[m] < arr2[n]) {
                res[k] = arr1[m];
                m++;
                k++;
            } else {
                res[k] = arr2[n];
                n++;
                k++;
            }
        }
        while (m < arr1.length) {
            res[k] = arr1[m];
            k++;
            m++;
        }
        while (n < arr2.length) {
            res[k] = arr2[n];
            k++;
            n++;
        }

         System.arraycopy(res, 0, arr, 0, res.length);
    }
}
