package DSA.Arrays;
// rotate a array for give k times
 class rotateArray {
    public static void main(String[] args) {
        int arr[] = {3,4,7,8,1,2};
        int k = 2;
        rotateArr(arr, k);
    }

    public static void rotateArr(int arr[], int val){
        int n=0;
         for(int i=0; i<val; i++){
            int temp =arr[0];
            for(int j=1; j<arr.length; j++){
                arr[j-1] = arr[j];
            }
            arr[arr.length-1] = temp;
         }
       for(int k=0; k<arr.length; k++){
        System.out.print(" " + arr[k]);
       }
    }
}
