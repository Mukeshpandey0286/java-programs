package DSA.Arrays;
// we have to given an array and find first repeat no in that array

// public class firstRepeatNum {
//     public static void main(String[] args) {
//         int arr[] = {1, 2, 3, 33, 4, 5, 2, 7, 89, 9};
//         // int j;
//         int res = -1;
//         int l=0,s=l+1, r=arr.length-1,pre=0,upNext=0;

//         while (l<r) {
//             // int mid = l + (r + l) / 2;
//             if(arr[l] != arr[s]){
//                 // pre = arr[r];
//                 l++;
//                 s++;
//             }else if(arr[l] == arr[s]){
//                 res = arr[s];
//                 l++;
//             }
//             l++;
//             r--;
//         }

//         System.out.println("Index of first repeated number: " + res);
//     }
// }


class firstRepeatNum{
    public static void main(String[] args) {
        int arr[] = {1,2,11,4,5,6,11,2,3,4,5,6};
        System.out.println(solve(arr));
    }

    public static int solve(int arr[]){
        int res = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    res = j;
                }
                res = Math.min(res, j);
            }
        }
        return res;
    }
}