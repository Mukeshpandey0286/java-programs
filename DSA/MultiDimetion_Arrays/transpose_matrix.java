package DSA.MultiDimetion_Arrays;
/*
 we have to do tanspose which means the rows of a given matrix will be the coloumns in answer matrix until the last. 
 */
public class transpose_matrix {
    public static void main(String[] args) {
        int arr[][] = {{1,2,3}, {4,5,6}, {7,8,9}};
        int res[][] = new int[arr.length][arr.length];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                res[i][j] = arr[j][i];
            }
        }
        printArray(arr);
        transposeInPlace(arr);
    }

    public static void printArray(int res[][]){
        for(int i=0; i<res.length; i++){
            for(int j=0; j<res[i].length; j++){
                System.out.print( res[i][j] + " " );
            }
            System.out.println();
        }
    }

    // without extra space or aray and only for square matrix

    public static void  transposeInPlace(int arr[][]){
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr[i].length; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        printArray(arr);
    }
}
